# 🌌 Abyssal Realm (`abyssalrealm`)

**Abyssal Realm** est un mod **Minecraft Fabric 1.20.1** (Java 17, Yarn mappings) qui ajoute une nouvelle dimension souterraine et bioluminescente complète : **le Royaume Abyssal**.

Le mod introduit **3 biomes équilibrés**, **35 blocs** (terrain, végétation, minerais, cristaux, bloc de gelée rebondissant et mobilier gothique interactif), **16 créatures avec drops uniques**, **2 donjons monumentaux**, **2 boss majeurs ré-invocables**, **7 effets d'attaques 3D personnalisés**, un **set complet en Aetherium**, l'**Armure du Titan Forgé** et de nombreuses **armes & artefacts légendaires**, tous accompagnés de leurs **modèles 3D Blockbench (`.bbmodel`)** et textures sur mesure.

---

## 📋 Sommaire

1. [La Dimension : Le Royaume Abyssal](#-la-dimension--le-royaume-abyssal)
2. [Les 3 Biomes](#-les-3-biomes)
3. [Faune & Créatures (16 mobs)](#-faune--créatures-16-mobs)
4. [Les 2 Donjons & Boss Majeurs](#-les-2-donjons--boss-majeurs)
5. [Blocs, Items & Équipements](#-blocs-items--équipements)
6. [Aperçus 3D Blockbench](#-aperçus-3d-blockbench)
7. [Commandes en Jeu](#-commandes-en-jeu)
8. [Installation & Compilation](#-installation--compilation)
9. [Structure du Dépôt](#-structure-du-dépôt)

---

## 🌀 La Dimension : Le Royaume Abyssal

Le **Royaume Abyssal** (`abyssalrealm:abyssal_realm`) est une immense dimension caverneuse souterraine sans soleil, baignée d'un brouillard violet étoilé et éclairée par la bioluminescence de sa flore et de ses cristaux.

### Accéder à la dimension
1. **Crafter le Cœur d'Éclipse** (`abyssalrealm:eclipse_heart`) :
   - `1` Étoile du Nether (au centre)
   - `4` Diamants (en croix)
   - `4` Obsidiennes (aux coins)
2. **Construire un cadre de portail** (format portail du Nether, quelle que soit l'orientation Nord/Sud ou Est/Ouest) en **Pierres des abîmes taillées** (`minecraft:deepslate_bricks`).
3. **Faire clic-droit** sur l'intérieur du cadre avec le **Cœur d'Éclipse** pour ouvrir le **Portail des Abysses**.
4. Le portail génère automatiquement un point d'arrivée sécurisé sur le vrai sol de la caverne (jamais au plafond ni dans les arbres inversés).

---

## 🗺️ Les 3 Biomes

Les 3 biomes sont répartis de manière **équitable (1/3 chacun)** dans la dimension via une disposition en triangle équilatéral dans le plan `(temperature, humidity)` :

| Biome | ID | Ambiance & Blocs emblématiques |
| :--- | :--- | :--- |
| **La Forêt Luminescente** | `abyssalrealm:luminescent_forest` | Cavernes verdoyantes et cyan : *Herbe Bleu Nuit*, *Mousse Luminescente*, *Bûches de Bois d'Ombre*, *Feuilles Bioluminescentes*, *Fougères Abyssales*, *Champignons des Abysses* et *Lianes de Spores*. |
| **Les Pics d'Obsidienne / Désert de Cristal** | `abyssalrealm:crystal_peaks` | Reliefs sombres de *Roche du Vide* (et fissurée), *Piliers*, *Blocs* et *Amas de Cristaux Pourpres*, **forêt luminescente inversée au plafond**, et filons très rares de **Minerai d'Aetherium**. |
| **Les Terres Corrompues** | `abyssalrealm:corrupted_lands` | Terres volcaniques et calcinées : *Pierre Calcinée*, *Cendre Calcinée*, *Blocs de Magma Violet* (infligent Brûlure/Wither), arbres morts en *Bois Pétrifié* et *Racines Corrompues*. |

---

## 🐾 Faune & Créatures (16 mobs)

L'écosystème du Royaume Abyssal repose sur un spawner dédié (`AbyssalEcosystemSpawner`) à **quotas séparés** (faune au sol, faune aérienne, prédateurs de biome à diversité forcée) pour garantir une vie riche et équilibrée dans chaque biome. Toutes les créatures disposent de modèles 3D Blockbench et d'œufs d'apparition dédiés.

### Faune passive & ambiante (7 créatures)
| Créature | Biome principal | Type |
| :--- | :--- | :--- |
| **Cerf de Minuit** (`midnight_stag`) | Forêt Luminescente | Terrestre |
| **Méduse des Spores** (`spore_jelly`) | Forêt Luminescente | Aérien / Flottant |
| **Luciole Abyssale** (`abyssal_firefly`) | Forêt Luminescente | Aérien |
| **Scarabée d'Améthyste** (`crystal_beetle`) | Pics de Cristal | Terrestre |
| **Raie du Vide** (`void_manta`) | Pics de Cristal | Aérien / Planeur |
| **Arpenteur de Cendre** (`ash_strider`) | Terres Corrompues | Terrestre (ignifuge) |
| **Cendrelin** (`ember_crow`) | Terres Corrompues | Aérien (ignifuge) |

### Mobs hostiles & prédateurs (9 créatures)
| Créature | Biome / Zone | Rôle |
| :--- | :--- | :--- |
| **Le Rôdeur d'Ombre** (`shadow_stalker`) | Dimension / Citadelle | Combattant agile de mêlée (également invoqué par l'Archonte) |
| **La Sentinelle de Cristal** (`crystal_sentinel`) | Pics de Cristal | Tireur à distance lançant des *Éclats de Cristal* 3D |
| **Le Colosse de Roche** (`rock_colossus`) | Dimension / Donjons | Gardien lourd et résistant (allié de faction des boss) |
| **Tisseuse de Voûte** (`canopy_weaver`) | Forêt Luminescente / Pics de Cristal | Arachnide prédatrice des voûtes |
| **Mâcheur de Spores** (`spore_lurker`) | Forêt Luminescente | Prédateur terrestre camouflé |
| **Éclaireur Prismatique** (`prism_wisp`) | Pics de Cristal | Entité cristalline lumineuse hostile |
| **Traqueur d'Obsidienne** (`obsidian_hound`) | Pics de Cristal | Prédateur rapide d'obsidienne |
| **Rampant de Magma** (`magma_crawler`) | Terres Corrompues | Prédateur ignifuge projetant des *Globules de Magma* |
| **Spectre Calciné** (`cinder_wraith`) | Terres Corrompues | Spectre de cendre hostile |

---

## 🏰 Les 2 Donjons & Boss Majeurs

Les donjons se génèrent naturellement et de manière déterministe dans le Royaume Abyssal (1 donjon par région de `12×12` chunks, en alternance).

### 1. Le Grand Manoir Englouti (*La Citadelle Engloutie*) — `35×47×22`
Un manoir gothique abyssal entièrement meublé avec tours jumelles, vitraux abyssaux, grand hall et escalier double, salle de banquet (*Tables* et *Chaises en Bois d'Ombre*), bibliothèque arcanique (*Bibliothèques d'Ombre*), *Lustres du Vide*, *Braseros Abyssaux* animés aux flammes violet/bleu/noir, *Tapis Royal*, *Bannières de l'Éclipse*, coffres piégés et une salle du trône cathédrale équipée du **Trône du Vide** (interactif : clic-droit pour s'asseoir !).

- **Boss : L'Archonte du Vide** (`abyssalrealm:void_archon` — **350 PV**, barre de boss violette)
  - **Phase 1 (100 % → 60 % PV)** : Combats au corps à corps et **Ondes de Choc du Vide** au sol.
  - **Phase 2 (60 % → 25 % PV)** : **Invulnérable aux projectiles**, pluie de **Foudre du Vide** et invocation de **Rôdeurs d'Ombre**.
  - **Phase 3 (< 25 % PV)** : Mode rage et invocation de **Singularités du Vide** (effet trou noir attirant le joueur).
- **Récompenses** :
  - **Lame du Vide** (*Void Blade* — clic-droit : *Dash du Vide*).
  - **Couronne de l'Archonte** (casque donnant *Vision Nocturne*, rend les *Rôdeurs d'Ombre* neutres, et **Sneak + Clic-Droit** en main invoque une *Singularité du Vide* miniature).
  - **Essences d'Éclipse** (craft du *Trône du Vide* et des *Bannières de l'Éclipse*).
  - *Ré-invocable en survie avec le **Sceau de l'Archonte**.*

### 2. Le Grand Colisée Astral — `65×65×22`
Un amphithéâtre monumental romano-abyssal avec gradins, 4 grandes arches voûtées d'entrée, colonnade extérieure à deux étages, 4 tours de garde ornées de *Cristaux Astraux* contenant des coffres de loot, et un autel de forge central.

- **Boss : Le Titan Forgé** (`abyssalrealm:forged_titan` — **450 PV**, barre de boss rouge, résistance totale au recul)
  - Fait jaillir des **Pics de Cristal** 3D du sol vers sa cible.
  - Tire un **Rayon Laser Sonique** 3D dévastateur.
  - Fait apparaître des **pièges de Magma Violet** sous les pieds du joueur.
- **Récompenses** :
  - **Noyaux Abyssaux** (craft du **Bloc de Noyau Abyssal**, devenu **Autel de Réparation** : clic-droit avec un équipement abyssal / Aetherium / Lame du Vide → **réparation complète instantanée** !).
  - **Marteau Forgé du Titan** (minage en zone **3×3** + clic-droit fait jaillir une ligne de **Pics de Cristal 3D** !).
  - **Cœur Laser du Titan** (clic-droit tire le **Rayon Laser Sonique 3D** transperçant les ennemis sur 22 blocs !).
  - **Plaques Forgées du Titan** (améliorent l'armure en Aetherium en **Armure du Titan Forgé** : +4 cœurs max, immunité feu/lave/magma violet et Résistance I en set complet !).
  - *Ré-invocable en survie avec le **Noyau d'Éveil du Titan**.*

---

## ⚔️ Blocs, Items & Équipements

Un onglet créatif dédié **Royaume Abyssal** (`abyssalrealm:abyssal_realm_group`) regroupe l'ensemble du contenu du mod.

### Équipements & Armes
- **Set complet en Aetherium** (tous les items sont **ignifuges** et surpassent la Netherite) :
  - **Outils** (*Épée, Pioche, Hache, Pelle, Houe*) : durabilité `3500`, vitesse de minage `12.0`, niveau de minage `5`, enchantabilité `22`.
  - **Armure** (*Casque, Plastron, Jambières, Bottes*) : protection `4 / 10 / 8 / 4`, robustesse `4.5`, résistance au recul `0.25`, enchantabilité `20`.
  - Obtenu en fondant l'**Aetherium Brut** extrait du *Minerai d'Aetherium* en **Lingots d'Aetherium**.
- **Lame du Vide** (`abyssalrealm:void_blade`) : arme légendaire ignifuge lâchée par l'Archonte du Vide.
  - **Capacité active (Clic-Droit)** : *Dash du Vide* qui propulse le joueur vers l'avant dans une traînée de particules et fauche tous les ennemis dans la zone (`14` dégâts + recul, recharge de `3` secondes).
- **Cœur d'Éclipse** (`abyssalrealm:eclipse_heart`) : active le Portail des Abysses.
- **Noyau Abyssal** (`abyssalrealm:abyssal_core`) : récompense du Titan Forgé, sert à fabriquer le **Bloc de Noyau Abyssal** (clic-droit avec un outil/armure abyssal → **réparation complète instantanée**) et à améliorer l'armure en Aetherium en **Armure du Titan Forgé**.
- **Drops uniques & crafts pour les 16 créatures** :
  - *Forêt Luminescente* : **Venaison / Steak de Minuit** (*Vision Nocturne*), **Bois Lumineux** (*Lustres*), **Gelée Bioluminescente** (*Chute Lente*, **Bloc de Gelée Lumineuse** rebondissant & **Élixir de Lévitation**), **Poudre de Luciole** (**Flasque de Lumière**, **Élixir de Vision Nocturne**, *Vitraux*), **Soie du Vide** (**Grappin des Voûtes**, *Tapis*, *Bannières*), **Glande à Spores** (**Bombe à Spores** & **Flèches de Spores**).
  - *Pics de Cristal* : **Carapace Cristalline** (**Bouclier de Cristal** renvoyant les dégâts), **Membrane du Vide** (répare les Élytres & craft la **Cape de Planeur du Vide**), **Prisme de Cristal** (**Bâton Cristallin** & *Cristal Astral*), **Étincelle Prismatique** (**Boussole des Donjons Abyssaux**), **Croc d'Obsidienne** (**Dagues d'Obsidienne** rapides à effet *Wither II*).
  - *Terres Corrompues* : **Cuir Ignifuge** (**Bottes de Cendre** immunisées au *Magma Violet*), **Plume de Braise** (combustible 12 items & **Flèches de Braise**), **Glande de Magma Violet** (**Orbe de Magma 3D** & *Brasero*), **Voile de Cendre** (**Cape de Fumée** : *Invisibilité + Vitesse II*).
  - *Donjons / Transverses* : **Essence d'Ombre** (**Perle d'Ombre** sans dégâts de chute & mobilier du Manoir), **Cœur de Roche du Vide** (**Charme de Robustesse** & *Pierre/Piliers de la Citadelle*).

### Blocs (35 blocs)
- **Terrain & Biomes** : Herbe Bleu Nuit, Mousse Luminescente, Roche du Vide, Roche du Vide Fissurée, Pierre Calcinée, Cendre Calcinée, Bloc de Magma Violet, Minerai d'Aetherium.
- **Flore & Cristaux** : Bûche & Planches de Bois d'Ombre, Feuilles Bioluminescentes, Bûche de Bois Pétrifié, Fougère Abyssale, Lianes de Spores, Racines Corrompues, Champignon des Abysses, Bloc/Pilier/Amas de Cristal Pourpre, Cristal Astral.
- **Architecture & Mobilier du Manoir (tous craftables en survie)** : Pierre de la Citadelle, Pilier de la Citadelle, Vitrail Abyssal, Bibliothèque d'Ombre, Tapis Royal du Vide, Lustre du Vide, **Brasero Abyssal** (allumé avec flammes violettes/bleues/noires), Table en Bois d'Ombre, Chaise en Bois d'Ombre, **Trône du Vide** (s'asseoir par clic-droit), Bannière de l'Éclipse.
- **Spéciaux** : **Bloc de Noyau Abyssal** (*Autel de Réparation instantanée*), **Bloc de Gelée Lumineuse** (rebondissant, annule les dégâts de chute), Portail des Abysses.

### Effets d'attaques 3D personnalisés (7 modèles)
`crystal_shard_projectile`, `crystal_spike`, `magma_glob`, `titan_laser_beam`, `void_lightning`, `void_shockwave`, `void_singularity`.

---

## 🎨 Aperçus 3D Blockbench

Tous les fichiers sources `.bbmodel` (73 modèles) et leurs planches de rendu sont inclus dans [`blockbench-models/`](blockbench-models/).

### Créatures & Boss
![Entités principales](blockbench-models/previews/entities_contact_sheet.png)
![Nouveaux mobs de biomes](blockbench-models/previews/new_mobs_contact_sheet.png)

### Blocs, Décoration & Manoir
![Blocs principaux](blockbench-models/previews/blocks_contact_sheet.png)
![Blocs décoratifs](blockbench-models/previews/deco_blocks_contact_sheet.png)
![Mobilier du Manoir](blockbench-models/previews/manor_blocks_contact_sheet.png)

### Items, Armures, Drops & Attaques 3D
![Items et armure en Aetherium](blockbench-models/previews/items_armor_contact_sheet.png)
![Équipements de boss & armes 3D](blockbench-models/previews/boss_gear_contact_sheet.png)
![Drops des 16 créatures](blockbench-models/previews/mob_drops_contact_sheet.png)
![Objets craftés, flèches & consommables](blockbench-models/previews/crafted_items_contact_sheet.png)
![Effets d'attaques 3D](blockbench-models/previews/attacks_contact_sheet.png)

---

## 💻 Commandes en Jeu

Disponibles avec les permissions opérateur (niveau 2) pour tester ou explorer rapidement :

| Commande | Effet |
| :--- | :--- |
| `/abyssalrealm tp_dimension` | Téléporte directement le joueur dans le Royaume Abyssal |
| `/abyssalrealm locate_citadel` | Indique les coordonnées du Grand Manoir Englouti le plus proche |
| `/abyssalrealm locate_colosseum` | Indique les coordonnées du Grand Colisée Astral le plus proche |
| `/abyssalrealm spawn_citadel` | Génère immédiatement le Grand Manoir Englouti à la position du joueur |
| `/abyssalrealm spawn_colosseum` | Génère immédiatement le Grand Colisée Astral à la position du joueur |

---

## 🛠️ Installation & Compilation

### Télécharger le mod (`.jar`)
Les versions compilées (`abyssalrealm-<version>.jar`) sont générées et publiées automatiquement dans l'onglet **[Releases](https://github.com/dgallay-2307/Abyss_mod_minecraft/releases)** à chaque `push` sur `main` (auto-incrémentation `0.1.0` → `0.1.1` → `0.1.2`… ; modifier `mod_version` dans `gradle.properties` permet de passer à `0.2.0`, `1.0.0`, etc.).

### Prérequis
- **Minecraft** `1.20.1`
- **Fabric Loader** `>= 0.15.0` (testé avec `0.15.11`)
- **Fabric API** (`0.92.2+1.20.1`)
- **Java 17** (OpenJDK 17)

### Compiler le mod localement (`.jar`)
```bash
./gradlew build
```
Le fichier compilé est généré dans `build/libs/abyssalrealm-<version>.jar`. Il suffit ensuite de le placer dans votre dossier `mods/` avec Fabric API.

### Lancer un client Minecraft de test
```bash
./gradlew runClient
```

---

## 📁 Structure du Dépôt

```text
Abyss_mod_minecraft/
├── src/
│   └── main/
│       ├── java/com/abyssalrealm/
│       │   ├── AbyssalRealm.java               # Initialisation principale
│       │   ├── block/                          # Blocs custom (Portail, Magma, Brasero, Trône...)
│       │   ├── item/                           # Aetherium, Lame du Vide, Cœur d'Éclipse, onglet créatif
│       │   ├── entity/                         # 16 mobs, 2 boss, 7 entités d'attaques 3D
│       │   ├── client/                         # Modèles 3D Java & Renderers
│       │   └── world/                          # Biomes, features (arbres inversés), donjons, spawner, commandes
│       └── resources/
│           ├── assets/abyssalrealm/            # Blockstates, modèles JSON, textures PNG, langues (fr_fr / en_us)
│           └── data/abyssalrealm/              # Dimension, biomes, noise_settings, worldgen, recettes, loot
├── blockbench-models/                          # Sources Blockbench (.bbmodel) & planches de prévisualisation
│   ├── armor/
│   ├── attacks/
│   ├── blocks/
│   ├── entities/
│   ├── items/
│   └── previews/
├── generate_models.py                          # Script utilitaire de génération de JSON
├── generate_textures.py                        # Script utilitaire de génération de textures
├── build.gradle
├── gradle.properties
└── README.md
```
