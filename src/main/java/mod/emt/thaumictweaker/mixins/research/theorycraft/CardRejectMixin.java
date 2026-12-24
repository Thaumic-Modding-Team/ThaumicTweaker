package mod.emt.thaumictweaker.mixins.research.theorycraft;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import mod.emt.thaumictweaker.config.ConfigEnhancementsTT;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import thaumcraft.api.research.theorycraft.CardReject;
import thaumcraft.api.research.theorycraft.ResearchTableData;

import java.util.ArrayList;
import java.util.Random;

@Mixin(value = CardReject.class, remap = false)
public abstract class CardRejectMixin {
    @WrapOperation(method = "initialize", at = @At(value = "INVOKE", target = "Ljava/util/Random;nextInt(I)I"))
    private int thaumicTweaker$weightRejectedCategory(Random random, int bound, Operation<Integer> original, @Local(argsOnly = true) ResearchTableData data, @Local ArrayList<String> categories) {
        if (!ConfigEnhancementsTT.theorycrafting.weightResearchCategories) return original.call(random, bound);

        double totalWeight = 0.0;
        double[] weights = new double[bound];

        for (int i = 0; i < bound; i++) {
            weights[i] = 1.0 / (1.0 + Math.min(80, Math.max(0, data.getTotal(categories.get(i)))) / 20.0);
            totalWeight += weights[i];
        }

        double roll = random.nextDouble() * totalWeight;

        for (int i = 0; i < bound; i++) {
            roll -= weights[i];
            if (roll < 0.0) return i;
        }

        return bound - 1;
    }
}