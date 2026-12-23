package mod.emt.thaumictweaker.events;

import com.invadermonky.thaumicapi.api.event.living.CrimsonPortalSpawnEvent;
import mod.emt.thaumictweaker.network.PacketHandlerTT;
import mod.emt.thaumictweaker.network.packets.PacketFXCultistPortal;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.network.NetworkRegistry;

public class CrimsonPortalSpawnHandler {
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public void onCrimsonPortalSpawn(CrimsonPortalSpawnEvent event) {
        EntityLivingBase cultist = event.getEntityLiving();

        if (!cultist.world.isRemote) {
            PacketHandlerTT.INSTANCE.sendToAllAround(new PacketFXCultistPortal(cultist.posX, cultist.posY, cultist.posZ, cultist.width, cultist.height), new NetworkRegistry.TargetPoint(cultist.dimension, cultist.posX, cultist.posY, cultist.posZ, 64.0D));
        }
    }
}