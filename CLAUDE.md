# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Projet

BetterBalance : mod **Fabric** pour **Minecraft 26.4** (copie de la branche `mc-26.3`, portée en 26.4 ; la version 1.21.11 vit sur la branche `mc-1.21.11`). Java **25** obligatoire, Gradle compris : `gradle/gradle-daemon-jvm.properties` (`toolchainVersion=25`) fait démarrer Gradle sous le JDK 25 installé même si Java 21 est le défaut système, donc `./gradlew` suffit. Minecraft n'est plus obfusqué depuis 26.1 : plugin `net.fabricmc.fabric-loom`, pas de mappings, `implementation` (pas `modImplementation`), noms Mojang. Versions dans `gradle.properties`. L'utilisateur parle français.

## Règle absolue

`docs/HISTORIQUE-jusqu-au-2026-12-01.md` est un document **figé** : ne jamais le modifier, le renommer ni le supprimer. Il décrit tout le travail antérieur au 2026-12-02 (features en place + problèmes connus) — le lire pour le contexte. Documenter les évolutions ultérieures ailleurs.

## Documentation

Le `README.md` (anglais, pour GitHub) résume tout et renvoie vers des pages détaillées en anglais : `docs/oceanite.md` (objets, obtention, recettes, statistiques), `docs/gear-effects.md` (effets netherite / Océanite, armures de monture, infobulles) et `docs/vanilla-changes.md` (rééquilibrages vanilla, gamerules, données vanilla remplacées). `docs/effets-equipement.md` est la version française des effets, avec l'emplacement des valeurs dans le code. Toute nouvelle fonctionnalité ou valeur modifiée doit être reportée dans ces fichiers, sur les deux branches.

## Commandes

- `./gradlew build` — compile et produit le jar dans `build/libs/` (seule étape de la CI GitHub).
- `./gradlew runClient` / `./gradlew runServer` — lance le jeu avec le mod (dossier `run/`).
- `./gradlew runDatagen` — entrypoint présent mais `BetterBalanceDataGenerator` est vide : tous les JSON sont écrits à la main.
- Aucun test automatisé ; la vérification se fait en jeu.

## Architecture

**Client et serveur séparés** (`splitEnvironmentSourceSets()` dans `build.gradle`) : tout ce qui touche à `net.minecraft.client` (écrans, rendu, infobulles, mixins client) va dans `src/client/java/net/azdo0m/betterbalance/client/` — `BetterBalanceClient` (entrypoint client), `EquipmentTooltips`, et les mixins dans `client/mixin/` déclarés dans `src/client/resources/betterbalance.client.mixins.json` (chargé uniquement côté client via `fabric.mod.json`). Le code de `src/main` ne peut pas utiliser le code client : la compilation échoue au lieu de faire planter le serveur dédié. Le client, lui, peut utiliser `src/main`. Pour vérifier le serveur : `./gradlew runServer` (s'arrête sur l'EULA après le chargement des mixins ; supprimer ensuite `run/eula.txt` et `run/server.properties`).

Deux moitiés indépendantes :

