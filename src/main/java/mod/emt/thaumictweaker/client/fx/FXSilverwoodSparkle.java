package mod.emt.thaumictweaker.client.fx;

import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import thaumcraft.client.fx.particles.FXGeneric;

@SideOnly(Side.CLIENT)
public class FXSilverwoodSparkle extends FXGeneric {
    public FXSilverwoodSparkle(World world, double x, double y, double z) {
        super(world, x, y, z, 0.0D, 0.0D, 0.0D);
        int multiplier = 6;
        int age = 3 * multiplier;
        float scale = (0.5F + world.rand.nextFloat() * 0.5F) * 2.0F * 2.0F;
        this.setSize(0.01F, 0.01F);
        this.setMaxAge(age);
        this.setGravity(0.0F);
        this.setSlowDown(0.908D);
        this.setNoClip(false);
        this.setGridSize(64);
        this.setParticles(256, 3, multiplier);
        this.setLoop(true);
        this.setLayer(0);
        this.setAlphaF(1.0F);
        this.setScale(scale * (age + 1.0F) / age, scale / age);
        this.setRBGColorF(0.2F, 0.5F + world.rand.nextFloat() * 0.3F, 0.6F + world.rand.nextFloat() * 0.3F);
    }

    @Override
    public int getBrightnessForRender(float partialTicks) {
        return 0xF000F0;
    }
}