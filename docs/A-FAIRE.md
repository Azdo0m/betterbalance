# À faire — BetterBalance

Liste de travail (modifiable). Cocher `[x]` quand c'est fait.

## Portage 26.3 (branche `mc-26.3`)

- [x] Chaîne d'outils (Java 25, Loom 1.19, Loader 0.20.1, Fabric API 0.167.0+26.3, Gradle 9.8.2) et code Java
- [x] Données recopiées depuis 26.3 (loot tables), succès de recettes, échanges du bibliothécaire et houe en données
- [ ] **Tester en jeu** (`runClient`) et vérifier les logs : erreurs de chargement de données (`Couldn't parse`, `Failed to load`), surtout les échanges du bibliothécaire (Mending → Solidité III) et la houe hydratée
- [ ] Armure en Océanite sur les mobs bébés : la 26.3 ajoute une couche `humanoid_baby` à l'équipement (texture `textures/entity/equipment/humanoid_baby/oceanite.png` à créer, puis l'ajouter à `equipment/oceanite.json`)
- [ ] Décider si on maintient encore la 1.21.11 ou si on la laisse sur `mc-1.21.11` sans la mettre à jour

## Priorité

- [x] Tester en jeu les ajouts du 2026-12-02 (outils/armes Océanite, modèle d'amélioration, effets Netherite/Océanite, infobulles, élytres)
- [ ] Commiter tout le travail depuis `5df59ab`
- [x] **Bug** : ajouter la pioche en Océanite au tag `minecraft:cluster_max_harvestables` (sinon elle récolte moins d'améthyste que les autres pioches)

## Contenu Océanite

- [ ] Lingot d'Océanite comme **matériau de garniture d'armure** (trim) : entrée `trim_material` (couleur), tag `minecraft:trim_materials`, textures de palette
- [x] **Armures de cheval et de nautile en Océanite** (équivalents netherite), via le modèle d'amélioration
- [x] Effets des armures de cheval et de nautile (netherite et Océanite)
- [x] Armures de cheval et de nautile enchantables (protections, Épines ; enchantements de bottes pour le cheval)
- [ ] Tester en jeu les effets des armures de monture, surtout la ruée bouillante (expérimentale) et le nautile dans la lave
- [ ] Texture définitive du **modèle d'amélioration en Océanite** (actuellement : placeholder = modèle de netherite recoloré en cyan)
- [ ] *(optionnel)* Objets en Océanite qui flottent / ne disparaissent pas dans l'eau (miroir de la netherite dans la lave)
- [ ] *(optionnel)* Succès type « Cover Me in Debris » pour l'armure complète en Océanite

## Équilibrage

- [ ] Statistiques Océanite vs Netherite (actuellement identiques ; les effets de la netherite la rendent plus forte en pratique) — à revoir après plus de jeu
- [ ] Ajuster si besoin : chances du modèle dans les coffres, lave −75 %, bonus mouillé +20 %, poussée/charge de la lance sous l'eau (voir `docs/effets-equipement.md`, section « Où régler les valeurs »)

## Mending

- [ ] Décider pour les livres Mending déjà présents dans les mondes existants : les laisser, les bloquer à l'enclume, ou retirer Mending du livre en gardant les autres enchantements
- [ ] *(optionnel)* Retirer le livre Mending du menu créatif
- [ ] *(optionnel)* Couvrir l'expérience vanilla « Villager Trade Rebalance » (armuriers des marais, coffres des cités antiques)

## Finitions

- [ ] Accent du nom en français : « Oceanite » ou « Océanite » dans `fr_fr.json`
- [ ] Nom de la capacité « Détrempe » à valider (traduction `tooltip.betterbalance.drenching`)

## Technique

- [ ] Remplacer les loot tables entièrement réécrites (Gardien ancien, archéologie des ruines océaniques, coffre-fort sinistre des chambres d'épreuve) par des modifications via `LootTableEvents` de Fabric, pour éviter les conflits avec d'autres mods / mises à jour
- [ ] Vérifier sur **serveur dédié** (Apnée / Agilité aquatique intégrées : léger décalage possible côté client)
