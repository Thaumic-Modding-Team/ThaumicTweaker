package mod.emt.thaumictweaker.mixins.research;

import com.invadermonky.thaumicapi.utils.helpers.ResearchHelper;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import thaumcraft.api.research.ResearchCategory;
import thaumcraft.common.lib.research.ScanGeneric;

import java.util.Arrays;
import java.util.Collection;

@Mixin(value = ScanGeneric.class, remap = false)
public abstract class ScanGenericMixin {
    @ModifyExpressionValue(method = "onSuccess", at = @At(value = "INVOKE", target = "Ljava/util/LinkedHashMap;values()Ljava/util/Collection;"))
    private Collection<ResearchCategory> thaumicTweaker$filterScanningCategories(Collection<ResearchCategory> categories) {
        return Arrays.asList(ResearchHelper.getResearchCategories());
    }
}