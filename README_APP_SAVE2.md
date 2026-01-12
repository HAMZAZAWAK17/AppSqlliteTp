# 👥 App_Save2 - Gestion des Clients

Application Android simple pour gérer une liste de **Clients** avec SQLite.

## 🎯 Fonctionnalités

### ✨ CRUD Complet
- ➕ **Ajouter** un nouveau client
- 👁️ **Afficher** tous les clients
- ✏️ **Modifier** un client existant
- 🗑️ **Supprimer** un client (avec confirmation)

## 🗄️ Base de Données

### Informations
- **Nom** : `gestion.db`
- **Version** : 1
- **Table** : `client`

### Structure de la Table `client`

| Colonne | Type | Contraintes | Description |
|---------|------|-------------|-------------|
| id | INTEGER | PRIMARY KEY AUTOINCREMENT | Identifiant unique |
| nom | TEXT | NOT NULL | Nom du client |

**Requête SQL :**
```sql
CREATE TABLE client (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    nom TEXT NOT NULL
);
```

## 📱 Interface Utilisateur

### Formulaire de Gestion

```
┌─────────────────────────────────┐
│   👥 Gestion des Clients        │
├─────────────────────────────────┤
│                                 │
│ 📋 Informations Client          │
│ ┌─────────────────────────────┐ │
│ │ Nom du client *             │ │
│ │ [                        ]  │ │
│ └─────────────────────────────┘ │
│                                 │
│ ✏️ Modifier / Supprimer          │
│ ┌─────────────────────────────┐ │
│ │ ID du client                │ │
│ │ [                        ]  │ │
│ └─────────────────────────────┘ │
│                                 │
│ ⚡ Actions                       │
│ [➕ Ajouter]  [👁️ Afficher]     │
│ [✏️ Modifier] [🗑️ Supprimer]    │
└─────────────────────────────────┘
```

## 🚀 Utilisation

### 1. Ajouter un Client

**Étapes :**
1. Entrer le nom du client dans le champ "Nom du client"
2. Cliquer sur **➕ Ajouter**
3. L'ID est généré automatiquement
4. Message de confirmation : "✓ Client ajouté avec succès!"

**Exemple :**
```
Nom: Ahmed Alami
→ Cliquer ➕ Ajouter
→ Client créé avec ID = 1
```

### 2. Afficher les Clients

**Étapes :**
1. Cliquer sur **👁️ Afficher**
2. Un dialogue affiche tous les clients avec leurs IDs

**Affichage :**
```
Liste des Clients
━━━━━━━━━━━━━━━━━━━━
👤 ID: 1
📝 Nom: Ahmed Alami
━━━━━━━━━━━━━━━━━━━━
👤 ID: 2
📝 Nom: Sara Bennani
━━━━━━━━━━━━━━━━━━━━
```

### 3. Modifier un Client

**Étapes :**
1. Utiliser **👁️ Afficher** pour connaître l'ID
2. Entrer l'**ID** dans le champ "ID du client"
3. Entrer le **nouveau nom** dans le champ "Nom du client"
4. Cliquer sur **✏️ Modifier**

**Exemple :**
```
ID: 1
Nom: Ahmed Alaoui (nouveau nom)
→ Cliquer ✏️ Modifier
→ "✓ Client modifié!"
```

### 4. Supprimer un Client

**Étapes :**
1. Entrer l'**ID** du client à supprimer
2. Cliquer sur **🗑️ Supprimer**
3. Confirmer la suppression dans le dialogue

**Exemple :**
```
ID: 1
→ Cliquer 🗑️ Supprimer
→ Confirmer "Oui"
→ "✓ Client supprimé!"
```

## 🛠️ Technologies

- **Android SDK** (API 24+)
- **SQLite** (base de données locale)
- **Material Design Components**
- **Java**

## 📋 Fichiers Principaux

### 1. `DatabaseHelper.java`

Classe qui étend `SQLiteOpenHelper` pour gérer la base de données.

**Méthodes principales :**
```java
// Ajouter un client
public boolean ajouterClient(String nom)

// Afficher tous les clients
public Cursor afficherClients()

// Modifier un client
public boolean modifierClient(String id, String nom)

// Supprimer un client
public Integer supprimerClient(String id)
```

