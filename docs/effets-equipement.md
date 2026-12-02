# Effets de l'équipement Netherite et Océanite

Thème : **feu** pour la netherite, **eau** pour l'Océanite. En jeu, les infobulles restent courtes et vanilla-like (voir en bas) : ce document fait référence pour le détail.

## Règle des bonus intégrés

Certains objets se comportent comme s'ils avaient un enchantement (« enchantement virtuel »).

- On garde **le niveau le plus haut** entre le bonus intégré et le vrai enchantement, **sans additionner**.
  Exemple : épée en netherite (Aura de feu I intégrée) + livre Aura de feu I → rien ne change ; + livre Aura de feu II → Aura de feu II.
- Le bonus n'est pas stocké sur l'objet : pas de brillance, l'enclume et la meule l'ignorent.
- Comme ce n'est pas un vrai enchantement, il ne bloque aucun enchantement incompatible (ex. bottes en Océanite + Semelles givrantes).

## Netherite (feu)

| Objet | Effet |
|---|---|
| Épée, hache, lance | Aura de feu I intégrée |
| Pioche, pelle, hache, houe | **Fusion automatique** des drops (voir ci-dessous) |
| Chaque pièce d'armure | Protection contre le feu I intégrée |
| **Armure complète** | Immunité aux flammes (feu, en feu, feu de camp, bloc de magma) · dégâts de lave −75 % · déplacement dans la lave avec la physique de l'eau · brouillard de lave réduit |

Les boules de feu (ghast, blaze) ne sont **pas** couvertes par l'immunité.

### Fusion automatique
- S'applique uniquement aux blocs que l'outil sait récolter (+ les cultures pour la houe).
- Une cuisson de four sur chaque drop : minerais → lingots, sable → verre, bûches → charbon de bois, pierre taillée → pierre, grès → grès lisse, netherrack → brique du Nether, patate → patate cuite…
- Si cuire le drop redonne simplement le bloc miné, c'est **le bloc** qui est cuit : **pierre → pierre lisse**.
- **Fortune s'applique** (Fortune III sur du fer = jusqu'à 4 lingots).
- **Pas d'expérience** de cuisson.
- **Toucher de soie désactive** la fusion.

## Océanite (eau)

| Objet | Effet |
|---|---|
| Épée, hache | La cible est **ralentie** (Lenteur I, 2 s) et **éteinte** · **+20 % de dégâts** si l'attaquant est mouillé (eau **ou pluie**) |
| Pioche, pelle, hache, houe | Minage à pleine vitesse la tête sous l'eau (comme Affinité aquatique, sans cumul) |
| Pelle | Poudre de béton → béton · tout bloc qui lâche de la terre (terre, herbe, chemin, terre labourée, podzol, mycélium, terre stérile, terre racinée) → **boue**. Désactivé par Toucher de soie |
| Houe | La terre labourée est directement hydratée (elle s'assèche ensuite normalement) |
| Lance | Sous l'eau : poussée vers l'avant pendant la charge, charge 2× plus longue et 2× moins exigeante en vitesse |
| Casque | Apnée (Respiration) I intégrée |
| Bottes | Agilité aquatique I intégrée |
| **Armure complète** | Puissance de conduit dans l'eau |

## Obtention de l'Océanite

- **Lingots** : Gardien ancien (1–3, +Butin) et archéologie des ruines océaniques.
- **Modèle d'amélioration en Océanite** : diamant + modèle + lingot à la table de forgeron (armure, épée, lance, outils). Duplication : modèle + 7 diamants + 1 prismarine → 2 modèles.
- Chances de trouver le modèle par coffre :

| Coffre | Sous l'eau | Hors de l'eau |
|---|---|---|
| Trésor enfoui | 50 % | 50 % |
| Épave — trésor | 35 % | 5 % |
| Grande ruine sous-marine | 25 % | 5 % |
| Épave — cartes | 20 % | 3 % |
| Épave — ravitaillement | 15 % | 2 % |
| Petite ruine sous-marine | 15 % | 3 % |

Pas de modèle à la pêche ni en archéologie.

## Infobulles en jeu

Grises sous le nom, comme des enchantements, et bonus d'armure complète en bas, comme la section d'attributs :

| Objet | Infobulle |
|---|---|
| Épée, hache, lance en netherite | Aura de feu I |
| Outils en netherite | Fusion automatique |
| Armure en netherite | Protection contre le feu I · *Armure complète :* Résistance au feu, Nage dans la lave |
| Épée en Océanite | Détrempe · *Quand mouillé :* +20 % Dégâts d'attaque |
| Lance en Océanite | Détrempe |
| Hache en Océanite | Affinité aquatique · Détrempe · *Quand mouillé :* +20 % Dégâts d'attaque |
| Pelle, houe en Océanite | Affinité aquatique · Détrempe |
| Pioche en Océanite | Affinité aquatique |
| Casque / bottes en Océanite | Apnée I / Agilité aquatique I |
| Armure en Océanite | *Armure complète :* Puissance de conduit |

Un bonus intégré n'est pas affiché si l'objet a déjà le vrai enchantement à un niveau au moins égal.
« Détrempe » regroupe les effets d'eau propres à chaque objet (ralentir/éteindre, boue et béton, terre hydratée, charge sous l'eau).

## Où régler les valeurs

| Quoi | Fichier |
|---|---|
| Statistiques des outils/armes Océanite | `item/ModOceanite.java` |
| Bonus intégrés (enchantement et niveau par objet) | `effects/VirtualEnchantments.java` |
| Objets concernés, test d'armure complète | `effects/ModEquipment.java` |
| Lave −75 %, bonus mouillé +20 %, Lenteur 2 s | `mixin/effects/EquipmentDamageMixin.java` |
| Fusion automatique, boue, béton | `mixin/effects/ToolDropsMixin.java` |
| Poussée de la lance, nage dans la lave | `mixin/effects/FluidMovementMixin.java` |
| Charge de la lance sous l'eau | `mixin/effects/OceaniteSpearMixin.java` |
| Puissance de conduit (armure complète) | `effects/ModEquipmentEffects.java` |
| Chances du modèle dans les coffres | `loot/ModLootTableModifiers.java` |
