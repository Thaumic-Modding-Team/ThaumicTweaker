package mod.emt.thaumictweaker.mixins.items;

import com.invadermonky.thaumicapi.utils.helpers.ResearchHelper;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import thaumcraft.api.research.ResearchCategory;
import thaumcraft.common.items.curios.ItemCurio;

@Mixin(value = ItemCurio.class, remap = false)
public abstract class ItemCurioMixin {
    @ModifyExpressionValue(method = "onItemRightClick", remap = true, at = @At(value = "INVOKE", target = "Ljava/util/Collection;toArray([Ljava/lang/Object;)[Ljava/lang/Object;", remap = false))
    private Object[] thaumicTweaker$filterCuriosityCategories(Object[] categories) {
        ResearchCategory[] filtered = ResearchHelper.getResearchCategories();
        return filtered.length > 0 ? filtered : categories;
    }
}