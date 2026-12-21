# Weavers Paradise

Weavers Paradise is a Minecraft mod about crafting, dyeing and wearing customizable clothing. Create fabrics, sew outfits, combine colors and special dye effects, and express yourself beyond vanilla armor.

## Version Support

### Supported

| Loader | Minecraft Version |
|--------|-------------------|
| NeoForge | 1.21.1 |
| Fabric | 1.21.1 |
| Forge | 1.20.1 |

Version 1.7 is developed using a shared codebase for Fabric and NeoForge on Minecraft 1.21.1. The Forge 1.20.1 release is currently on an older version of the mod.

### Planned

| Loader | Minecraft Version |
|--------|-------------------|
| NeoForge | 1.21 |
| Fabric | 1.21 |
| Fabric | 1.20.1 |

### Not Planned

| Loader | Minecraft Version | Reason |
|--------|-------------------|--------|
| Forge | 1.19.2 and older | Would require significant code changes |
| Fabric | 1.19.2 and older | Would require significant code changes |

## Dependencies

- **VortyLib** - Required on Fabric and NeoForge for version 1.7.
- **Curios API** - Required on NeoForge for additional equipment slots.
- **Trinkets** - Required on Fabric for additional equipment slots.
- **Fabric API** - Required on Fabric.
- **Guided API** - Provides the Weaver's Manual in version 1.7.

Dependencies may differ on older versions of the mod. Check the dependencies listed for your specific release.

## Supported Languages

| Language | Translator |
|----------|------------|
| English | Vortianski |
| Russian | Vortianski |
| Ukrainian | Vortianski |

## Features

<details>
<summary><strong>Clothing</strong></summary>

Craft clothing from cotton, silk, wool and denim. Choose from shirts, crop tops, hoodies, sweaters, pants, shorts, skirts, thigh highs, hand warmers, capes, hats and more.

Each garment can be customized with dyes and stencils. Some garments have separately dyeable left and right sides. Clothing quality depends on the materials used to craft it and affects its durability.

Different types of clothing support unique enchantments and abilities. Clothing can also be worn in dedicated accessory slots alongside regular armor.

</details>

<details>
<summary><strong>Spinning Jenny</strong></summary>

Process raw materials into spools of cotton, silk, wool and denim.

</details>

<details>
<summary><strong>Clothcrafting Station</strong></summary>

Turn spools into fabric by playing a small weaving minigame. The higher your score, the better the quality of the cloth.

Version 1.7 introduces clothcrafting modifiers: Combo Thread, Speed Thread and Precision Needle. These can affect your score, the duration of the minigame or how mistakes are handled.

</details>

<details>
<summary><strong>Dyemaking Table</strong></summary>

Create Bottled Dye by combining a water bottle with regular dyes or pigments. Two separate grids with nine slots each let you mix primary and secondary colors independently.

Add a Dye Core to give clothing animated colors, reactive effects, patterns or custom rendering effects. Redstone and Lamp dye cores can be crafted at different power levels from 0 to 15.

### Dye Types

| Dye Type | Description |
|----------|-------------|
| Default | A static color |
| Pride | Applies a pride flag pattern to the clothing texture |
| Tie Dye | Applies a tie-dye pattern using pride flag colors |
| Redstone | Displays a shade of red based on the selected power level |
| Glowstone | Makes the selected color appear bright in the dark |
| Lamp | Controls the brightness of the selected color using a power level |
| Sculk | Reacts to nearby vibrations |
| Colored Sculk | Reacts to nearby vibrations using the selected colors |
| Hunger | Changes color depending on the player's hunger |
| Health | Changes color depending on the entity's health |
| Day Time | Changes color throughout the day |
| Colored Day Time | Blends the selected colors depending on the time of day |
| Rainbow | Cycles through different hues |
| Biome | Uses the foliage color of the current biome |
| Ender | Applies an effect resembling the End Portal |
| Speed | Changes color depending on movement speed |
| Height (Bedrock) | Changes color depending on height relative to bedrock |
| Height (Sea Level) | Changes color depending on height relative to sea level |
| Invisible | Makes the dyed portion invisible |
| Static | Displays animated visual noise |
| Crystal | Applies a Voronoi-based distortion effect |
| Negative | Inverts colors after lighting |
| True Negative | Inverts colors before lighting |
| Nebula | Displays a purple nebula effect |
| Polychromatic | Changes hues depending on the viewing angle |
| Starfall | Applies an animated star-like parallax effect |
| Chromatic Aberration | Separates color channels to create a chromatic distortion effect |
| Boykisser | Displays a repeating Boykisser pattern |
| Forcefield | Displays a forcefield pattern |
| Hypnotic | Applies an animated spiral effect |

