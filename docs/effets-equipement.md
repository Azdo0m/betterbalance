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

## Armures de monture

Les effets ne concernent que l'animal, jamais le cavalier. Les bonus intégrés suivent la même règle que pour l'armure (niveau max, sans cumul).

| Armure | Effets |
|---|---|
| Cheval en netherite | Vitesse des âmes I intégrée (sable et terre des âmes) · **+20 % de vitesse** dans le désert et les badlands · immunité aux flammes · dégâts de lave −75 % · déplacement dans la lave avec la physique de l'eau |
| Cheval en Océanite | Agilité aquatique I intégrée (le cheval ne plonge pas avec un cavalier : effet en surface) · **+20 % de vitesse** sous la pluie et dans les marais / mangroves |
| Nautile en netherite | Immunité aux flammes · dégâts de lave −75 % · nage et respire dans la lave comme dans l'eau (vitesse et ruée comprises) · **Ruée bouillante** : chaque créature percutée pendant la ruée subit 4 dégâts et est projetée (une fois par ruée ; ni le cavalier, ni ses animaux) |
| Nautile en Océanite | **Charge renforcée** : ruée 30 % plus puissante, recharge −40 % (2 s → 1,2 s) · dans l'eau : Régénération (1 PV / 2,5 s) et +20 % de vitesse de nage montée |

### Enchantement des armures de monture

Toutes les armures de cheval et de nautile (cuir, cuivre, fer, or, diamant, netherite, Océanite) s'enchantent à la table et avec des livres, avec l'enchantabilité de leur matériau (l'or s'enchante le mieux). Elles restent **sans durabilité** : ni Solidité, ni Raccommodage (l'Étoile du Nether ne marche pas dessus).

| Armure | Enchantements possibles |
|---|---|
| Cheval et nautile | Protection, Protection contre le feu / les explosions / les projectiles, Épines |
| Cheval seulement | Chute amortie, Agilité aquatique, Vitesse des âmes, Semelles givrantes (ces deux derniers : livres uniquement, comme en vanilla) |

Les enchantements réservés aux pieds (Vitesse des âmes, Agilité aquatique, Semelles givrantes) ne marchent normalement pas sur l'emplacement corps : sur une armure de cheval, le jeu les applique comme si elle était portée aux pieds. Les bonus intégrés suivent la règle habituelle : armure de cheval en netherite + livre Vitesse des âmes III → Vitesse des âmes III.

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
| Armure de cheval en netherite | Vitesse des âmes I · Résistance au feu · Nage dans la lave · *Dans le désert ou les badlands :* +20 % Vitesse |
| Armure de nautile en netherite | Résistance au feu · Nage dans la lave · Ruée bouillante |
| Armure de cheval en Océanite | Agilité aquatique I · *Sous la pluie ou en marais :* +20 % Vitesse |
| Armure de nautile en Océanite | Charge renforcée · *Dans l'eau :* Régénération, +20 % Vitesse |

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
| Enchantements de bottes des armures de cheval (emplacement corps → pieds) | `effects/VirtualEnchantments.java` + `mixin/effects/VirtualEnchantmentMixin.java` |
| Enchantabilité des armures de monture | `item/ModArmor.java` |
| Enchantements autorisés sur les armures de monture | tags `data/betterbalance/tags/item/{horse,mount}_armor.json`, ajoutés à `data/minecraft/tags/item/enchantable/{chest,foot}_armor.json` |
| Nautile : ruée, recharge, régénération, vitesse, ruée bouillante | `mixin/effects/MountNautilusMixin.java` |
| Nautile en netherite : respiration dans la lave | `mixin/effects/NautilusLavaBreathingMixin.java` |
| Cheval : vitesse dans le désert / badlands (netherite), sous la pluie / en marais (Océanite) | `mixin/effects/MountHorseMixin.java` |
