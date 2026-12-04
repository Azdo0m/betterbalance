# Netherite and Oceanite gear effects

[← Back to README](../README.md)

Theme: **fire** for netherite, **water** for Oceanite. In game, tooltips stay short and vanilla-like (see [Tooltips](#tooltips)); this page has the full details.

- [Built-in bonuses](#built-in-bonuses)
- [Netherite (fire)](#netherite-fire)
- [Oceanite (water)](#oceanite-water)
- [Mount armor](#mount-armor)
- [Tooltips](#tooltips)

## Built-in bonuses

Some items behave as if they had an enchantment (a "virtual enchantment").

- **The highest level wins, levels never add up.**
  Example: netherite sword (built-in Fire Aspect I) + Fire Aspect I book → nothing changes; + Fire Aspect II book → Fire Aspect II.
- The bonus is not stored on the item: no glint, and the anvil and grindstone ignore it.
- Since it is not a real enchantment, it does not block incompatible enchantments (e.g. Oceanite boots + Frost Walker is allowed).

## Netherite (fire)

| Item | Effect |
|---|---|
| Sword, axe, spear | Built-in **Fire Aspect I** |
| Pickaxe, shovel, axe, hoe | **Autosmelt** (see below) |
| Each armor piece | Built-in **Fire Protection I** |
| **Full set** | Immune to flames (fire, burning, campfires, magma blocks) · **lava damage −75%** · move in lava with **water physics** (swim) · reduced lava fog, like Fire Resistance |

Fireballs (ghasts, blazes) are **not** covered by the flame immunity.

### Autosmelt

- Only for blocks the tool can harvest (+ crops for the hoe).
- Each drop is smelted once, as in a furnace: ores → ingots, sand → glass, logs → charcoal, cobblestone → stone, sandstone → smooth sandstone, netherrack → nether brick, potato → baked potato…
- If smelting the drop just gives back the mined block, **the block itself** is smelted instead: **stone → smooth stone**.
- **Fortune applies** (Fortune III on iron ore = up to 4 ingots).
- **No smelting XP**.
- **Silk Touch disables** autosmelt.

## Oceanite (water)

| Item | Effect |
|---|---|
| Sword, axe | The target is **slowed** (Slowness I, 2 s) and **extinguished** · **+20% damage** while the attacker is wet (in water **or rain**) |
| Pickaxe, shovel, axe, hoe | Full mining speed with your head underwater (like Aqua Affinity, never stacking with it) |
| Shovel | Concrete powder → concrete · any block that drops dirt (dirt, grass, path, farmland, podzol, mycelium, coarse dirt, rooted dirt) drops **mud** instead. Disabled by Silk Touch |
| Hoe | Tilled farmland is **already hydrated** (it then dries normally) |
| Spear | Underwater: forward **thrust** while charging; the charge lasts **2× longer** and needs **half the speed** |
| Helmet | Built-in **Respiration I** |
| Boots | Built-in **Depth Strider I** |
| **Full set** | **Conduit Power** while in water |

## Mount armor

Effects only apply to **the animal**, never to its rider. Built-in bonuses follow the same rule as above (highest level wins).

| Armor | Effects |
|---|---|
| Netherite horse armor | Built-in **Soul Speed I** (soul sand and soul soil) · **+20% speed** in deserts and badlands · immune to flames · **lava damage −75%** · moves in lava with water physics |
| Oceanite horse armor | Built-in **Depth Strider I** (a ridden horse never dives, so it works at the surface) · **+20% speed** in the rain and in swamps / mangrove swamps |
| Netherite nautilus armor | Immune to flames · **lava damage −75%** · swims **and breathes** in lava as in water (speed and dash included) · **Boiling Dash**: every creature hit during a dash takes **4 damage** and is knocked away (once per dash; the rider and their tamed animals are spared) |
| Oceanite nautilus armor | **Empowered Dash**: dash **30% stronger**, cooldown **−40%** (2 s → 1.2 s) · in water: **Regeneration** (1 HP every 2.5 s) and **+20% ridden swim speed** |

Even with −75%, lava still hurts: an animal loses about 2 HP per second in lava.

### Enchanting mount armor

All horse and nautilus armors (leather, copper, iron, gold, diamond, netherite, Oceanite) can be enchanted at the **enchanting table** and with **books** on an anvil, with the enchantability of their material (gold is the best). They still have **no durability**, so Unbreaking and Mending are not available (the Nether Star does not work on them either).

| Armor | Possible enchantments |
|---|---|
| Horse and nautilus | Protection, Fire Protection, Blast Protection, Projectile Protection, Thorns |
| Horse only | Feather Falling, Depth Strider, Soul Speed, Frost Walker (the last two from books only, as in vanilla) |

Boot-only enchantments (Soul Speed, Depth Strider, Frost Walker) normally do nothing outside the feet slot: on horse armor, the mod applies them as if the armor were worn on the feet.

## Tooltips

Grey lines under the name, like enchantments; set bonuses at the bottom, like the attribute section:

| Item | Tooltip |
|---|---|
| Netherite sword, axe, spear | Fire Aspect I |
| Netherite tools | Autosmelt |
| Netherite armor | Fire Protection I · *With full set:* Fire Resistance, Lava Swimming |
| Oceanite sword | Drenching · *When wet:* +20% Attack Damage |
| Oceanite spear | Drenching |
| Oceanite axe | Aqua Affinity · Drenching · *When wet:* +20% Attack Damage |
| Oceanite shovel, hoe | Aqua Affinity · Drenching |
| Oceanite pickaxe | Aqua Affinity |
| Oceanite helmet / boots | Respiration I / Depth Strider I |
| Oceanite armor | *With full set:* Conduit Power |
| Netherite horse armor | Soul Speed I · Fire Resistance · Lava Swimming · *In deserts or badlands:* +20% Speed |
| Netherite nautilus armor | Fire Resistance · Lava Swimming · Boiling Dash |
| Oceanite horse armor | Depth Strider I · *In rain or swamps:* +20% Speed |
| Oceanite nautilus armor | Empowered Dash · *In water:* Regeneration, +20% Speed |

A built-in bonus is hidden when the item already has the real enchantment at the same level or higher.
"Drenching" groups each item's water effects (slow and extinguish, mud and concrete, hydrated farmland, underwater charge).
