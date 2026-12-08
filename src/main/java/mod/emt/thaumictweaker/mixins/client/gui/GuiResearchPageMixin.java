package mod.emt.thaumictweaker.mixins.client.gui;

import mod.emt.thaumictweaker.config.ConfigEnhancementsTT;
import mod.emt.thaumictweaker.config.ConfigWussModeTT;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thaumcraft.client.gui.GuiResearchPage;
import thaumcraft.common.lib.SoundsTC;

import java.io.IOException;
import java.util.Arrays;

@SideOnly(Side.CLIENT)
@Mixin(value = GuiResearchPage.class, remap = false)
public abstract class GuiResearchPageMixin extends GuiScreen {
    @Shadow boolean hasAllRequisites;
    @Shadow boolean[] hasItem;
    @Shadow boolean[] hasCraft;
    @Shadow boolean[] hasResearch;
    @Shadow boolean[] hasKnow;
    @Shadow int recipePage;
    @Shadow int recipePageMax;
    @Shadow boolean hasRecipePages;
    @Shadow static ResourceLocation shownRecipe;
    @Shadow private boolean showingAspects;
    @Shadow private boolean showingKnowledge;
    @Shadow protected abstract void nextPage();
    @Shadow protected abstract void prevPage();

    @Inject(method = "checkRequisites", at = @At("TAIL"))
    private void checkRequisitesMixin(CallbackInfo ci) {
        if(!this.hasAllRequisites) {
            boolean hasCrafts = true;
            boolean hasItems = true;
            boolean hasKnowledge = true;
            boolean hasTheory = true;
            if (this.hasCraft != null) {
                if(ConfigWussModeTT.disableResearchRequirements.disableCraftsRequirements) {
                    Arrays.fill(this.hasCraft, true);
                } else {
                    for (boolean has : this.hasCraft) {
                        if (!has) {
                            hasCrafts = false;
                            break;
                        }
                    }
                }
            }
            if (this.hasItem != null) {
                if(ConfigWussModeTT.disableResearchRequirements.disableItemRequirements) {
                    Arrays.fill(this.hasItem, true);
                } else {
                    for (boolean has : this.hasItem) {
                        if (!has) {
                            hasItems = false;
                            break;
                        }
                    }
                }
            }
            if (this.hasKnow != null) {
                if(ConfigWussModeTT.disableResearchRequirements.disableKnowledgeRequirements) {
                    Arrays.fill(this.hasKnow, true);
                } else {
                    for(boolean has : this.hasKnow) {
                        if(!has) {
                            hasKnowledge = false;
                            break;
                        }
                    }
                }
            }
            if (this.hasResearch != null) {
                if(ConfigWussModeTT.disableResearchRequirements.disableTheoryRequirements) {
                    Arrays.fill(this.hasResearch, true);
                } else {
                    for(boolean has : this.hasResearch) {
                        if(!has) {
                            hasTheory = false;
                            break;
                        }
                    }
                }
            }
            if (hasCrafts && hasItems && hasKnowledge && hasTheory) {
                this.hasAllRequisites = true;
            }
        }
    }

    @Override
    public void handleMouseInput() throws IOException {
        super.handleMouseInput();

        if(!ConfigEnhancementsTT.researchPageNavigation.enableMouseWheelNavigation) {
            return;
        }

        int wheel = Mouse.getEventDWheel();
        if(wheel == 0 || this.showingAspects || this.showingKnowledge) {
            return;
        }

        if(shownRecipe != null) {
            if(!this.hasRecipePages) {
                return;
            }

            if(wheel > 0 && this.recipePage < this.recipePageMax) {
                ++this.recipePage;
                this.mc.player.playSound(SoundsTC.page, 0.7F, 0.9F);
            } else if(wheel < 0 && this.recipePage > 0) {
                --this.recipePage;
                this.mc.player.playSound(SoundsTC.page, 0.7F, 0.9F);
            }

            return;
        }

        if (wheel < 0) {
            this.nextPage();
        } else {
            this.prevPage();
        }
    }

    @Inject(method = "mouseClicked(III)V", at = @At("HEAD"), cancellable = true, remap = true)
    private void rightClickMixin(int par1, int par2, int par3, CallbackInfo ci) throws IOException {
        if(par3 == 1 && ConfigEnhancementsTT.researchPageNavigation.enableRightClickExit) {
            ci.cancel();
            this.keyTyped('\0', Keyboard.KEY_ESCAPE);
        }
    }
}