### 2. `MainActivity.java`

Activité principale gérant l'interface utilisateur et les interactions.

**Fonctionnalités :**
- Initialisation des vues (EditText, Button)
- Gestion des événements (onClick)
- Validation des données
- Affichage des messages (Toast, AlertDialog)

### 3. `activity_main.xml`

Layout de l'interface utilisateur avec Material Design.

**Composants :**
- ScrollView (pour le défilement)
- CardView (organisation visuelle)
- TextInputLayout (champs de saisie)
- Button (actions CRUD)

## 📝 Exemple Complet

### Scénario : Gérer une Liste de Clients

```
Étape 1: Ajouter des clients
─────────────────────────────
Nom: Ahmed Alami
→ ➕ Ajouter → ID: 1

Nom: Sara Bennani
→ ➕ Ajouter → ID: 2

Nom: Youssef Tazi
→ ➕ Ajouter → ID: 3

Étape 2: Afficher la liste
─────────────────────────────
→ 👁️ Afficher
Résultat: 3 clients affichés

Étape 3: Modifier un client
─────────────────────────────
ID: 2
Nom: Sara Chakir
→ ✏️ Modifier
Résultat: "✓ Client modifié!"

Étape 4: Supprimer un client
─────────────────────────────
ID: 3
→ 🗑️ Supprimer → Confirmer
Résultat: "✓ Client supprimé!"

Étape 5: Vérifier le résultat
─────────────────────────────
→ 👁️ Afficher
Résultat: 2 clients (ID 1 et 2)
```

## ⚠️ Notes Importantes

### Champs Obligatoires
- **Nom** : Obligatoire pour ajouter un client
- **ID** : Obligatoire pour modifier ou supprimer

### ID Auto-incrémenté
- L'ID est généré automatiquement par SQLite
- Ne pas saisir l'ID lors de l'ajout
- L'ID est nécessaire uniquement pour modifier/supprimer

### Validation
- L'application valide les données avant chaque opération
- Messages d'erreur clairs en cas de champ manquant
- Confirmation requise avant suppression

## 🎨 Design

### Couleurs des Boutons

| Bouton | Couleur | Hex | Signification |
|--------|---------|-----|---------------|
| ➕ Ajouter | Vert | #27AE60 | Création |
| 👁️ Afficher | Bleu | #3498DB | Consultation |
| ✏️ Modifier | Orange | #F39C12 | Modification |
| 🗑️ Supprimer | Rouge | #E74C3C | Suppression |

### Caractéristiques
- **Material Design** : Interface moderne et intuitive
- **CardView** : Organisation claire des sections
- **Icônes Emoji** : Meilleure expérience utilisateur
- **Responsive** : ScrollView pour tous les écrans

## 🔧 Installation

### Prérequis
- Android Studio (dernière version)
- JDK 11 ou supérieur
- Appareil Android ou Émulateur (API 24+)

### Étapes
1. Créer un nouveau projet Android Studio
2. Copier les fichiers fournis :
   - `DatabaseHelper.java`
   - `MainActivity.java`
   - `activity_main.xml`
3. Synchroniser Gradle
4. Lancer l'application

## 📞 Dépannage

### "Le nom est obligatoire!"
**Cause** : Champ nom vide  
**Solution** : Remplir le champ avant d'ajouter

### "ID et Nom sont obligatoires!"
**Cause** : Champs manquants pour la modification  
**Solution** : Remplir les deux champs

### "Client non trouvé"
**Cause** : ID inexistant  
**Solution** : Vérifier l'ID avec "Afficher"

### Erreur de compilation
**Cause** : Projet non synchronisé  
**Solution** : File → Sync Project with Gradle Files

## 📚 Ressources

- [Android Developers](https://developer.android.com/)
- [SQLite Documentation](https://www.sqlite.org/docs.html)
- [Material Design](https://material.io/design)

## 📄 Licence

Projet éducatif - Formation Android

---

**Version** : 1.0  
**Date** : 2026-01-05  
**Auteur** : Projet App_Save2
