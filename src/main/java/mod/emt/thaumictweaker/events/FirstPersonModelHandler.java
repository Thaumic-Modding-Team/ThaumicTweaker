
package mod.emt.thaumictweaker.events;

import mod.emt.thaumictweaker.ThaumicTweaker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderPlayer;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumHandSide;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RayTraceResult;
import net.minecraftforge.client.event.RenderSpecificHandEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.AspectHelper;
import thaumcraft.api.aspects.AspectList;
import thaumcraft.api.aspects.IAspectContainer;
import thaumcraft.api.research.ScanningManager;
import thaumcraft.client.lib.UtilsFX;
import thaumcraft.common.entities.EntityFluxRift;
import thaumcraft.common.items.tools.ItemThaumometer;
import thaumcraft.common.lib.crafting.ThaumcraftCraftingManager;
import thaumcraft.common.lib.utils.EntityUtils;

// Recreates the first person Thaumometer from Thaumcraft 4 (1.7.10)
// TODO: Maybe a config option where you can set a specific research for the scanning text to show?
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
        float f1 = -0.2F * MathHelper.sin(swingProgress * (float) Math.PI);
        float f2 = -0.4F * MathHelper.sin(f * (float) Math.PI);
        GlStateManager.pushMatrix();
        GlStateManager.translate(0.0F, -f1 / 2.0F, f2);
        GlStateManager.translate(0.0F, 0.04F + equipProgress * -1.2F, -0.72F);
        renderArms();
        float f4 = MathHelper.sin(f * (float) Math.PI);
        GlStateManager.rotate(f4 * 10.0F, 1.0F, 0.0F, 0.0F);
        GlStateManager.translate(0.135F, -0.155F, 0.4F);
        GlStateManager.scale(0.25F, 0.25F, 0.25F);
        mc.getItemRenderer().renderItemSide(player, stack, ItemCameraTransforms.TransformType.FIRST_PERSON_RIGHT_HAND, false);
        renderThaumometerScreen(player);
        GlStateManager.popMatrix();
    }

    private static void renderThaumometerScreen(EntityPlayerSP player) {
        Entity target = EntityUtils.getPointedEntity(player.world, player, 1.0, 9.0, 0.0F, true);
        RayTraceResult mop = null;

        if (target == null) {
            mop = player.rayTrace(16.0D, mc.getRenderPartialTicks());
        }

        String text = "";
        AspectList aspects = null;
        String subtitle = "";

        if (target != null) {
            if (target instanceof EntityFluxRift) {
                EntityFluxRift rift = (EntityFluxRift) target;
                subtitle = I18n.format("subtitle." + ThaumicTweaker.MOD_ID + ".rift.stability") + " " + I18n.format(
                        "subtitle." + ThaumicTweaker.MOD_ID + ".rift." + rift.getStability()) + ", " + I18n.format(
                        "subtitle." + ThaumicTweaker.MOD_ID + ".rift.size") + " " + rift.getRiftSize();
            } else {
                subtitle = ScanningManager.isThingStillScannable(player, target) ? I18n.format("subtitle." + ThaumicTweaker.MOD_ID + ".scanning.true") : I18n.format("subtitle." + ThaumicTweaker.MOD_ID + ".scanning.false");
            }
            if (target instanceof EntityItem) {
                ItemStack stack = ((EntityItem) target).getItem();
                if (!stack.isEmpty()) {
                    text = stack.getDisplayName();
                    aspects = ThaumcraftCraftingManager.getObjectTags(stack);
                }
            } else {
                text = target.getDisplayName().getFormattedText();
                aspects = AspectHelper.getEntityAspects(target);
            }

        } else if (mop != null && mop.typeOfHit == RayTraceResult.Type.BLOCK) {
            BlockPos pos = mop.getBlockPos();
            subtitle = ScanningManager.isThingStillScannable(player, pos) ? I18n.format("subtitle." + ThaumicTweaker.MOD_ID + ".scanning.true") : I18n.format("subtitle." + ThaumicTweaker.MOD_ID + ".scanning.false");

            TileEntity tile = player.world.getTileEntity(pos);
            if (tile instanceof IAspectContainer) {
                aspects = ((IAspectContainer) tile).getAspects();
            }

            ItemStack stack = ScanningManager.getItemFromParms(player, pos);
            if (stack != null && !stack.isEmpty()) {
                text = stack.getDisplayName();

                if (aspects == null) {
                    aspects = ThaumcraftCraftingManager.getObjectTags(stack);
                }
            } else {
                text = player.world.getBlockState(pos).getBlock().getLocalizedName();
            }
        }

        GlStateManager.pushMatrix();
        GlStateManager.translate(-0.525F, 0.375F, -0.8F);
        GlStateManager.rotate(180.0F, 1.0F, 0.0F, 0.0F);
        GlStateManager.disableDepth();
        GlStateManager.depthMask(false);

        if (aspects != null && aspects.size() > 0) {
            renderThaumometerAspects(player, aspects);
        }

        if (!text.isEmpty()) {
            renderThaumometerText(player, text);
        }

        if (!subtitle.isEmpty()) {
            renderThaumometerSubtitle(subtitle);
        }

        GlStateManager.depthMask(true);
        GlStateManager.enableDepth();
        GlStateManager.popMatrix();
    }

    private static void renderThaumometerAspects(EntityPlayerSP player, AspectList aspects) {
        int posX = 0;
        int posY = 0;
        int aa = aspects.size();
        int baseX = Math.min(5, aa) * 8;

        for (Aspect aspect : aspects.getAspectsSortedByName()) {
            GlStateManager.pushMatrix();
            GlStateManager.scale(0.015F, 0.015F, 0.015F);

            int j = (int) (190.0F + MathHelper.sin((float) (posX + player.ticksExisted - player.world.rand.nextInt(2))) * 10.0F + 10.0F);
            int k = j % 65536;
            int l = j / 65536;

            OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, (float) k, (float) l);
            UtilsFX.drawTag(-baseX + posX * 16, -8 + posY * 16, aspect, (float) aspects.getAmount(aspect), 0, 0.01, 1, 1.0F, false);
            GlStateManager.popMatrix();

            ++posX;

            if (posX >= 5 - posY) {
                posX = 0;
                ++posY;
                aa -= 5 - posY;
                baseX = Math.min(5 - posY, aa) * 8;
            }
        }
    }

    private static void renderThaumometerText(EntityPlayerSP player, String text) {
        RenderHelper.disableStandardItemLighting();
        GlStateManager.pushMatrix();
        GlStateManager.disableLighting();
        GlStateManager.disableDepth();
        GlStateManager.enableBlend();
        GlStateManager.blendFunc(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE);

        int j = (int) (190.0F + MathHelper.sin((float) player.ticksExisted) * 10.0F + 10.0F);
        int k = j % 65536;
        int l = j / 65536;

        OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, (float) k, (float) l);
        GlStateManager.translate(0.0F, -0.65F, 0.0F);

        int sw = mc.fontRenderer.getStringWidth(text);
        float scale = 0.012F;

        if (sw > 90) {
            scale -= 5.0E-5F * (float) (sw - 90);
        }

        GlStateManager.scale(scale, scale, scale);
        mc.fontRenderer.drawString(text, (float) -sw / 2, 0, 16777215, false);
        GlStateManager.disableBlend();
        GlStateManager.enableLighting();
        GlStateManager.enableDepth();
        GlStateManager.popMatrix();
        RenderHelper.enableStandardItemLighting();
    }

    private static void renderThaumometerSubtitle(String text) {
        RenderHelper.disableStandardItemLighting();
        GlStateManager.pushMatrix();
        GlStateManager.enableBlend();
        GlStateManager.blendFunc(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE);
        GlStateManager.translate(0.0F, -0.40F, 0.0F);

        int sw = mc.fontRenderer.getStringWidth(text);
        int color;

        if (text.startsWith(I18n.format("subtitle." + ThaumicTweaker.MOD_ID + ".rift.stability"))) {
            color = 13395711;
        } else if (text.equals(I18n.format("subtitle." + ThaumicTweaker.MOD_ID + ".scanning.true"))) {
            color = 15642134;
        } else {
            color = 16733525;
        }

        GlStateManager.scale(0.009F, 0.009F, 0.009F);
        mc.fontRenderer.drawString(text, (float) -sw / 2, 0, color, false);
        GlStateManager.disableBlend();
        GlStateManager.popMatrix();
        RenderHelper.enableStandardItemLighting();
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
