# 🎨 Guide Visuel - App_Save2

## 📱 Aperçu de l'Application

```
╔═══════════════════════════════════════╗
║                                       ║
║    👥 Gestion des Clients            ║
║                                       ║
╠═══════════════════════════════════════╣
║                                       ║
║  📋 Informations Client               ║
║  ┌─────────────────────────────────┐ ║
║  │ Nom du client *                 │ ║
║  │ [Ahmed Alami                 ]  │ ║
║  └─────────────────────────────────┘ ║
║                                       ║
╠═══════════════════════════════════════╣
║                                       ║
║  ✏️ Modifier / Supprimer               ║
║  ┌─────────────────────────────────┐ ║
║  │ ID du client                    │ ║
║  │ [1                           ]  │ ║
║  └─────────────────────────────────┘ ║
║  💡 Utilisez 'Afficher' pour les IDs ║
║                                       ║
╠═══════════════════════════════════════╣
║                                       ║
║  ⚡ Actions                            ║
║  ┌──────────────┐  ┌──────────────┐ ║
║  │ ➕ Ajouter   │  │ 👁️ Afficher  │ ║
║  └──────────────┘  └──────────────┘ ║
║  ┌──────────────┐  ┌──────────────┐ ║
║  │ ✏️ Modifier  │  │ 🗑️ Supprimer │ ║
║  └──────────────┘  └──────────────┘ ║
║                                       ║
╚═══════════════════════════════════════╝
```

---

## 🔄 Flux des Opérations

### 1️⃣ Ajouter un Client

```
┌─────────────┐
│ Utilisateur │
└──────┬──────┘
       │ Saisit: "Ahmed Alami"
       ▼
┌──────────────────┐
│ Clic ➕ Ajouter  │
└──────┬───────────┘
       │ Validation
       ▼
┌─────────────────────┐
│ Nom rempli?         │
└──────┬──────────────┘
       │ Oui
       ▼
┌──────────────────────────┐
│ DatabaseHelper           │
│ ajouterClient("Ahmed")   │
└──────┬───────────────────┘
       │
       ▼
┌──────────────────────────┐
│ SQLite: gestion.db       │
│ INSERT INTO client       │
│ (nom) VALUES ('Ahmed')   │
│ → ID = 1 (AUTOINCREMENT)│
└──────┬───────────────────┘
       │
       ▼
┌──────────────────────────┐
│ Toast Message            │
│ "✓ Client ajouté!"       │
└──────┬───────────────────┘
       │
       ▼
┌──────────────────────────┐
│ Champs effacés           │
└──────────────────────────┘
```

### 2️⃣ Afficher les Clients

```
┌─────────────┐
│ Utilisateur │
└──────┬──────┘
       │ Clic 👁️ Afficher
       ▼
┌──────────────────────────┐
│ DatabaseHelper           │
│ afficherClients()        │
└──────┬───────────────────┘
       │
       ▼
┌──────────────────────────┐
│ SQLite: gestion.db       │
│ SELECT * FROM client     │
└──────┬───────────────────┘
       │
       ▼
┌──────────────────────────┐
│ Cursor (résultats)       │
│ ┌────┬──────────────┐   │
│ │ id │ nom          │   │
│ ├────┼──────────────┤   │
│ │ 1  │ Ahmed Alami  │   │
│ │ 2  │ Sara Bennani │   │
│ └────┴──────────────┘   │
└──────┬───────────────────┘
       │
       ▼
┌──────────────────────────┐
│ AlertDialog              │
│ ━━━━━━━━━━━━━━━━━━━━    │
│ 👤 ID: 1                 │
│ 📝 Nom: Ahmed Alami      │
│ ━━━━━━━━━━━━━━━━━━━━    │
│ 👤 ID: 2                 │
│ 📝 Nom: Sara Bennani     │
│ ━━━━━━━━━━━━━━━━━━━━    │
└──────────────────────────┘
```

### 3️⃣ Modifier un Client

```
┌─────────────┐
│ Utilisateur │
└──────┬──────┘
       │ 1. Afficher (noter ID=1)
       │ 2. Saisir ID: 1
       │ 3. Saisir Nom: "Ahmed Alaoui"
       ▼
┌──────────────────┐
│ Clic ✏️ Modifier │
└──────┬───────────┘
       │ Validation
       ▼
┌─────────────────────┐
│ ID et Nom remplis?  │
└──────┬──────────────┘
       │ Oui
       ▼
┌──────────────────────────────┐
│ DatabaseHelper               │
│ modifierClient("1", "Ahmed") │
└──────┬───────────────────────┘
       │
       ▼
┌──────────────────────────────┐
│ SQLite: gestion.db           │
│ UPDATE client                │
│ SET nom = 'Ahmed Alaoui'     │
│ WHERE id = 1                 │
└──────┬───────────────────────┘
       │
       ▼
┌──────────────────────────────┐
│ Toast Message                │
│ "✓ Client modifié!"          │
└──────────────────────────────┘
```

