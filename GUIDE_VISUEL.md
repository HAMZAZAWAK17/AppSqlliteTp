# 🎓 Guide Visuel - Application CRUD Formation

## 📱 Interface de l'Application

```
┌─────────────────────────────────────────┐
│                                         │
│    📚 Gestion des Formations           │
│                                         │
├─────────────────────────────────────────┤
│                                         │
│  📋 Informations Formation              │
│  ┌───────────────────────────────────┐ │
│  │ Titre *                           │ │
│  │ [                              ]  │ │
│  └───────────────────────────────────┘ │
│  ┌───────────────────────────────────┐ │
│  │ Type *                            │ │
│  │ [                              ]  │ │
│  └───────────────────────────────────┘ │
│  ┌───────────────────────────────────┐ │
│  │ Durée (ex: 3 mois)                │ │
│  │ [                              ]  │ │
│  └───────────────────────────────────┘ │
│                                         │
├─────────────────────────────────────────┤
│                                         │
│  ✏️ Modifier / Supprimer                │
│  ┌───────────────────────────────────┐ │
│  │ ID de la formation                │ │
│  │ [                              ]  │ │
│  └───────────────────────────────────┘ │
│  💡 Utilisez 'Voir Tout' pour les IDs  │
│                                         │
├─────────────────────────────────────────┤
│                                         │
│  ⚡ Actions                              │
│  ┌──────────────┐  ┌──────────────┐   │
│  │ ➕ Ajouter   │  │ 👁️ Voir Tout │   │
│  └──────────────┘  └──────────────┘   │
│  ┌──────────────┐  ┌──────────────┐   │
│  │ ✏️ Modifier  │  │ 🗑️ Supprimer │   │
│  └──────────────┘  └──────────────┘   │
│                                         │
└─────────────────────────────────────────┘
```

## 🔄 Flux de l'Application

### 1️⃣ Ajouter une Formation

```
┌──────────────┐
│   Utilisateur │
└───────┬──────┘
        │ Remplit: Titre, Type, Durée
        ▼
┌───────────────────┐
│  Clic ➕ Ajouter  │
└───────┬───────────┘
        │ Validation
        ▼
┌───────────────────────────┐
│ Titre et Type remplis?    │
└───────┬───────────────────┘
        │ Oui
        ▼
┌────────────────────────────┐
│ DatabaseHelper             │
│ insertFormation()          │
│ → ID auto-généré           │
└───────┬────────────────────┘
        │
        ▼
┌────────────────────────────┐
│ SQLite Database            │
│ INSERT INTO formation_table│
│ VALUES (NULL, titre, type, │
│         duree)             │
│ → ID = 1 (auto)            │
└───────┬────────────────────┘
        │
        ▼
┌────────────────────────────┐
│ Toast Message              │
│ "✓ Formation ajoutée!"     │
└───────┬────────────────────┘
        │
        ▼
┌────────────────────────────┐
│ Champs effacés             │
└────────────────────────────┘
```

### 2️⃣ Voir Toutes les Formations

```
┌──────────────┐
│  Utilisateur  │
└───────┬──────┘
        │ Clic 👁️ Voir Tout
        ▼
┌────────────────────────────┐
│ DatabaseHelper             │
│ getAllFormations()         │
└───────┬────────────────────┘
        │
        ▼
┌────────────────────────────┐
│ SQLite Database            │
│ SELECT * FROM              │
│ formation_table            │
└───────┬────────────────────┘
        │
        ▼
┌────────────────────────────┐
│ Cursor (résultats)         │
│ ID | Titre | Type | Durée  │
│ 1  | Java  | Prog | 3 mois │
│ 2  | Python| Prog | 2 mois │
└───────┬────────────────────┘
        │
        ▼
┌────────────────────────────┐
│ AlertDialog                │
│ ━━━━━━━━━━━━━━━━━━━━      │
│ 📋 ID: 1                   │
│ 📚 Titre: Java             │
│ 🏷️ Type: Programmation     │
│ ⏱️ Durée: 3 mois            │
│ ━━━━━━━━━━━━━━━━━━━━      │
└────────────────────────────┘
```

### 3️⃣ Modifier une Formation

```
┌──────────────┐
│  Utilisateur  │
└───────┬──────┘
        │ 1. Voir Tout (noter ID)
        │ 2. Entrer ID = 1
        │ 3. Modifier: Titre, Type, Durée
        ▼
┌───────────────────┐
│  Clic ✏️ Modifier │
└───────┬───────────┘
        │ Validation
        ▼
┌───────────────────────────┐
│ ID, Titre, Type remplis?  │
└───────┬───────────────────┘
        │ Oui
        ▼
┌────────────────────────────┐
│ DatabaseHelper             │
│ updateFormation(id, ...)   │
└───────┬────────────────────┘
        │
        ▼
┌────────────────────────────┐
│ SQLite Database            │
│ UPDATE formation_table     │
│ SET titre=?, type=?, ...   │
│ WHERE ID = 1               │
└───────┬────────────────────┘
        │
        ▼
┌────────────────────────────┐
│ Toast Message              │
│ "✓ Formation mise à jour!" │
└────────────────────────────┘
```

### 4️⃣ Supprimer une Formation

