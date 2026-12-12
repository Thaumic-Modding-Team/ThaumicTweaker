package mod.emt.thaumictweaker.events;

import baubles.api.BaublesApi;
import com.expandedevents.api.event.entity.living.TotemOfUndyingLocateEvent;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import thaumcraft.api.items.ItemsTC;

public class ExpandedEventsEventHandler {
    @SubscribeEvent
    public void onUndyingTotemSearchEvent(TotemOfUndyingLocateEvent event) {
        if(event.getEntityLiving() instanceof EntityPlayer && event.getTotem().isEmpty()) {
            EntityPlayer player = (EntityPlayer) event.getEntityLiving();
            int slot = BaublesApi.isBaubleEquipped(player, ItemsTC.charmUndying);
            if(slot >= 0) {
                event.setTotem(BaublesApi.getBaublesHandler(player).extractItem(slot, 1, false));
            }
        }
    }
}
