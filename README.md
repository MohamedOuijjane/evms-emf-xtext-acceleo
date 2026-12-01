# EVMS — Système de gestion d'événements (Model-Driven Engineering)

Ce projet met en œuvre une chaîne **MDE complète** autour d'un système de gestion d'événements : du métamodèle Ecore jusqu'à une application Java Swing, en passant par la génération de code, un DSL textuel et la génération automatique du schéma SQL.

![Java](https://img.shields.io/badge/Java-17%2B-orange)
![Eclipse](https://img.shields.io/badge/Eclipse-Modeling%20Tools-purple)
![EMF](https://img.shields.io/badge/EMF-Ecore-blue)
![Xtext](https://img.shields.io/badge/DSL-Xtext-green)
![Acceleo](https://img.shields.io/badge/M2T-Acceleo-red)

---

## Sommaire

- [Chaîne MDE](#chaîne-mde)
- [Métamodèle](#métamodèle)
- [Structure du dépôt](#structure-du-dépôt)
- [Prérequis](#prérequis)
- [Installation](#installation)
- [Utilisation](#utilisation)
- [Captures d'écran](#captures-décran)

---

## Chaîne MDE

```
 Métamodèle Ecore ──► Code Java (EMF) ──► Éditeur arborescent / diagramme
        │
        ├──► DSL textuel (Xtext) ──► Validation des modèles
        │
        ├──► Script SQL (Acceleo) ──► Base de données PostgreSQL
        │
        └──► Application Java Swing (CRUD)
```

| Étape | Technologie | Projet |
|---|---|---|
| 1. Métamodélisation | Ecore | `eclipse.emf.eventsManagementSystem` |
| 2. Génération du code Java (Model, Edit, Editor) | EMF | `eclipse.emf.eventsManagementSystem`, `.edit`, `.editor` |
| 3. Instances du modèle | Éditeur arborescent EMF | `examples/` |
| 4. Visualisation graphique | Ecore Tools (diagramme `.aird`) | `eclipse.emf.eventsManagementSystem/model` |
| 5. Langage dédié (DSL) | Xtext | `com.evms.dsl`, `.ide`, `.ui`, `.tests`, `.ui.tests` |
| 6. Génération du schéma SQL | Acceleo | `com.evms.acceleo` |
| 7. Interface graphique | Java Swing + JDBC | `com.evms.application` |

---

## Métamodèle

| Classe | Attributs | Références |
|---|---|---|
| `Person` *(abstraite)* | `id`, `fName`, `lName`, `email` | — |
| `Teacher` | hérite de `Person` | — |
| `Participant` | hérite de `Person` | — |
| `Event` | `id`, `title`, `desc`, `startDate`, `endDate` | `teacher`, `place`, `inscriptions [0..*]` |
| `Inscription` | `id`, `date`, `status` | `participant` |
| `Place` | `id`, `name`, `address`, `capacity` | — |

La classe abstraite `Person` factorise les attributs communs à `Teacher` et `Participant`.

---

## Structure du dépôt

```
.
├── eclipse.emf.eventsManagementSystem/          # Métamodèle Ecore + code EMF (model)
│   └── model/
│       ├── eventsManagementSystem.ecore         # Métamodèle
│       ├── eventsManagementSystem.genmodel      # Modèle de génération
│       └── eventsManagementSystem.aird          # Diagramme du métamodèle
├── eclipse.emf.eventsManagementSystem.edit/     # Code EMF (edit)
├── eclipse.emf.eventsManagementSystem.editor/   # Éditeur arborescent généré
├── com.evms.dsl/                                # Grammaire Xtext, validateur, value converters
├── com.evms.dsl.ide/ .ui/ .tests/ .ui.tests/    # Support IDE et tests du DSL
├── com.evms.acceleo/                            # Template Acceleo (generateSQL.mtl) + schema.sql
├── com.evms.application/                        # Application Java Swing
│   └── src/com/evms/application/
│       ├── dao/                                 # Accès aux données (JDBC)
│       ├── service/                             # Validation métier
│       └── ui/                                  # Panneaux Swing (tableau de bord, CRUD)
├── examples/                                    # Exemple d'instance du modèle (XMI)
└── libs/                                        # Pilote JDBC PostgreSQL
```

---

## Prérequis

- **Eclipse Modeling Tools** (EMF et Ecore Tools inclus)
- **Xtext Complete SDK**
- **Acceleo**
- **JDK 17** ou plus récent
- **PostgreSQL** (pour l'application Swing)

---

## Installation

```bash
git clone https://github.com/MohamedOuijjane/evms-emf-xtext-acceleo.git
```

1. Ouvrir Eclipse sur un workspace vide.
2. `File` → `Import` → `General` → **Existing Projects into Workspace**.
3. Sélectionner le dossier cloné et importer tous les projets.
4. Si besoin, régénérer le code :
   - EMF : ouvrir `eventsManagementSystem.genmodel` → clic droit → **Generate All** ;
   - Xtext : clic droit sur `GenerateEvmsDsl.mwe2` → **Run As** → **MWE2 Workflow**.

---

## Utilisation

### Éditeur arborescent (EMF)

1. Clic droit sur un projet → **Run As** → **Eclipse Application**.
2. Dans l'instance lancée : `File` → `New` → `Other` → **EventsManagementSystem Model**.
3. Un exemple d'instance est fourni dans `examples/My.eventsmanagementsystem`.

### DSL textuel (Xtext)

Dans l'instance Eclipse lancée, créer un fichier avec l'extension **`.evms`** :

```
event "Hackathon IA" {
    id 1
    description "Compétition de 48h autour de l'intelligence artificielle"
    startDate "2026-12-10"
    endDate "2026-12-11"
    teacher {
        id 1
        firstName "Karim"
        lastName "Bennani"
        email "karim.bennani@example.com"
    }
    place {
        id 1
        name "Salle principale"
        address "Centre de conférences, Casablanca"
        capacity 200
    }
    inscriptions {
        inscription {
            id 1
            date "2026-12-01"
            status "CONFIRMED"
            participant {
                id 1
                firstName "Salma"
                lastName "El Idrissi"
                email "salma.elidrissi@example.com"
            }
        }
    }
}
```

Le validateur (`EvmsDslValidator`) contrôle notamment :

- que le titre de l'événement n'est pas vide ;
- que la date de fin n'est pas antérieure à la date de début ;
- que la capacité du lieu est strictement positive ;
- que le format de l'adresse e-mail est valide (avertissement).

### Génération SQL (Acceleo)

1. Clic droit sur `com.evms.acceleo/src/.../generateSQL.mtl` → **Run As** → **Launch Acceleo Application**.
2. Modèle d'entrée : `eventsManagementSystem.ecore`.
3. Le fichier `schema.sql` est généré : une table par classe concrète, les clés primaires et les clés étrangères déduites des références du métamodèle.

### Application Java Swing

1. Créer la base PostgreSQL et exécuter `schema.sql`.
2. Adapter les paramètres de connexion dans `com.evms.application/src/com/evms/application/dao/Database.java`.
3. Lancer `com.evms.application.Main`.

L'application propose un tableau de bord et la gestion (ajout, modification, suppression, recherche) des **événements**, **participants**, **inscriptions**, **enseignants** et **lieux**.

---

## Captures d'écran

> Ajouter les captures dans `docs/screenshots/`.

| Diagramme du métamodèle | Application Swing |
|---|---|
| ![Métamodèle](docs/screenshots/metamodel.png) | ![Swing](docs/screenshots/swing.png) |

| DSL Xtext | Éditeur arborescent |
|---|---|
| ![DSL](docs/screenshots/dsl.png) | ![Éditeur](docs/screenshots/tree-editor.png) |

---

## Auteur

**Mohamed Ouijjane** — [GitHub](https://github.com/MohamedOuijjane)
