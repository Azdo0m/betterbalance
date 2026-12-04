<p align="center"><img src="src/main/resources/assets/betterbalance/icon.png" width="128" alt="BetterBalance icon"></p>

<h1 align="center">BetterBalance</h1>

<p align="center">
A <b>Fabric</b> mod for Minecraft Java Edition that rebalances several vanilla mechanics, makes overlooked things useful,<br>
gives netherite a fire identity and adds a new water material: <b>Oceanite</b>.
</p>

> This branch targets **Minecraft 26.3**. The Minecraft 1.21.11 version lives on the [`mc-1.21.11`](../../tree/mc-1.21.11) branch. Both versions have the same features.

## Contents

- [Requirements](#requirements)
- [Installation](#installation)
- [Features at a glance](#features-at-a-glance)
- [Detailed documentation](#detailed-documentation)
- [Branches](#branches)
- [Building](#building)
- [License](#license)

## Requirements

| | Version |
|---|---|
| Minecraft | 26.3 |
| Fabric Loader | ≥ 0.20.1 |
| [Fabric API](https://modrinth.com/mod/fabric-api) | 0.167.0+26.3 or newer for 26.3 |
| Java | 25 (bundled with the Minecraft launcher) |

The mod is needed on **both the client and the server**.

## Installation

1. Install [Fabric Loader](https://fabricmc.net/use/) for Minecraft 26.3.
2. Download `betterbalance-<version>+26.3.jar` from the [Releases](../../releases) page (pick the **26.3** release).
3. Put the jar and [Fabric API](https://modrinth.com/mod/fabric-api) in your `mods/` folder.

## Features at a glance

### 🌊 Oceanite — a new ocean material → [full details](docs/oceanite.md)

- **Oceanite Ingot**, **Block of Oceanite**, **Oceanite Upgrade Smithing Template**.
- Full Oceanite gear: **armor, sword, spear, pickaxe, axe, shovel, hoe, horse armor and nautilus armor**, made by upgrading **diamond** gear at a smithing table.
- **Same stats as netherite** (armor 3/8/6/3, toughness 3, knockback resistance 10% per piece, tools 2031 durability, horse/nautilus armor 19).
- **Ingots**: Elder Guardian (1–3, +Looting) and ocean ruin archaeology. **Templates**: ocean chests (buried treasure 50%, shipwrecks and ocean ruins up to 35% underwater), duplicated with 7 diamonds + 1 prismarine.
- Beacon: the block works as a beacon base, the ingot as payment.

### 🔥 Netherite & 💧 Oceanite gear effects → [full details](docs/gear-effects.md)

| | Netherite (fire) | Oceanite (water) |
|---|---|---|
| **Weapons** | Built-in Fire Aspect I | Slow and extinguish the target · +20% damage when wet (water or rain) |
| **Tools** | Autosmelt (Fortune works, Silk Touch disables it) | Full mining speed underwater · shovel makes mud and concrete · hoe tills hydrated farmland |
| **Spear** | Built-in Fire Aspect I | Underwater thrust, longer and easier charge |
| **Armor pieces** | Built-in Fire Protection I | Helmet: Respiration I · Boots: Depth Strider I |
| **Full set** | Flame immunity · lava damage −75% · swim in lava · clear lava view | Conduit Power in water |
| **Horse armor** | Soul Speed I · +20% speed in deserts and badlands · flame immunity · lava −75% · walks through lava | Depth Strider I · +20% speed in rain and swamps |
| **Nautilus armor** | Flame immunity · lava −75% · swims and breathes in lava · **Boiling Dash** (dash hits deal 4 damage) | **Empowered Dash** (+30% power, −40% cooldown) · Regeneration and +20% swim speed in water |

Built-in bonuses work like enchantments but **never stack** with real ones: the highest level wins.

### 🐴 Enchantable mount armor → [full details](docs/gear-effects.md#enchanting-mount-armor)

- **Every** horse and nautilus armor can be enchanted (table and books): Protection (all types) and Thorns; horse armor also takes Feather Falling, Depth Strider, Soul Speed and Frost Walker.

### ⚖️ Vanilla rebalancing → [full details](docs/vanilla-changes.md)

- **Mending** can no longer be found or bought (enchanting table, loot, trial chambers; librarians sell **Unbreaking III** instead). Get it by combining an item with a **Nether Star** in an anvil (40 levels).
- **Anvil**: no more "Too Expensive!" for plain repairs and renaming.
- **Tools**: durability iron **1000** (was 250), gold **500** (was 32), copper **250** (was 190); **gold tools harvest like iron**.
- **Elytra**: can't glide while wet (water or rain), 30 s cooldown.
- **Nether**: Overworld wood placed in the Nether catches fire (`/gamerule betterbalance:nether_wood_burning false` to disable).
- **Mobs**: zombies and zoglins poison, spiders cause nausea (40% leave cobwebs when they die), magma cubes set you on fire, the Zombie Nautilus poisons.

## Detailed documentation

| Page | Content |
|---|---|
| [docs/oceanite.md](docs/oceanite.md) | Items, IDs, how to get Oceanite, recipes, every stat |
| [docs/gear-effects.md](docs/gear-effects.md) | Every netherite and Oceanite effect, mount armor, enchanting mount armor, tooltips |
| [docs/vanilla-changes.md](docs/vanilla-changes.md) | Mending, anvil, tools, elytra, Nether, mobs, game rules, overridden vanilla data |
| [docs/effets-equipement.md](docs/effets-equipement.md) | Gear effects in French, with where each value is set in the code |

## Branches

| Branch | Minecraft |
|---|---|
| [`mc-26.3`](../../tree/mc-26.3) | 26.3 (main version) |
| [`mc-1.21.11`](../../tree/mc-1.21.11) | 1.21.11 |

## Building

```
./gradlew build
```

A **JDK 25** must be installed: Gradle picks it up automatically thanks to `gradle/gradle-daemon-jvm.properties`.

The mod jar is `build/libs/betterbalance-<version>+26.3.jar` (ignore the `-sources` jar).

`./gradlew runClient` / `./gradlew runServer` start the game with the mod (in `run/`).

## License

[GPL-3.0](LICENSE)
