package mod.emt.thaumictweaker.mixins.client;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import mod.emt.thaumictweaker.api.IJarWobble;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.client.model.pipeline.LightUtil;
import org.lwjgl.opengl.GL11;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thaumcraft.client.renderers.models.block.ModelJar;
import thaumcraft.client.renderers.tile.TileJarRenderer;
import thaumcraft.common.tiles.essentia.TileJar;

@Mixin(value = TileJarRenderer.class, remap = false)
public abstract class TileJarRendererMixin extends TileEntitySpecialRenderer<TileJar> {
    @WrapOperation(method = "renderTileEntityAt", at = @At(value = "INVOKE", target = "Lorg/lwjgl/opengl/GL11;glTranslatef(FFF)V", ordinal = 0))
    private void thaumicTweaker$translateJar(float x, float y, float z, Operation<Void> original, TileJar tile) {
        if (tile instanceof IJarWobble) {
            IJarWobble jar = (IJarWobble) tile;
            y += Math.max(Math.abs(jar.thaumicTweaker$getWobbleX()), Math.abs(jar.thaumicTweaker$getWobbleZ())) / 150.0F;
        }

        original.call(x, y, z);
    }

    @WrapOperation(method = "renderTileEntityAt", at = @At(value = "INVOKE", target = "Lorg/lwjgl/opengl/GL11;glRotatef(FFFF)V", ordinal = 0))
    private void thaumicTweaker$rotateJar(float angle, float x, float y, float z, Operation<Void> original, TileJar tile) {
        original.call(angle, x, y, z);

        if (tile instanceof IJarWobble) {
            IJarWobble jar = (IJarWobble) tile;
            GlStateManager.rotate(jar.thaumicTweaker$getWobbleX(), 0.0F, 0.0F, 1.0F);
            GlStateManager.rotate(jar.thaumicTweaker$getWobbleZ(), 1.0F, 0.0F, 0.0F);
        }
    }

    @WrapOperation(method = "renderTileEntityAt", at = @At(value = "INVOKE", target = "Lorg/lwjgl/opengl/GL11;glDisable(I)V"))
    private void thaumicTweaker$disableState(int cap, Operation<Void> original) {
        switch (cap) {
            case GL11.GL_CULL_FACE:
                GlStateManager.disableCull();
                break;
            case GL11.GL_LIGHTING:
                GlStateManager.disableLighting();
                break;
            default:
                original.call(cap);
                break;
        }
    }

    @WrapOperation(method = "renderTileEntityAt", at = @At(value = "INVOKE", target = "Lorg/lwjgl/opengl/GL11;glEnable(I)V"))
    private void thaumicTweaker$enableState(int cap, Operation<Void> original) {
        switch (cap) {
            case GL11.GL_CULL_FACE:
                GlStateManager.enableCull();
                break;
            case GL11.GL_LIGHTING:
                GlStateManager.enableLighting();
                break;
            default:
                original.call(cap);
                break;
        }
    }

    @WrapOperation(method = "renderTileEntityAt", at = @At(value = "INVOKE", target = "Lorg/lwjgl/opengl/GL11;glColor4f(FFFF)V"))
    private void thaumicTweaker$colorJar(float red, float green, float blue, float alpha, Operation<Void> original) {
        GlStateManager.color(red, green, blue, alpha);
    }

    @WrapOperation(method = "renderTileEntityAt", at = @At(value = "INVOKE", target = "Lorg/lwjgl/opengl/GL11;glBlendFunc(II)V"))
    private void thaumicTweaker$blendJar(int sfactor, int dfactor, Operation<Void> original) {
        GlStateManager.blendFunc(sfactor, dfactor);
    }

    @Inject(method = "renderTileEntityAt", at = @At(value = "INVOKE", target = "Lthaumcraft/client/renderers/tile/TileJarRenderer;renderBrain(Lthaumcraft/common/tiles/devices/TileJarBrain;DDDF)V", shift = At.Shift.AFTER))
    private void thaumicTweaker$renderBrainJar(TileJar tile, double x, double y, double z, float f, CallbackInfo ci) {
        if (tile instanceof IJarWobble && tile.hasWorld()) {
            thaumicTweaker$renderJarModel(tile);
        }
    }