Some dye types may not be obtainable in survival.

</details>

<details>
<summary><strong>Dyeing Barrel</strong></summary>

Apply bottled dyes to clothing and use stencils to create different patterns. Compatible stencils allow two parts of the same side of a garment to be dyed independently.

</details>

<details>
<summary><strong>Enchantments</strong></summary>

Clothing supports enchantments that provide advantages such as improved movement, reduced exhaustion, water walking, sound muffling and more.

| Enchantment | Effect |
|-------------|--------|
| Breathing Exercise | Increases oxygen available underwater |
| Graceful | Improves underwater movement or mining efficiency, depending on the garment |
| Soft and Cozy | Improves movement efficiency, reduces burning time or increases safe falling distance, depending on the garment |
| Sound Muffler | Prevents sculk detection of footsteps or block interactions, depending on the garment |
| Tough as Nails | Grants a chance to deflect arrows |
| Vampirism | Restores health when damaging another entity |
| Water Strider | Allows walking on water |
| Trailblazer | Reduces movement penalties from slowing blocks |
| Surefooted | Prevents trampling farmland and crushing turtle eggs |
| Endurance | Reduces hunger exhaustion caused by movement |
| Windbreaker | Reduces damage from flying into walls with Elytra |
| Star-man | Increases mining speed while airborne |
| Wayfarer | Increases walking speed |
| Determination | Increases movement speed at low health |
| Concealment | Makes hostile mobs less likely to detect you from a distance |

The available enchantments depend on the clothing item and its material.

</details>

<details>
<summary><strong>Cosmetic Armor</strong></summary>

Replace the appearance of vanilla or modded armor with cosmetic models without replacing the equipped armor itself. Cosmetic items can be obtained from cosplay boxes found in loot or purchased from wandering traders.

</details>

<details>
<summary><strong>Choker Trinkets</strong></summary>

Customize your choker with different accessories made from iron, gold or copper. Some accessories play or replace player sounds when you walk, take damage or use the trinket sound keybind.

</details>

<details>
<summary><strong>Plushies</strong></summary>

Collect Blåhaj and Player Plushies. Change a Player Plushie's skin by using a Plushie Rename Tag on a placed plushie and entering a Minecraft username.

</details>

<details>
<summary><strong>Weaver's Manual</strong></summary>

An in-game guide that explains clothing, materials, crafting stations, dye types, enchantments and mod compatibilities using Guided API.

</details>

## Mod Compatibility

The following integrations are supported in version 1.7. Availability depends on the Minecraft version and loader.

| Mod | Compatibility |
|-----|---------------|
| Guided API | In-game Weaver's Manual |
| Curios API / Trinkets | Dedicated equipment slots for clothing and accessories |
| JEI / EMI | Crafting station recipes and bottled dye examples |
| 3D Skin Layers | Clothing rendering adjusted to fit 3D skin layers |
| EmoteCraft | Clothing follows animated player models |
| Punchy | First-person rendering of clothing sleeves and cosmetic armor |
| Epic Fight (NeoForge) | Clothing and cosmetic armor follow combat animations |
| Wildfire's Female Gender Mod | Clothing adapts to the modified player model |
| Create (NeoForge) | Plushies can interact with Stock Tickers as stock keepers |
| Cold Sweat | Clothing provides temperature protection based on its material |
| Legendary Survival Overhaul | Clothing provides heat and cold resistance based on its material |

## Configuration

Client and common settings can be accessed through VortyLib's configuration interface. Configure clothing rendering restrictions, special abilities, loot chances and 3D Skin Layers compatibility.

## Q&A

**Q: I want to help translate the mod into another language.**  
**A:** Feel free to contact me through any of my social links.

**Q: Can I port your mod to another loader or Minecraft version?**  
**A:** Yes, as long as you credit me as the original creator. You are also welcome to fork this repository or submit a pull request.

## Links

- [CurseForge](https://www.curseforge.com/minecraft/mc-mods/weavers-paradise)
- [Modrinth](https://modrinth.com/mod/weavers-paradise)
- [GitHub Wiki](https://github.com/Vortianski/Weavers-Paradise/wiki)

## Contact

- Telegram: [@vortianskii](https://t.me/vortianskii)
- Discord: @vortyyy
