package mod.emt.thaumictweaker.mixins.entities;

import net.minecraft.entity.monster.EntityMob;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import thaumcraft.common.entities.monster.EntityEldritchCrab;
import thaumcraft.common.entities.monster.EntityFireBat;

@Mixin(value = EntityEldritchCrab.class, remap = false)
public abstract class EntityEldritchCrabMixin extends EntityMob {
    public EntityEldritchCrabMixin(World worldIn) {
        super(worldIn);
    }

    //Prevents fall damage
    @Override
    public void fall(float distance, float damageMultiplier) {
    }
}
