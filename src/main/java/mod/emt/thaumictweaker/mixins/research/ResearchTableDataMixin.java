package mod.emt.thaumictweaker.mixins.research;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import mod.emt.thaumictweaker.config.ConfigEnhancementsTT;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.AspectList;
import thaumcraft.api.aspects.IEssentiaContainerItem;
import thaumcraft.api.capabilities.ThaumcraftCapabilities;
import thaumcraft.api.research.theorycraft.ResearchTableData;
import thaumcraft.api.research.theorycraft.TheorycraftCard;
import thaumcraft.api.research.theorycraft.TheorycraftManager;

import java.util.ArrayList;
import java.util.Collections;

@Mixin(value = ResearchTableData.class, remap = false)
public abstract class ResearchTableDataMixin {
    @Shadow
    public ArrayList<String> aidCards;
    @Shadow
    public ArrayList<ResearchTableData.CardChoice> cardChoices;
    @Shadow
    public int inspiration;

    @Shadow
    public abstract int getTotal(String cat);

    @Shadow
    public abstract ArrayList<String> getAvailableCategories(EntityPlayer player);

    @Shadow
    private TheorycraftCard generateCard(String key, long seed, EntityPlayer player) {
        throw new AssertionError();
    }

    @ModifyExpressionValue(method = "drawCards", at = @At(value = "INVOKE", target = "Lthaumcraft/api/research/theorycraft/ResearchTableData;generateCard(Ljava/lang/String;JLnet/minecraft/entity/player/EntityPlayer;)Lthaumcraft/api/research/theorycraft/TheorycraftCard;", ordinal = 1))
    private TheorycraftCard thaumicTweaker$weightResearchCategories(TheorycraftCard card, @Local(argsOnly = true) EntityPlayer player, @Local(name = "availCats") ArrayList<String> availCats) {
        if (!ConfigEnhancementsTT.theorycrafting.weightResearchCategories || card == null) return card;
        String category = card.getResearchCategory();
        if (category != null && !availCats.contains(category)) return card;
        int highestTotal = 0;
        for (String availableCategory : availCats) {
            highestTotal = Math.max(highestTotal, getTotal(availableCategory));
        }
        if (highestTotal <= 0) return card;
        double weight = 1.0 + (category == null ? 0 : Math.min(80, Math.max(0, getTotal(category)))) / 20.0;
        double highestWeight = 1.0 + Math.min(80, highestTotal) / 20.0;
        return player.getRNG().nextDouble() < weight / highestWeight ? card : null;
    }

    @Inject(method = "drawCards", at = @At("TAIL"))
    private void thaumicTweaker$guaranteeItemFreeCard(int draw, EntityPlayer pe, CallbackInfo ci) {
        if (!ConfigEnhancementsTT.theorycrafting.guaranteeItemFreeCard || cardChoices.isEmpty()) return;

        for (ResearchTableData.CardChoice choice : cardChoices) {
            if (thaumicTweaker$isItemFree(choice.card)) return;
        }

        int replaceIndex = cardChoices.size() - 1;
        for (int i = cardChoices.size() - 1; i >= 0; i--) {
            if (!cardChoices.get(i).fromAid) {
                replaceIndex = i;
                break;
            }
        }

        ArrayList<String> availableCategories = getAvailableCategories(pe);
        ArrayList<String> candidates = new ArrayList<>(TheorycraftManager.cards.keySet());

        for (ResearchTableData.CardChoice choice : cardChoices) {
            candidates.remove(choice.key);
        }

        Collections.shuffle(candidates, pe.getRNG());
        for (String key : candidates) {
            try {
                TheorycraftCard card = generateCard(key, -1, pe);
                if (card == null || card.isAidOnly() || card.getInspirationCost() > inspiration) continue;

                String category = card.getResearchCategory();
                if (category != null && !availableCategories.contains(category)) continue;
                if (!thaumicTweaker$isItemFree(card)) continue;

                ResearchTableData data = (ResearchTableData) (Object) this;
                ResearchTableData.CardChoice replacement = data.new CardChoice(key, card, false, false);
                ResearchTableData.CardChoice previous = cardChoices.set(replaceIndex, replacement);

                if (previous.fromAid) {
                    aidCards.add(previous.key);
                }

                return;
            } catch (Exception ignored) {
            }
        }
    }

    @Inject(method = "generateCard", at = @At("RETURN"), cancellable = true)
    private void thaumicTweaker$filterUndiscoveredAspects(String key, long seed, EntityPlayer player, CallbackInfoReturnable<TheorycraftCard> cir) {
        if (!ConfigEnhancementsTT.theorycrafting.requireDiscoveredAspects || player == null) return;

        TheorycraftCard card = cir.getReturnValue();
        if (card == null) return;

        try {
            ItemStack[] items = card.getRequiredItems();
            if (items == null) return;

            for (ItemStack stack : items) {
                if (stack == null || stack.isEmpty() || !(stack.getItem() instanceof IEssentiaContainerItem)) continue;

                AspectList aspects = ((IEssentiaContainerItem) stack.getItem()).getAspects(stack);
                if (aspects == null) continue;

                for (Aspect aspect : aspects.getAspects()) {
                    if (aspect != null && !ThaumcraftCapabilities.knowsResearchStrict(player, "!" + aspect.getTag())) {
                        cir.setReturnValue(null);
                        return;
                    }
                }
            }
        } catch (Exception ignored) {
            cir.setReturnValue(null);
        }
    }

    @Unique
    private boolean thaumicTweaker$isItemFree(TheorycraftCard card) {
        if (card == null) return false;
        try {
            ItemStack[] items = card.getRequiredItems();
            return items == null || items.length == 0;
        } catch (Exception ignored) {
            return false;
        }
    }
}