### 4️⃣ Supprimer un Client

```
┌─────────────┐
│ Utilisateur │
└──────┬──────┘
       │ Saisir ID: 1
       ▼
┌───────────────────┐
│ Clic 🗑️ Supprimer │
└──────┬────────────┘
       │
       ▼
┌──────────────────────────┐
│ AlertDialog Confirmation │
│ "Voulez-vous vraiment    │
│  supprimer ce client?"   │
│  [Oui]  [Non]            │
└──────┬───────────────────┘
       │ Oui
       ▼
┌──────────────────────────┐
│ DatabaseHelper           │
│ supprimerClient("1")     │
└──────┬───────────────────┘
       │
       ▼
┌──────────────────────────┐
│ SQLite: gestion.db       │
│ DELETE FROM client       │
│ WHERE id = 1             │
└──────┬───────────────────┘
       │
       ▼
┌──────────────────────────┐
│ Toast Message            │
│ "✓ Client supprimé!"     │
└──────────────────────────┘
```

---

## 🗄️ Architecture de la Base de Données

```
┌─────────────────────────────────┐
│      gestion.db                 │
│                                 │
│  ┌───────────────────────────┐ │
│  │  Table: client            │ │
│  ├───────┬───────────────────┤ │
│  │ id    │ INTEGER           │ │
│  │       │ PRIMARY KEY       │ │
│  │       │ AUTOINCREMENT     │ │
│  ├───────┼───────────────────┤ │
│  │ nom   │ TEXT              │ │
│  │       │ NOT NULL          │ │
│  └───────┴───────────────────┘ │
└─────────────────────────────────┘
```

### Exemple de Données

```
┌────────────────────────────┐
│  Table: client             │
├────┬───────────────────────┤
│ id │ nom                   │
├────┼───────────────────────┤
│ 1  │ Ahmed Alami           │
│ 2  │ Sara Bennani          │
│ 3  │ Youssef Tazi          │
│ 4  │ Fatima El Amrani      │
│ 5  │ Karim Idrissi         │
└────┴───────────────────────┘
```

---

## 📊 Diagramme de Classes

```
┌─────────────────────────────────────┐
│      DatabaseHelper                 │
├─────────────────────────────────────┤
│ - DATABASE_NAME: String             │
│ - DATABASE_VERSION: int             │
│ - TABLE_CLIENT: String              │
│ - COL_ID: String                    │
│ - COL_NOM: String                   │
├─────────────────────────────────────┤
│ + DatabaseHelper(Context)           │
│ + onCreate(SQLiteDatabase)          │
│ + onUpgrade(SQLiteDatabase, int, int)│
│ + ajouterClient(String): boolean    │
│ + afficherClients(): Cursor         │
│ + modifierClient(String, String): boolean│
│ + supprimerClient(String): Integer  │
└─────────────────────────────────────┘
           ▲
           │ utilise
           │
┌─────────────────────────────────────┐
│      MainActivity                   │
├─────────────────────────────────────┤
│ - myDb: DatabaseHelper              │
│ - editIdUpdate: EditText            │
│ - editNom: EditText                 │
│ - btnAjouter: Button                │
│ - btnAfficher: Button               │
│ - btnModifier: Button               │
│ - btnSupprimer: Button              │
├─────────────────────────────────────┤
│ + onCreate(Bundle)                  │
│ - initializeViews()                 │
│ - setupListeners()                  │
│ - ajouterClient()                   │
│ - afficherClients()                 │
│ - modifierClient()                  │
│ - supprimerClient()                 │
│ - showMessage(String, String)       │
└─────────────────────────────────────┘
```

---

## 🎯 Scénarios d'Utilisation

### Scénario 1 : Premier Ajout

```
État Initial: Base de données vide
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

Action:
┌─────────────────────────┐
│ Nom: Ahmed Alami        │
│ → ➕ Ajouter            │
└─────────────────────────┘

Résultat:
┌─────────────────────────┐
│ ✓ Client ajouté!        │
│ ID généré: 1            │
└─────────────────────────┘

État Final:
┌────┬──────────────┐
│ id │ nom          │
├────┼──────────────┤
│ 1  │ Ahmed Alami  │
└────┴──────────────┘
```

### Scénario 2 : Ajouts Multiples

