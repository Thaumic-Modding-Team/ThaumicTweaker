package mod.emt.thaumictweaker.mixins.entities;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.World;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import thaumcraft.common.entities.monster.boss.EntityCultistLeader;
import thaumcraft.common.entities.monster.boss.EntityThaumcraftBoss;
import thaumcraft.common.lib.utils.EntityUtils;

@Mixin(value = EntityCultistLeader.class, remap = false)
public abstract class EntityCultistLeaderBossMixin extends EntityThaumcraftBoss {
    public EntityCultistLeaderBossMixin(World worldIn) {
        super(worldIn);
    }

    @Inject(method = "onInitialSpawn", at = @At("HEAD"), remap = true)
    private void initializeChampion(DifficultyInstance diff, IEntityLivingData data, CallbackInfoReturnable<IEntityLivingData> cir) {
        if (!this.world.isRemote) {
            EntityUtils.makeChampion(this, true);
        }
    }

    @ModifyExpressionValue(method = "generateName",
            at = @At(
                    value = "CONSTANT",
                    args = "stringValue=entity.Thaumcraft.CultistLeader.name.custom"
            )
    )
    private String fixBossName(String original) {
        return "thaumictweaker.text.entity.cultist_leader";
    }

    @Override
    public void setCustomNameTag(@NotNull String name) {
        super.setCustomNameTag(name);

        if (this.bossInfo != null) {
            this.bossInfo.setName(this.getDisplayName());
        }
    }

    @Inject(method = "readEntityFromNBT", at = @At("TAIL"), remap = true)
    private void updateBossName(NBTTagCompound nbt, CallbackInfo ci) {
        this.bossInfo.setName(this.getDisplayName());
    }
}