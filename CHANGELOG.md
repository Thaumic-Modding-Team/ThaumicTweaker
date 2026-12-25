# Changelog ThaumicTweaker
## 1.3.9
### Added
- Added new animations to Brain in a Jar, based on Thaumcraft 3
- Added a new tweak to enable rune particles traveling from nearby research aid blocks toward the Research Table
- Added a new tweak to ensure that at least one theorycraft card does not require any items whenever an eligible item-free card is available
- Added a new tweak that increases the likelihood of drawing theorycraft cards belonging to research categories with higher accumulated progress
- Added a new tweak that prevents theorycraft cards from requiring vis crystals or essentia phials containing aspects that the player has not yet discovered through scanning
- Added fixes to the Crimson Praetor, he will now always spawn as a champion and properly generate a name
- Added fix for the Greater Crimson Portal's boss bar to work properly
- Added fix for the Giant Taintacle to display its champion modifier on the boss bar
- Added fix for a rare crash involving the Eldritch Warden spawn (Thaumic Augmentation)
- Added fix to prevent random leaves block decay on Thaumcraft trees
- Added fix to prevent the Eldritch Guardian fog effect from completely removing the world's fog after it is no longer active
- Added fix to prevent particles from still emitting during the pause screen
- Added fix that filters useless research categories from scanning and using curiosities
- Restored missing particles on Silverwood Leaves
- Restored missing particles on Crimson Portals
- Added loot table support for both portal entities
---
## 1.3.8
### Added
- Added tweak for adding new Infusion Altar augment blocks to adjust crafting speed and essentia cost
### Changed
- ThaumicTweaker now requires ThaumicAPI for some of its features
### Fixed
- Fixed crash with Expanded Events version 1.3.5+

---

## 1.3.7
### Added
- Added a new tweak to have an enhanced first person based on Thaumcraft 4 for the Thaumometer
- Added missing animation that played when Hungry Chests ate an item
- Added Expanded Events compat for the Charm of Undying protecting the player from death
- Added fix for Exchange focus effect not functioning with modded gauntlets
- Added a new tweak that allows scrolling through research and recipe pages using the mouse wheel
- Added a new tweak that allows right-clicking to exit research pages or close overlays 
- Restored unused theorycrafting cards (Draconic Studies and Find Truth) back into the research minigame
- Restored an unused research aid (Dragon Egg) back into the research minigame, this is required to encounter the Draconic Studies card
- Added fix to the Analyze theorycraft card, which originally didn't appear in the research minigame despite being registered
### Changed
- Made Eldritch Crabs no longer take fall damage
---

## 1.3.6
### Fixed
- Fixed max charge tooltip

---

## 1.3.5
### Added
- Added tweak to display the maximum Vis charge items can hold
### Changed
- Changed Nerfed Healing Effect overhaul logic to slightly decrease heal potency
### Fixed
- Fixed Nerfed Heal Focus Effect overhaul being enabled by default

---

## 1.3.4
### Added
- Added fluid support to the Brain in a Jar
### Changed
- Improved autocomplete tab logic when using the `/tc research` command
### Fixed
- Fixed Enhanced `/tc` command breaking `/tc reload`

---

## 1.3.3
### Fixed
- Fixed Flux Rift drain fix causing rifts to disappear when they're interacted by Thaumic Augmentation's Metaspatial Extruder

---

## 1.3.2
### Changed
- Ars Magica 2: Rekindled ores are now supported by Sounding Color Overrides
### Fixed
- Fixed Firebat hitbox eye height
- Fixed a server crash with scanning

---

## 1.3.1
### Added
- Hand mirrors can now be placed directly onto pedestals
- Added tweak to enable Furious Zombies spawning at night (moved from New Crimson Revelations)

---

## 1.3.0
### Added
- Fully merged Thaumic Inventory Scanning into the mod with major improvements
- Restored Flux Rift drain fix, it has been removed from Thaumcraft Fix since v1.1.10
- Added Nerfed Heal Focus Effect overhaul to prevent the Heal Focus Effect from being too overpowered
### Fixed
- Fixed all void tools re-equipping when repairing
- Fixed most void tools not having `Lesser Sapping` on their tooltips
- Fixed Sword of Zephyr being interrupted when durability is lost during its whirlwind ability
- Fixed Thaumic Augmentation Impetus Diffuser not being affected by ThaumicTweaker Void Siphon tweaks
- Fixed Thaumic Augmentation rift jar being unable to capture rifts when Flux Rift drain fix is active
### Changed
- Modified `TileVoidSiphonMixin` to support upcoming ThaumicAPI handling

