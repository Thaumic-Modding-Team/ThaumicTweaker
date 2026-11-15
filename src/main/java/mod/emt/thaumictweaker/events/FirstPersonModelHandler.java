
package mod.emt.thaumictweaker.events;

import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumHandSide;
import net.minecraft.util.math.MathHelper;

import net.minecraftforge.client.event.RenderSpecificHandEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

import thaumcraft.common.items.tools.ItemThaumometer;

// Recreates the first person Thaumometer from Thaumcraft 4 (1.7.10)
public class FirstPersonModelHandler {
    private static final Minecraft mc = Minecraft.getMinecraft();

    @SubscribeEvent
    public void onRenderThaumometer(RenderSpecificHandEvent event) {
        EntityPlayerSP player = mc.player;

        if (player == null || mc.gameSettings.thirdPersonView != 0) {
            return;
        }

        ItemStack mainHand = player.getHeldItemMainhand();
        ItemStack offHand = player.getHeldItemOffhand();
        ItemStack stack = event.getItemStack();

        boolean isThaumometerMainhand = !mainHand.isEmpty() && mainHand.getItem() instanceof ItemThaumometer;
        boolean isThaumometerOffhand = !offHand.isEmpty() && offHand.getItem() instanceof ItemThaumometer;
        boolean isThaumometerStack = !stack.isEmpty() && stack.getItem() instanceof ItemThaumometer;
        boolean renderThaumometer = isThaumometerMainhand || isThaumometerOffhand || isThaumometerStack;

        if (!renderThaumometer) {
            return;
        }

        event.setCanceled(true);

        if (event.getHand() != EnumHand.MAIN_HAND) {
            return;
        }

        ItemStack renderStack;
        if (isThaumometerStack || isThaumometerMainhand) {
            renderStack = isThaumometerStack ? stack : mainHand;
        } else {
            renderStack = offHand;
        }

        renderThaumometerModel(player, renderStack, event.getEquipProgress(), event.getSwingProgress());
    }

    private static void renderThaumometerModel(EntityPlayerSP player, ItemStack stack, float equipProgress, float swingProgress) {
        float f = MathHelper.sqrt(swingProgress);
        float f1 = -0.2F * MathHelper.sin(swingProgress * (float)Math.PI);
        float f2 = -0.4F * MathHelper.sin(f * (float)Math.PI);
        GlStateManager.pushMatrix();

        try {
            GlStateManager.translate(0.0F, -f1 / 2.0F, f2);
            GlStateManager.translate(0.0F, 0.04F + equipProgress * -1.2F, -0.72F);
            renderArms();
            float f4 = MathHelper.sin(f * (float)Math.PI);
            GlStateManager.rotate(f4 * 10.0F, 1.0F, 0.0F, 0.0F);
            GlStateManager.translate(0.135F, -0.155F, 0.4F);
            GlStateManager.scale(0.25F, 0.25F, 0.25F);
            mc.getItemRenderer().renderItemSide(player, stack, ItemCameraTransforms.TransformType.FIRST_PERSON_RIGHT_HAND, false);
        } finally {
            GlStateManager.popMatrix();
        }
    }

    private static void renderArms() {
        if (!mc.player.isInvisible()) {
            GlStateManager.disableCull();
            GlStateManager.pushMatrix();
            GlStateManager.rotate(90.0F, 0.0F, 1.0F, 0.0F);
            renderArm(EnumHandSide.RIGHT);
            renderArm(EnumHandSide.LEFT);
            GlStateManager.popMatrix();
            GlStateManager.enableCull();
        }
    }


    private static void renderArm(EnumHandSide handSide) {
        mc.getTextureManager().bindTexture(mc.player.getLocationSkin());
        Render<?> render = mc.getRenderManager().getEntityRenderObject(mc.player);

        if (render instanceof RenderPlayer) {
            RenderPlayer renderPlayer = (RenderPlayer) render;
            GlStateManager.pushMatrix();

            float f = handSide == EnumHandSide.RIGHT ? 1.0F : -1.0F;

            GlStateManager.rotate(92.0F, 0.0F, 1.0F, 0.0F);
            GlStateManager.rotate(45.0F, 1.0F, 0.0F, 0.0F);
            GlStateManager.rotate(f * -41.0F, 0.0F, 0.0F, 1.0F);
            GlStateManager.translate(f * 0.3F, -1.05F, 0.35F);

            if (handSide == EnumHandSide.RIGHT) {
                renderPlayer.renderRightArm(mc.player);
            } else {
                renderPlayer.renderLeftArm(mc.player);
            }

            GlStateManager.popMatrix();
        }
    }
}
