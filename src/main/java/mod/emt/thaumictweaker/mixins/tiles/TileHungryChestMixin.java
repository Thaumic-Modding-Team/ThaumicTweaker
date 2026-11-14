package mod.emt.thaumictweaker.mixins.tiles;

import net.minecraft.tileentity.TileEntityChest;

import org.spongepowered.asm.mixin.Mixin;

import thaumcraft.common.tiles.devices.TileHungryChest;

// Restores Hungry Chest nom animation from Thaumcraft 4 (1.7.10)
@Mixin(value = TileHungryChest.class, remap = false)
public abstract class TileHungryChestMixin extends TileEntityChest {
    @Override
    public boolean receiveClientEvent(int id, int type) {
        if (id == 2) {
            if (this.lidAngle < type / 10.0F) {
                this.lidAngle = type / 10.0F;
            }
            return true;
        }

        return super.receiveClientEvent(id, type);
    }
}