---

## 1.2.4
### Added
- Added tweak to adjust Goggles of Revealing vis discount
- Added tweak to adjust Thaumaturge's Armor vis discounts
### Fixed
- Fixed enhanced research command searching for player in the wrong index

---

## 1.2.3
### Added
- Added `/thaumcraft` and `/tc` enhancement, adding additional features and tab completion to in-game commands
- Added `/tc chunkvis`, this allows you to control the amount of vis on any chunk
### Fixed
- Fixed Champion mob effects not matching their name

---

## 1.2.2
### Removed
- Removed GUI position enhancements (merged into Thaumcraft Fix)
- Removed Pech Trade item render fix (merged into Thaumcraft Fix)
- Removed Caster's Gauntlet HUD render fixes (merged into Thaumcraft Fix)
- Removed Caster's Gauntlet keybind fix (merged into Thaumcraft Fix)
- Removed Control Seal: Use fix (merged into Thaumcraft Fix)
- Removed Exploration Research fix (merged into Thaumcraft Fix)
- Removed Flux Rift drain fix (merged into Thaumcraft Fix)
- Removed FXPollution packet fix (merged into Thaumcraft Fix)
- Removed Giant Taintacle render fix (merged into Thaumcraft Fix)
- Removed Primordial Pearl drop fix (merged into Thaumcraft Fix)
- Removed Research Table shift-click fix (merged into Thaumcraft Fix)
- Removed Thaumcraft Banner Phial interaction fix (merged into Thaumcraft Fix)
- Removed Thaumatorium fix (merged into Thaumcraft Fix)

---

## 1.2.1
### Fixed
- Fixed crash when loading server environments

---

## 1.2.0
### Added
- Added enhancement adding comparator output to Arcane Pedestals
- Added enhancement allowing Goggles of Revealing to attach to Thaumium and Void Metal Helmets
- Added fix for plan focus causing errorred GUI textures
- Added tweak disabling item interaction on boiling Crucibles
- Added tweak blacklisting entities from spreading Flux Phage
- Added tweak disabling Thaumonomicon category zoom
- Added tweak giving the Fortress Armor knockback resistance
- Added tweak to override or add Sounding Infusion Enchant particle colors
- Added wuss mode tweak disabling research requirements

---

## 1.1.1
### Fixed
- Fixed mod name
- Fixed a crash when loaded with TickCentral

### Removed
- Removed fix for Eldritch Crab death rotation, it was relocated to Thaumcraft Fix

---

## 1.1.0
### Added
- Added fix for Caster's Gauntlet causing erroring GUI textures when held in mainhand
- Added fix for Caster's Gauntlet GUI not shifting correctly when held in offhand
- Added fix for Flux Rifts not collapsing when fully consumed by Void Siphons
- Added fix for Giant Taintacles spawning with reduced health
- Added fix for Giant Taintacle model render error spam
- Added fix for Golems voiding held items when interacting with Use Seals with "Can use empty hand" enabled
- Added fix for Primordial Pearls spawned by boss kills maintaining momentum
- Added fix for Primordial Pearls spawned by boss kills floating 3-4 blocks above boss kill location
- Added fix for Thaumcraft not rewarding exploration research correctly
- Added enhancement adding an effect over the player's health bar whenenever runic shielding is active
- Added enhancement suppressing Warp events while player is in creative mode
- Added enhancement supporting Research entry subtitles
- Added enhancement supporting Forbidden Knowledge Research subtitles
- Added tweak increasing vertical search range when the research table scans for nearby research aids
- Added tweak supporting additional Crucible heat sources
- Added tweak allowing mobs to spawn as Champions
- Added tweak to use overhauled Runic Shielding system
- Added tweak allowing increasing or decreasing damage dealt by Liquid Death
- Added tweak allowing Fortune to increase Refining infusion cluster drop chance
- Added tweak to modify Refining infusion cluster drop chance
- Added tweak to modify Sounding infusion search radius
- Added scripting method to add addition drops to Collapsing Flux Rifts

### Changed
### Fixed
- Fixed GroovyScript example generation resulting in invalid SpecialMiningResult code
- Fixed GroovyScript PechTrade addition methods throwing incorrect error

---

## 1.0.1
### Fixes
- Fixed crash caused by unchecked EntityPlayer cast on damage event

---

## 1.0.0
First release!