```
Action 1:
Nom: Ahmed Alami → ➕ Ajouter → ID: 1

Action 2:
Nom: Sara Bennani → ➕ Ajouter → ID: 2

Action 3:
Nom: Youssef Tazi → ➕ Ajouter → ID: 3

Résultat (👁️ Afficher):
━━━━━━━━━━━━━━━━━━━━
👤 ID: 1
📝 Nom: Ahmed Alami
━━━━━━━━━━━━━━━━━━━━
👤 ID: 2
📝 Nom: Sara Bennani
━━━━━━━━━━━━━━━━━━━━
👤 ID: 3
📝 Nom: Youssef Tazi
━━━━━━━━━━━━━━━━━━━━
```

### Scénario 3 : Modification

```
État Avant:
┌────┬──────────────┐
│ id │ nom          │
├────┼──────────────┤
│ 1  │ Ahmed Alami  │
└────┴──────────────┘

Action:
┌─────────────────────────┐
│ ID: 1                   │
│ Nom: Ahmed Alaoui       │
│ → ✏️ Modifier           │
└─────────────────────────┘

État Après:
┌────┬──────────────┐
│ id │ nom          │
├────┼──────────────┤
│ 1  │ Ahmed Alaoui │
└────┴──────────────┘
```

### Scénario 4 : Suppression

```
État Avant:
┌────┬──────────────┐
│ id │ nom          │
├────┼──────────────┤
│ 1  │ Ahmed Alaoui │
│ 2  │ Sara Bennani │
│ 3  │ Youssef Tazi │
└────┴──────────────┘

Action:
┌─────────────────────────┐
│ ID: 2                   │
│ → 🗑️ Supprimer          │
│ → Confirmer "Oui"       │
└─────────────────────────┘

État Après:
┌────┬──────────────┐
│ id │ nom          │
├────┼──────────────┤
│ 1  │ Ahmed Alaoui │
│ 3  │ Youssef Tazi │
└────┴──────────────┘
```

---

## 🎨 Code Couleur

```
┌──────────────┬──────────┬─────────┬──────────────┐
│ Bouton       │ Couleur  │ Hex     │ Signification│
├──────────────┼──────────┼─────────┼──────────────┤
│ ➕ Ajouter   │ 🟢 Vert  │ #27AE60 │ Création     │
│ 👁️ Afficher │ 🔵 Bleu  │ #3498DB │ Lecture      │
│ ✏️ Modifier  │ 🟠 Orange│ #F39C12 │ Modification │
│ 🗑️ Supprimer│ 🔴 Rouge │ #E74C3C │ Suppression  │
└──────────────┴──────────┴─────────┴──────────────┘
```

---

## ⚠️ Messages d'Erreur

### Erreur 1 : Champ Vide

```
Situation:
┌─────────────────────────┐
│ Nom: [            ]     │
│ → ➕ Ajouter            │
└─────────────────────────┘

Message:
┌─────────────────────────┐
│ ⚠️ Le nom est           │
│    obligatoire!         │
└─────────────────────────┘
```

### Erreur 2 : ID Manquant

```
Situation:
┌─────────────────────────┐
│ ID: [            ]      │
│ Nom: Ahmed Alaoui       │
│ → ✏️ Modifier           │
└─────────────────────────┘

Message:
┌─────────────────────────┐
│ ⚠️ ID et Nom sont       │
│    obligatoires!        │
└─────────────────────────┘
```

### Erreur 3 : Client Inexistant

```
Situation:
┌─────────────────────────┐
│ ID: 99                  │
│ → 🗑️ Supprimer          │
└─────────────────────────┘

Message:
┌─────────────────────────┐
│ ✗ Client non trouvé     │
└─────────────────────────┘
```

---

## 📝 Aide-Mémoire

### Opérations Rapides

```
┌─────────────────────────────────────┐
│ AJOUTER                             │
│ 1. Remplir Nom                      │
│ 2. Cliquer ➕                        │
│ 3. ID auto-généré                   │
├─────────────────────────────────────┤
│ AFFICHER                            │
│ 1. Cliquer 👁️                       │
│ 2. Noter les IDs                    │
├─────────────────────────────────────┤
│ MODIFIER                            │
│ 1. Noter ID (via Afficher)          │
│ 2. Remplir ID + Nom                 │
│ 3. Cliquer ✏️                        │
├─────────────────────────────────────┤
│ SUPPRIMER                           │
│ 1. Remplir ID                       │
│ 2. Cliquer 🗑️                        │
│ 3. Confirmer                        │
└─────────────────────────────────────┘
```

---

**Guide Visuel créé le : 2026-01-05**  
**Version : 1.0**  
**Application : App_Save2**
