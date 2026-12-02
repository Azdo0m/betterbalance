# BetterBalance

Mod **Fabric** pour Minecraft Java qui rééquilibre plusieurs mécaniques vanilla et rend utiles des choses qui ne l'étaient pas, avec un nouveau matériau marin : l'**Océanite**.

> Cette branche cible **Minecraft 26.3**. La version pour Minecraft 1.21.11 est sur la branche [`mc-1.21.11`](../../tree/mc-1.21.11).

## Prérequis

| | Version |
|---|---|
| Minecraft | 26.3 |
| Fabric Loader | ≥ 0.20.1 |
| [Fabric API](https://modrinth.com/mod/fabric-api) | 0.167.0+26.3 ou plus récent pour 26.3 |
| Java | 25 (fourni par le launcher Minecraft) |

## Installation

1. Installer [Fabric Loader](https://fabricmc.net/use/) pour Minecraft 26.3.
2. Télécharger `betterbalance-<version>+26.3.jar` depuis les [Releases](../../releases) (prendre la release **26.3**).
3. Placer le jar et Fabric API dans le dossier `mods/`.

## Contenu

### Océanite
- **Lingot** et **bloc** d'Océanite (le bloc sert de base de balise, le lingot de paiement).
- **Armure, épée, lance et outils** en Océanite, obtenus en améliorant l'équipement en diamant à la table de forgeron avec un **modèle d'amélioration en Océanite**.
- Lingots : **Gardien ancien** et **archéologie** des ruines océaniques. Modèle : coffres sous-marins (trésors enfouis, épaves, ruines), duplicable avec 7 diamants et un bloc de prismarine.

### Équipement Netherite (feu) et Océanite (eau)
- **Netherite** : Aura de feu intégrée sur les armes, **fusion automatique** des blocs minés, Protection contre le feu intégrée ; armure complète : immunité aux flammes, lave fortement réduite, nage dans la lave.
- **Océanite** : armes qui ralentissent et éteignent la cible (+20 % de dégâts quand on est mouillé), minage à pleine vitesse sous l'eau, pelle qui transforme la terre en boue et la poudre de béton en béton, houe qui laboure une terre hydratée, Apnée et Agilité aquatique intégrées ; armure complète : Puissance de conduit dans l'eau.
- Les bonus intégrés ne s'additionnent pas aux enchantements : le plus haut niveau l'emporte.

Détail complet : [docs/effets-equipement.md](docs/effets-equipement.md).

### Rééquilibrages vanilla
- **Raccommodage (Mending)** : n'existe plus en livre (table d'enchantement, butin, bibliothécaires qui vendent Solidité III à la place). On l'obtient en combinant un objet avec une **étoile du Nether** à l'enclume.
- **Enclume** : plus de « Trop cher ! » pour les simples réparations.
- **Outils** : durabilité revue (fer 1000, or 500, cuivre 250) ; les outils en or récoltent comme le fer.
- **Élytres** : inutilisables 30 s quand elles sont mouillées (eau ou pluie).
- **Nether** : le bois de l'Overworld posé dans le Nether prend feu.
- **Monstres** : zombies et zoglins empoisonnent, araignées donnent la nausée (et certaines tissent des toiles), cubes de magma enflamment, Zombie Nautilus empoisonne.

## Branches

| Branche | Minecraft |
|---|---|
| [`mc-26.3`](../../tree/mc-26.3) | 26.3 (version principale) |
| [`mc-1.21.11`](../../tree/mc-1.21.11) | 1.21.11 |

## Compiler

```
./gradlew build
```

Un JDK **25** doit être installé : Gradle le trouve tout seul grâce à `gradle/gradle-daemon-jvm.properties`.

Le jar est dans `build/libs/betterbalance-<version>+26.3.jar` (ignorer le jar `-sources`).

## Licence

[GPL-3.0](LICENSE)
