# Vanilla changes

[← Back to README](../README.md)

- [Mending](#mending)
- [Anvil](#anvil)
- [Tools](#tools)
- [Elytra](#elytra)
- [Nether](#nether)
- [Mobs](#mobs)
- [Game rules](#game-rules)
- [Data overrides (compatibility)](#data-overrides-compatibility)

## Mending

Mending is no longer something you can find or buy:

| Source | Change |
|---|---|
| Enchanting table | Never offers Mending |
| Randomly enchanted loot (enchanted books and items in structure chests, fishing treasure) | Mending removed from the random loot pool |
| Trial chambers (ominous vault, rare rewards) | Mending removed from the possible books |
| Librarian villagers | Mending book offers become **Unbreaking III** books, same price |

**How to get it:** put an item and a **Nether Star** in an anvil. The item gets **Mending**, for **40 levels**; only one Nether Star is used. It works on any item that accepts Mending.

## Anvil

- **Plain repairs are never "Too Expensive!"**: repairing with materials or with a non-enchanted item of the same type, and renaming, have no level cap. The anvil shows the real cost even above 40 levels.
- Combining enchantments (enchanted book or enchanted item as the second input) still follows the vanilla limit: 40 levels or more is too expensive (except in creative mode).

## Tools

Reworked durability:

| Material | Vanilla | BetterBalance |
|---|---|---|
| Iron (sword, pickaxe, axe, shovel, hoe) | 250 | **1000** |
| Gold | 32 | **500** |
| Copper | 190 | **250** |

**Gold tools harvest like iron**: golden pickaxes, axes, shovels and hoes can harvest blocks that require a stone or iron tool (iron ore, diamond ore, gold ore, redstone…). They keep their vanilla speed.

## Elytra

**Wet elytra can't glide.** While you are in water or under rain, elytra are put on a **30-second cooldown** (renewed as long as you stay wet): gliding stops immediately and can't start again until 30 s after you are dry.

## Nether

**Overworld wood burns in the Nether.** Any flammable Overworld block placed in the Nether catches fire: logs, planks, leaves, crafting tables, fences, fence gates, wooden doors, stairs and trapdoors, bookshelves, shelves, moss blocks and moss carpets.

- The block sets fire to the empty spaces around it, and keeps doing so every 5 ticks.
- Each time, it has a 10% chance to turn into fire itself.
- Nether wood (crimson, warped), nether wart blocks and nether brick fences are safe.
- Can be disabled with a game rule (see below).

## Mobs

| Mob | Change |
|---|---|
| Zombies (all variants) | Hits inflict **Poison I** for 10 s (iron golems are immune) |
| Zoglins | Hits inflict **Poison I** for 10 s (iron golems are immune) |
| Spiders and cave spiders | Hits inflict **Nausea** for 8 s · **40%** spawn with a permanent **Weaving** effect (they leave cobwebs when they die) |
| Magma cubes | Touching a player sets them **on fire for 5 s** |
| Zombie Nautilus | Its attacks inflict **Poison I** for 10 s |

## Game rules

| Game rule | Default | Effect |
|---|---|---|
| `betterbalance:nether_wood_burning` | `true` | Overworld wood placed in the Nether catches fire |

Example: `/gamerule betterbalance:nether_wood_burning false`

## Data overrides (compatibility)

Some vanilla data files are **fully replaced** by the mod. Datapacks or mods that also replace them will conflict:

| File | Change |
|---|---|
| `loot_table/entities/elder_guardian` | Adds Oceanite Ingots |
| `loot_table/archaeology/ocean_ruin_cold` and `ocean_ruin_warm` | Adds the Oceanite Ingot |
| `loot_table/chests/trial_chambers/reward_rare` | Removes Mending |
| `tags/enchantment/on_random_loot` | Removes Mending |

Oceanite template chances in ocean chests are **added** to the vanilla tables (Fabric loot events) without replacing them, and are skipped if a datapack replaces those tables.
