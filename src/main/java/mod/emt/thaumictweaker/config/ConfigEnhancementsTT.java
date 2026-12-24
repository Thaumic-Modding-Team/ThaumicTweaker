package mod.emt.thaumictweaker.config;

import com.cleanroommc.configanytime.ConfigAnytime;
import mod.emt.thaumictweaker.ThaumicTweaker;
import net.minecraftforge.common.config.Config;

@Config.LangKey("config." + ThaumicTweaker.MOD_ID + ":enhancements")
@Config(
        modid = ThaumicTweaker.MOD_ID,
        name = ThaumicTweaker.MOD_ID + "/" + ThaumicTweaker.MOD_NAME + " - Enhancements"
)
public class ConfigEnhancementsTT {
    @Config.Name("Enable Focus Effects")
    @Config.Comment("Revamps the spell cast sounds of certain focus effects for better variety.")
    public static boolean enableFocusEffects = true;

    @Config.Name("Enable Crimson Portal Particles")
    @Config.Comment("Restores missing particles from Thaumcraft 5 to the Crimson Portals.")
    public static boolean enableCrimsonPortalParticles = true;

    @Config.Name("Enable Goggled Armor")
    @Config.Comment("Allows the Goggles of Revealing to be attached to the Thaumium and Void Metal Helmets with infusion.")
    public static boolean enableGoggledArmor = true;

    @Config.Name("Enable Arcane Pedestal Comparator")
    @Config.Comment("Adds comparator output values to the Arcane Pedestal.")
    public static boolean enablePedestalComparator = true;

    @Config.Name("Enable Improved Commands")
    @Config.Comment({
            "Rewrites the `/thaumcraft` and `/tc` commands so they have additional features and support tab",
            "completion. The commands themselves are unchanged."
    })
    public static boolean enableImprovedCommands = true;

    @Config.Name("Enable Research Aid Tooltips")
    @Config.Comment("Adds tooltips to items that can be used as research aids.")
    public static boolean enableResearchAidTooltips = true;

    @Config.Name("Enable Research Subtitles")
    @Config.Comment
            ({
                    "Enables support for additional subtitle text located underneath the research name in the Thaumonomicon.",
                    "If no subtitle text is found nothing will be shown.",
                    "Should you want to add your own text, you can add the translation key to a .lang file. The translation",
                    "key is normally the research title key ending with '.subtitle'. For example, the subtitle language key",
                    "for Warp research would be \"research.WARP.title.subtitle\"."
            })
    public static boolean enableResearchSubtitles = true;
    
    @Config.Name("Enable Warp Research Subtitles")
    @Config.Comment
    ({
            "Enables support for additional subtitle text for forbidden knowledge research entries.",
            "The subtitle will display how dangerous the warp for that research is."
    })
    public static boolean enableResearchWarpSubtitles = true;

    @Config.Name("Inventory Scanning")
    public static InventoryScanningCategory inventoryScanning = new InventoryScanningCategory();

    @Config.Name("Research Page Navigation")
    public static ResearchPageNavigationCategory researchPageNavigation = new ResearchPageNavigationCategory();

    @Config.Name("Theorycrafting")
    public static TheorycraftingCategory theorycrafting = new TheorycraftingCategory();

    @Config.Name("Suppress Creative Warp Events")
    @Config.Comment("Suppresses Warp Events for players in Creative mode.")
    public static boolean suppressCreativeWarpEvents = true;

    @Config.RequiresMcRestart
    @Config.Name("Warding Effect")
    @Config.Comment("Adds an effect on top of a player's heath bar whenever Runic Warding is active.")
    public static boolean wardingEffect = true;

    public static class InventoryScanningCategory {
        @Config.RequiresMcRestart
        @Config.Name("Enable Inventory Scanning")
        @Config.Comment({
                "Enables Thaumcraft inventory scanning when hovering over an inventory item while holding a Thaumometer",
                "in the cursor. This feature will automatically disable itself when the Thaumic Inventory Scanning mod",
                "is loaded."
        })
        public boolean enableInventoryScanning = true;

        @Config.Name("Render Aspects")
        @Config.Comment("Renders item aspects when hovering over previously scanned items with the Thaumometer in the cursor.")
        public boolean renderAspects = true;

        @Config.Name("Scanning Progress Sound")
        @Config.Comment("Continuously plays a sound while scanning is in progress, similar to the scanning functionality from 1.7.10 (Thaumcraft 4).")
        public boolean scanningProgressSound = false;

        @Config.RangeInt(min = 1, max = 100)
        @Config.Name("Scan Time")
        @Config.Comment("The amount of time, in ticks, it takes to scan an item with inventory scanning.")
        public int timeToScan = 30;
    }

    public static class ResearchPageNavigationCategory {
        @Config.Name("Mouse Wheel Page Navigation")
        @Config.Comment("Allows scrolling the mouse wheel up and down to turn research and recipe pages.")
        public boolean enableMouseWheelNavigation = true;

        @Config.Name("Right-Click to Exit")
        @Config.Comment("Allows right-clicking to exit research pages or close overlays.")
        public boolean enableRightClickExit = true;
    }

    public static class TheorycraftingCategory {
        @Config.Name("Guarantee Item-Free Card")
        @Config.Comment("Ensures that at least one theorycraft card does not require any items whenever an eligible item-free card is available.")
        public boolean guaranteeItemFreeCard = true;

        @Config.Name("Require Discovered Aspects")
        @Config.Comment("Prevents theorycraft cards from requiring vis crystals or essentia phials containing aspects that the player has not yet discovered through scanning.")
        public boolean requireDiscoveredAspects = true;

        @Config.Name("Restore Unused Theorycraft Cards")
        @Config.Comment({"Restores the Draconic Studies and Find Truth cards back into the theorycrafting minigame.", "Dragonic Studies requires the Dragon Egg as a research aid to encounter."})
        public boolean restoreUnusedCards = true;

        @Config.Name("Weighted Research Categories")
        @Config.Comment("Increases the likelihood of drawing theorycraft cards belonging to research categories with higher accumulated progress.")
        public boolean weightResearchCategories = true;
    }

    static {
        ConfigAnytime.register(ConfigEnhancementsTT.class);
    }
}
