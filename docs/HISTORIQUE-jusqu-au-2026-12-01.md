# Historique de BetterBalance — état au 2026-12-01

> **Document figé. Ne jamais le modifier.**
> Il décrit le travail réalisé avant le 2 décembre 2026 (dernier commit : `5df59ab`, 2026-06-29).
> Toute évolution ultérieure doit être documentée dans un autre fichier.

## Contexte

Mod **Fabric** pour **Minecraft 1.21.11** (Fabric Loader 0.18.4, Fabric API 0.141.3+1.21.11, Loom 1.15-SNAPSHOT, Java 21, mappings officiels Mojang).
Objectif annoncé dans `fabric.mod.json` : « Overall rebalance of several Minecraft features and making some useless stuff useful ». Auteur : Azdo0m. Licence GPL-3.0.

## Chronologie des commits

| Date | Commit(s) | Contenu |
|---|---|---|
| 2026-06-27 | `512491f` initial | Squelette Fabric + tous les mixins de rééquilibrage vanilla, premiers items Océanite |
| 2026-06-27 | `382b628`, `289463a`, `5ce8141` initial | Bloc d'Océanite (blockstate, modèles, texture), recettes bloc ↔ lingot, tags de minage, traductions |
| 2026-06-27 | `7ad99c6`, `64ea756` initial | Licence remplacée par la GPL-3.0 complète, `fabric.mod.json` ajusté |
| 2026-06-28 | `1185596` craft-ingot | Correction de la recette lingot depuis bloc |
| 2026-06-28 | `ff37dad`, `ad2adb0` items (+ merge `b92b92b`) | `ModItems`, `ModArmor`, `ModArmorMaterial`, `ModTag`, `ModTools`, déplacement de `ModItemsGroups` dans `itemgroup/`, loot table du bloc |
| 2026-06-28 | `08969f1` Armor & Block | Nouveau `ModBlock` (remplace `ModBlocks`), suppression de `ModTag`, asset d'équipement `oceanite.json`, textures d'armure portée, tag de réparation |
| 2026-06-29 | `d1f3263`, `75912ab` Block mining & loot | Renommage loot table / tag `needs_diamond_tool`, tags de balise (base + paiement), `arborescence.txt` |
| 2026-06-29 | `5df59ab` beacon & loot tables | Écran de balise personnalisé, loot tables du Gardien ancien et de l'archéologie des ruines océaniques |

## Fonctionnalités en place

### Rééquilibrages vanilla (mixins, `net.azdo0m.betterbalance.mixin`)

**Enclume (`anvil/`)**
- `AnvilLimitMixin` : les réparations pures (second objet ni livre enchanté ni objet enchanté) ne sont plus plafonnées « Trop cher ». Les enchantements à ≥ 40 niveaux restent bloqués hors créatif.
- `AnvilScreenMixin` (client) : affiche le vrai coût au-delà de 40 pour les réparations.
- `AnvilWitherMixin` : Étoile du Nether + objet compatible → objet avec **Raccommodage (Mending)**, coût 40 niveaux.

**Mending ailleurs (`logic/`)**
- `EnchantmentHelperMixin` : Mending retiré des résultats de la table d'enchantement.
- `LibrarianTradeMixin` : les offres de livre Mending des bibliothécaires deviennent un livre **Solidité II**, même prix.

**Mobs (`entities/`)**
- `ZombieMixin`, `ZoglinMixin` : coup réussi → Poison I pendant 10 s (sauf golems de fer).
- `SpiderMixin` (cible `Mob`) : 40 % des araignées naissent avec Tissage (Weaving) permanent ; leurs coups donnent Nausée 8 s.
- `MagmaCubeMixin` (cible `Slime`) : contact avec un joueur → 5 s de feu.
- `ZombieNautilusMixin` (cible `LivingEntity`) : dégâts d'un Zombie Nautilus → Poison 10 s (probabilité codée à 100 %).

**Objets (`items/`)**
- `ToolDurabilityMixin` : durabilité max fer 1000, or 500, cuivre 250 ; les outils en or récoltent les blocs `needs_iron_tool` / `needs_stone_tool`.
- `ElytraWaterMixin` : dans l'eau ou sous la pluie, élytres en cooldown 30 s et vol interrompu.

**Monde (`logic/`)**
- `NetherWoodBurnMixin` : dans le Nether, tout bloc combustible non-Nether posé (bûches, planches, feuilles…) enflamme ses voisins et finit par se transformer en feu (10 % par tick programmé toutes les 5 ticks).
- `BeaconScreenMixin` (client) : fond de l'écran de balise redessiné pour afficher lingot d'Océanite et netherite parmi les paiements.

`ExampleMixin` est le mixin vide du template.

### Matériau Océanite

- **Lingot** `betterbalance:oceanite_ingot` (`ModItems`).
- **Bloc** `betterbalance:oceanite_block` (`ModBlock`) : copie des propriétés du bloc de netherite, couleur cyan, nécessite une pioche diamant ; recettes bloc ↔ 9 lingots ; loot table qui se drop lui-même.
- **Armure** (`ModArmor` + `ModArmorMaterial`) : protection 3/8/6/3, enchantabilité 15, solidité 3, résistance au recul 0,1, durabilité de base 37, son netherite, asset d'équipement `equipment/oceanite.json`.
- **Armes/outils** (`ModOceanite`) : épée, lance, pioche, hache, pelle, houe — enregistrés comme `Item` simples (sans composants d'outil/arme), avec modèles.
- **Onglets créatifs** (`ModItemsGroups`) : placés après leurs équivalents en netherite.
- **Obtention** : Gardien ancien (1–3 lingots, +Looting), archéologie des ruines océaniques froides et chaudes.
- **Balise** : bloc d'Océanite accepté en base, lingot accepté en paiement (tags `minecraft:beacon_base_blocks`, `minecraft:beacon_payment_items`).
- **Traductions** : `en_us`, `en_uk`, `fr_fr`.

## Problèmes connus à cette date

1. Réparation de l'armure cassée : `data/betterbalance/tags/items/repairs_oceanite_armor.json` est dans `tags/items` (au lieu de `tags/item`), son nom diffère du tag Java `repair_oceanite_armor`, utilise la clé `"value"` au lieu de `"values"`, et l'identifiant `betterbalance.oceanite_ingot` au lieu de `betterbalance:oceanite_ingot`.
2. Les armes/outils Océanite n'ont aucune propriété d'outil ou d'arme ; `ModTools.java` est vide.
3. `ZombieNautilusMixin` : probabilité `< 1.0f` (100 %), vraisemblablement une valeur de test.
4. Fichiers résiduels versionnés : `ExampleMixin`, `BetterBalanceDataGenerator` vide, `Copie d'écran_20260228_183729.png`, `arborescence.txt`.
5. Aucun test automatisé ; la CI GitHub (`.github/workflows/build.yml`) ne fait que `./gradlew build`.