```
┌──────────────┐
│  Utilisateur  │
└───────┬──────┘
        │ Entrer ID = 1
        ▼
┌───────────────────┐
│ Clic 🗑️ Supprimer │
└───────┬───────────┘
        │
        ▼
┌────────────────────────────┐
│ AlertDialog Confirmation   │
│ "Voulez-vous vraiment      │
│  supprimer cette           │
│  formation?"               │
│  [Oui]  [Non]              │
└───────┬────────────────────┘
        │ Oui
        ▼
┌────────────────────────────┐
│ DatabaseHelper             │
│ deleteFormation(id)        │
└───────┬────────────────────┘
        │
        ▼
┌────────────────────────────┐
│ SQLite Database            │
│ DELETE FROM formation_table│
│ WHERE ID = 1               │
└───────┬────────────────────┘
        │
        ▼
┌────────────────────────────┐
│ Toast Message              │
│ "✓ Formation supprimée!"   │
└────────────────────────────┘
```

## 🗄️ Structure de la Base de Données

```
┌─────────────────────────────────────┐
│      formation_table                │
├──────────┬──────────┬───────────────┤
│ Colonne  │ Type     │ Contraintes   │
├──────────┼──────────┼───────────────┤
│ ID       │ INTEGER  │ PRIMARY KEY   │
│          │          │ AUTOINCREMENT │
├──────────┼──────────┼───────────────┤
│ titre    │ TEXT     │ NOT NULL      │
├──────────┼──────────┼───────────────┤
│ type     │ TEXT     │ NOT NULL      │
├──────────┼──────────┼───────────────┤
│ duree    │ TEXT     │ NULL          │
└──────────┴──────────┴───────────────┘
```

### Exemple de Données

```
┌────┬──────────────────────┬──────────────┬─────────┐
│ ID │ titre                │ type         │ duree   │
├────┼──────────────────────┼──────────────┼─────────┤
│ 1  │ Java Avancé          │ Programmation│ 3 mois  │
│ 2  │ Python pour Débutants│ Programmation│ 6 sem.  │
│ 3  │ Design UI/UX         │ Design       │ 2 mois  │
│ 4  │ Marketing Digital    │ Marketing    │ 40h     │
└────┴──────────────────────┴──────────────┴─────────┘
```

## 🎯 Scénarios d'Utilisation

### Scénario 1 : Créer une Nouvelle Formation

```
Étape 1: Remplir les champs
┌─────────────────────────┐
│ Titre: Android Avancé   │
│ Type: Mobile            │
│ Durée: 4 mois           │
└─────────────────────────┘

Étape 2: Cliquer sur ➕ Ajouter

Étape 3: Résultat
┌─────────────────────────────────┐
│ ✓ Formation ajoutée avec succès!│
│ ID généré automatiquement: 5    │
└─────────────────────────────────┘
```

### Scénario 2 : Consulter les Formations

```
Étape 1: Cliquer sur 👁️ Voir Tout

Étape 2: Résultat
┌─────────────────────────────────┐
│ Liste des Formations            │
│                                 │
│ ━━━━━━━━━━━━━━━━━━━━           │
│ 📋 ID: 1                        │
│ 📚 Titre: Java Avancé           │
│ 🏷️ Type: Programmation          │
│ ⏱️ Durée: 3 mois                 │
│ ━━━━━━━━━━━━━━━━━━━━           │
│ 📋 ID: 2                        │
│ 📚 Titre: Python                │
│ 🏷️ Type: Programmation          │
│ ⏱️ Durée: 6 semaines             │
│ ━━━━━━━━━━━━━━━━━━━━           │
└─────────────────────────────────┘
```

### Scénario 3 : Modifier une Formation

```
Étape 1: Noter l'ID (ex: 1)

Étape 2: Remplir les champs
┌─────────────────────────┐
│ ID: 1                   │
│ Titre: Java Expert      │
│ Type: Programmation     │
│ Durée: 5 mois           │
└─────────────────────────┘

Étape 3: Cliquer sur ✏️ Modifier

Étape 4: Résultat
┌─────────────────────────┐
│ ✓ Formation mise à jour!│
└─────────────────────────┘
```

### Scénario 4 : Supprimer une Formation

```
Étape 1: Entrer l'ID
┌─────────────────────────┐
│ ID: 1                   │
└─────────────────────────┘

Étape 2: Cliquer sur 🗑️ Supprimer

Étape 3: Confirmation
┌─────────────────────────────────┐
│ Voulez-vous vraiment supprimer  │
│ cette formation?                │
│                                 │
│      [Oui]        [Non]         │
└─────────────────────────────────┘

Étape 4: Résultat (si Oui)
┌─────────────────────────┐
│ ✓ Formation supprimée!  │
└─────────────────────────┘
```

## 💡 Astuces

### ✅ Bonnes Pratiques

1. **Toujours utiliser "Voir Tout"** avant de modifier/supprimer
2. **Noter les IDs** pour référence future
3. **Remplir tous les champs obligatoires** (Titre, Type)
4. **Vérifier les messages Toast** pour confirmation

### ⚠️ Erreurs Courantes

```
Erreur 1: "Titre et Type sont obligatoires!"
→ Solution: Remplir les champs marqués *

Erreur 2: "ID est obligatoire!"
→ Solution: Entrer l'ID pour Update/Delete

Erreur 3: "Formation non trouvée"
→ Solution: Vérifier l'ID avec "Voir Tout"
```

## 🎨 Code Couleur des Boutons

```
┌────────────┬──────────┬─────────────┐
│ Bouton     │ Couleur  │ Action      │
├────────────┼──────────┼─────────────┤
│ ➕ Ajouter │ Vert     │ Création    │
│ 👁️ Voir   │ Bleu     │ Lecture     │
│ ✏️ Modifier│ Orange   │ Modification│
│ 🗑️ Supprimer│ Rouge   │ Suppression │
└────────────┴──────────┴─────────────┘
```

---

**Guide créé le : 2026-01-05**  
**Version : 1.0 (Simplifiée)**