1. **Rééquilibrages vanilla** = mixins dans `net.azdo0m.betterbalance.mixin.{anvil,entities,items,logic,blocks,effects}`. Chaque nouveau mixin doit être ajouté à `src/main/resources/betterbalance.mixins.json` (liste `mixins`). `defaultRequire: 1` : une injection qui ne trouve pas sa cible fait planter le lancement, et la compilation ne le détecte pas (pas de validation des cibles avec les mappings Mojang) — vérifier les signatures avec le `javap` de Java 25 sur `.gradle/loom-cache/minecraftMaven/net/minecraft/minecraft-{common,clientOnly}-*/26.4/*.jar`. MixinExtras est disponible (`@ModifyReturnValue`, `@WrapOperation`, `@ModifyExpressionValue`, `@Local`). Convention : méthodes injectées préfixées `betterbalance$`, champs/méthodes ajoutés annotés `@Unique`.
   - **Effets d'équipement Netherite/Océanite** (`effects/` + `mixin/effects/`) : `ModEquipment` liste les objets concernés et teste l'armure complète. Les bonus « intégrés » passent par `VirtualEnchantments` : l'objet se comporte comme s'il avait l'enchantement, au niveau **max(virtuel, réel), jamais additionné** (règle voulue par l'utilisateur). Ils ne sont pas stockés sur l'objet (pas de brillance, l'enclume ne les voit pas). Infobulles dans `client/EquipmentTooltips` (source set client) : **vanilla-like, concises et générales** (souhait de l'utilisateur, une version descriptive a été refusée) — lignes grises façon enchantement sous le nom, bonus d'armure complète façon section d'attributs. Le détail des effets est dans `docs/effets-equipement.md`, à tenir à jour quand un effet change.
2. **Contenu Océanite** = registres statiques. Les objets sont créés dans des initialiseurs `static final` ; les méthodes `registerXxx()` appelées depuis `BetterBalance.onInitialize()` ne servent qu'à forcer le chargement des classes — toute nouvelle classe de registre doit y être appelée. Les blocs (`block/ModBlock`) enregistrent aussi leur `BlockItem`. `itemgroup/ModItemsGroups` place les objets dans les onglets créatifs vanilla.

Ressources :
- `assets/betterbalance/` : `items/` (définitions d'objets 1.21.4+) + `models/` + `textures/`, `equipment/` pour l'armure portée, `lang/` (`en_us`, `en_uk`, `fr_fr` — tenir les trois à jour).
- `data/betterbalance/` : recettes, loot table du bloc, tags du mod.
- `data/minecraft/` : surcharges de vanilla (loot tables entières remplacées : `entities/elder_guardian`, `archaeology/ocean_ruin_*`) et ajouts aux tags vanilla avec `"replace": false`. Les items Océanite doivent être dans les tags vanilla (`swords`, `pickaxes`, `head_armor`…) sinon ils ne sont pas enchantables.
- Textures d'items à la résolution vanilla (16×16, 32×32 pour la lance en main), pas agrandies. Modèles d'outils/armes : parent `minecraft:item/handheld` ; la lance suit le schéma vanilla (icône + modèle `spear_in_hand` choisi par `display_context`).
- Ajouts de butin aux coffres vanilla (sans remplacer la table) : `loot/ModLootTableModifiers` via `LootTableEvents.MODIFY` de Fabric.
- Les chemins de tags en 1.21 sont au **singulier** (`tags/item`, `tags/block`) ; les identifiants d'objets d'armure et d'outils incluent un sous-dossier (`armor/oceanite_inventory_helmet`, `weapons-tools/oceanite_sword`), que les JSON doivent reproduire.

## Spécificités 26.x (portage depuis 1.21.11)

- Beaucoup de comportements vanilla sont devenus **data-driven** : préférer les données aux mixins.
  - Échanges des villageois : `data/minecraft/villager_trade/` (Mending → Solidité III via un `minecraft:filtered` dans les échanges du bibliothécaire).
  - Écorçage / chemins / labour : registre `block_transformer` (houe en Océanite → `data/betterbalance/block_transformer/oceanite_hoe.json`, branché par `DataComponents.BLOCK_TRANSFORMER`). Plus de `AxeItem` / `ShovelItem` / `HoeItem` : `Item.Properties.axe/shovel/hoe`.
- Format des loot tables : `modifier` (et non `functions`), `type` (et non `function`), `condition: {type}` (et non `conditions: [{condition}]`). Critère `recipe_unlocked` : `recipes`.
- Les loot tables vanilla surchargées doivent être **recopiées depuis le jar 26.4** puis modifiées, jamais converties à la main depuis une ancienne version.
- Rendu GUI : `GuiGraphics` → `GuiGraphicsExtractor`, `renderBg`/`renderLabels` → `extractBackground`/`extractLabels`.
- Fabric API : `ItemGroupEvents` → `CreativeModeTabEvents` (`modifyOutputEvent`, `insertAfter`).
- Portage 26.3 → 26.4 : seule casse de code, `ParticleTypes.BUBBLE_COLUMN_UP` est devenue une particule paramétrée (`BubbleColumnUpParticleOptions.HALF_POP`). Toutes les cibles des mixins existent toujours en 26.4 (vérifié avec javap) ; les données vanilla surchargées sont identiques entre les deux jars.
