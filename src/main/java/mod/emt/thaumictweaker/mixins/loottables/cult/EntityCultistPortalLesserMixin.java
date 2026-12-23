package mod.emt.thaumictweaker.mixins.loottables.cult;

import mod.emt.thaumictweaker.util.libs.LootTablesTT;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import thaumcraft.common.entities.monster.cult.EntityCultistPortalLesser;

@Mixin(value = EntityCultistPortalLesser.class, remap = false)
public abstract class EntityCultistPortalLesserMixin extends EntityMob {
    public EntityCultistPortalLesserMixin(World worldIn) {
        super(worldIn);
    }

    @Override
    protected @Nullable ResourceLocation getLootTable() {
        return LootTablesTT.LESSER_CRIMSON_PORTAL;
    }
}