package mod.emt.thaumictweaker.mixins.research.theorycraft;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import thaumcraft.api.capabilities.IPlayerKnowledge;
import thaumcraft.api.research.ResearchCategory;
import thaumcraft.api.research.theorycraft.CardAnalyze;

@Mixin(value = CardAnalyze.class, remap = false)
public abstract class CardAnalyzeMixin {
    @WrapOperation(
            method = "initialize",
            at = @At(
                    value = "INVOKE",
                    target = "Lthaumcraft/api/capabilities/IPlayerKnowledge;getKnowledge(Lthaumcraft/api/capabilities/IPlayerKnowledge$EnumKnowledgeType;Lthaumcraft/api/research/ResearchCategory;)I"
            )
    )
    private int fixObservationCategory(IPlayerKnowledge instance, IPlayerKnowledge.EnumKnowledgeType type, ResearchCategory category, Operation<Integer> original, @Local(name = "rc") ResearchCategory rc) {
        return original.call(instance, type, rc);
    }
}