    @WrapOperation(method = "renderBrain", at = @At(value = "INVOKE", target = "Lthaumcraft/client/renderers/models/block/ModelJar;renderBrine()V"))
    private void thaumicTweaker$renderBrine(ModelJar model, Operation<Void> original) {
        GlStateManager.depthMask(false);
        GlStateManager.enableBlend();
        GlStateManager.blendFunc(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        model.Brine.render(0.0625F);
        GlStateManager.disableBlend();
        GlStateManager.depthMask(true);
    }

    @Unique
    private void thaumicTweaker$renderJarModel(TileJar tile) {
        BlockPos pos = tile.getPos();
        IBlockState state = tile.getWorld().getBlockState(pos);
        BlockRendererDispatcher dispatcher = Minecraft.getMinecraft().getBlockRendererDispatcher();
        IBakedModel bakedModel = dispatcher.getModelForState(state);
        GlStateManager.pushMatrix();
        GlStateManager.rotate(180.0F, 1.0F, 0.0F, 0.0F);
        GlStateManager.translate(-0.5F, 0.0F, -0.5F);
        bindTexture(TextureMap.LOCATION_BLOCKS_TEXTURE);
        RenderHelper.disableStandardItemLighting();
        GlStateManager.disableCull();
        thaumicTweaker$renderJarLid(tile, state, bakedModel);
        thaumicTweaker$renderJarGlass(tile, state, bakedModel);
        RenderHelper.enableStandardItemLighting();
        GlStateManager.popMatrix();
    }

    @Unique
    private void thaumicTweaker$renderJarLid(TileJar tile, IBlockState state, IBakedModel model) {
        GlStateManager.disableBlend();
        GlStateManager.depthMask(true);
        GlStateManager.enablePolygonOffset();
        GlStateManager.doPolygonOffset(-1.0F, -1.0F);
        thaumicTweaker$renderJarQuads(tile, state, model, true);
        GlStateManager.doPolygonOffset(0.0F, 0.0F);
        GlStateManager.disablePolygonOffset();
    }

    @Unique
    private void thaumicTweaker$renderJarGlass(TileJar tile, IBlockState state, IBakedModel model) {
        GlStateManager.depthMask(false);
        GlStateManager.enableBlend();
        GlStateManager.blendFunc(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        thaumicTweaker$renderJarQuads(tile, state, model, false);
        GlStateManager.disableBlend();
        GlStateManager.depthMask(true);
    }

    @Unique
    private void thaumicTweaker$renderJarQuads(TileJar tile, IBlockState state, IBakedModel model, boolean lid) {
        Tessellator tessellator = Tessellator.getInstance();
        BufferBuilder buffer = tessellator.getBuffer();
        int brightness = state.getPackedLightmapCoords(tile.getWorld(), tile.getPos());

        buffer.begin(GL11.GL_QUADS, DefaultVertexFormats.BLOCK);

        for (EnumFacing side : EnumFacing.values()) {
            for (BakedQuad quad : model.getQuads(state, side, 0L)) {
                if (thaumicTweaker$isLidQuad(quad) == lid) {
                    thaumicTweaker$renderJarQuad(buffer, quad, brightness);
                }
            }
        }

        for (BakedQuad quad : model.getQuads(state, null, 0L)) {
            if (thaumicTweaker$isLidQuad(quad) == lid) {
                thaumicTweaker$renderJarQuad(buffer, quad, brightness);
            }
        }

        tessellator.draw();
    }

    @Unique
    private void thaumicTweaker$renderJarQuad(BufferBuilder buffer, BakedQuad quad, int brightness) {
        buffer.addVertexData(quad.getVertexData());
        buffer.putBrightness4(brightness, brightness, brightness, brightness);

        float shade = LightUtil.diffuseLight(quad.getFace());

        for (int i = 1; i <= 4; ++i) {
            buffer.putColorMultiplier(shade, shade, shade, i);
        }
    }

    @Unique
    private boolean thaumicTweaker$isLidQuad(BakedQuad quad) {
        int[] data = quad.getVertexData();
        int stride = data.length / 4;

        for (int i = 0; i < 4; ++i) {
            float x = Float.intBitsToFloat(data[i * stride]);
            float y = Float.intBitsToFloat(data[i * stride + 1]);
            float z = Float.intBitsToFloat(data[i * stride + 2]);

            if (y < 0.75F || x < 0.3125F || x > 0.6875F || z < 0.3125F || z > 0.6875F) {
                return false;
            }
        }

        return true;
    }
}