# BetterBalance

A **Fabric** mod for Minecraft Java Edition that rebalances several vanilla mechanics, makes some overlooked things useful, and adds a new ocean material: **Oceanite**.

> This branch targets **Minecraft 1.21.11**. The Minecraft 26.3 version lives on the [`mc-26.3`](../../tree/mc-26.3) branch.

## Requirements

| | Version |
|---|---|
| Minecraft | 1.21.11 |
| Fabric Loader | ≥ 0.18.4 |
| [Fabric API](https://modrinth.com/mod/fabric-api) | 0.141.3+1.21.11 or newer for 1.21.11 |
| Java | 21 (bundled with the Minecraft launcher) |

## Installation

1. Install [Fabric Loader](https://fabricmc.net/use/) for Minecraft 1.21.11.
2. Download `betterbalance-<version>+1.21.11.jar` from the [Releases](../../releases) page (pick the **1.21.11** release).
3. Put the jar and Fabric API in your `mods/` folder.

## Features

### Oceanite
- Oceanite **ingot** and **block** (the block works as a beacon base, the ingot as beacon payment).
- Oceanite **armor, sword, spear and tools**, made by upgrading diamond gear at a smithing table with an **Oceanite Upgrade Smithing Template**.
- Ingots drop from the **Elder Guardian** and from ocean ruin **archaeology**. Templates are found in underwater chests (buried treasure, shipwrecks, ocean ruins) and can be duplicated with 7 diamonds and a prismarine block.

### Netherite (fire) and Oceanite (water) gear
- **Netherite**: built-in Fire Aspect on weapons, **autosmelt** on tools, built-in Fire Protection on armor. Full set: immune to flames, greatly reduced lava damage, swim in lava.
- **Oceanite**: weapons slow and extinguish the target (+20% damage while wet), full mining speed underwater, the shovel turns dirt into mud and concrete powder into concrete, the hoe tills already-hydrated farmland, built-in Respiration and Depth Strider. Full set: Conduit Power in water.
- Built-in bonuses never stack with enchantments: the highest level wins.

Full details (in French): [docs/effets-equipement.md](docs/effets-equipement.md).

### Vanilla rebalancing
- **Mending** no longer exists as a book (enchanting table, loot, librarians sell Unbreaking III instead). Get it by combining an item with a **Nether Star** in an anvil.
- **Anvil**: no more "Too Expensive!" for plain repairs.
- **Tools**: reworked durability (iron 1000, gold 500, copper 250); gold tools harvest like iron.
- **Elytra**: unusable for 30 s when wet (water or rain).
- **Nether**: Overworld wood placed in the Nether catches fire (disable with `/gamerule betterbalance:nether_wood_burning false`).
- **Mobs**: zombies and zoglins poison, spiders cause nausea (and some spin cobwebs), magma cubes set you on fire, Zombie Nautilus poisons.

## Branches

| Branch | Minecraft |
|---|---|
| [`mc-26.3`](../../tree/mc-26.3) | 26.3 (main version) |
| [`mc-1.21.11`](../../tree/mc-1.21.11) | 1.21.11 |

## Building

```
./gradlew build
```

The mod jar is `build/libs/betterbalance-<version>+1.21.11.jar` (ignore the `-sources` jar).

## License

[GPL-3.0](LICENSE)
