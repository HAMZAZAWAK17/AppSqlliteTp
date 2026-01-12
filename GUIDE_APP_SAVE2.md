# 📱 Guide de Création - App_Save2

## 🎯 Objectif

Créer une application Android **App_Save2** pour gérer une liste de clients avec SQLite.

---

## 📋 Spécifications

### Base de Données
- **Nom** : `gestion.db`
- **Table** : `client`
- **Champs** : 
  - `id` (INTEGER, PRIMARY KEY, AUTOINCREMENT)
  - `nom` (TEXT, NOT NULL)

### Opérations CRUD
1. ✅ **Ajouter** un client
2. ✅ **Afficher** tous les clients
3. ✅ **Modifier** un client
4. ✅ **Supprimer** un client

---

## 🚀 Étapes de Création

### 1️⃣ Créer un Nouveau Projet Android Studio

```
1. Ouvrir Android Studio
2. File → New → New Project
3. Sélectionner: Empty Views Activity
4. Configurer:
   - Name: App_Save2
   - Package name: com.example.app_save2
   - Save location: C:\Users\Hamza\AndroidStudioProjects\App_Save2
   - Language: Java
   - Minimum SDK: API 24
5. Cliquer: Finish
```

### 2️⃣ Copier les Fichiers

#### A. DatabaseHelper.java

```
Source: DatabaseHelper_AppSave2.java
Destination: app/src/main/java/com/example/app_save2/DatabaseHelper.java

Actions:
1. Copier le contenu de DatabaseHelper_AppSave2.java
2. Créer DatabaseHelper.java dans le package
3. Coller le contenu
```

#### B. MainActivity.java

```
Source: MainActivity_AppSave2.java
Destination: app/src/main/java/com/example/app_save2/MainActivity.java

Actions:
1. Ouvrir MainActivity.java existant
2. Remplacer tout le contenu par celui de MainActivity_AppSave2.java
```

#### C. activity_main.xml

```
Source: activity_main_AppSave2.xml
Destination: app/src/main/res/layout/activity_main.xml

Actions:
1. Ouvrir activity_main.xml existant
2. Remplacer tout le contenu par celui de activity_main_AppSave2.xml
```

### 3️⃣ Mettre à Jour build.gradle.kts

Ouvrir `app/build.gradle.kts` et vérifier:

```kotlin
android {
    namespace = "com.example.app_save2"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.app_save2"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
    }
}

dependencies {
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
}
```

### 4️⃣ Synchroniser le Projet

```
File → Sync Project with Gradle Files
```

### 5️⃣ Lancer l'Application

```
1. Connecter un appareil ou démarrer un émulateur
2. Cliquer sur ▶️ Run
3. Sélectionner l'appareil
```

---

## 📁 Structure du Projet

```
App_Save2/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/app_save2/
│   │   │   │   ├── DatabaseHelper.java      ← Gestion BDD
│   │   │   │   └── MainActivity.java        ← Logique UI
│   │   │   └── res/
│   │   │       └── layout/
│   │   │           └── activity_main.xml    ← Interface
│   │   └── androidTest/
│   └── build.gradle.kts
└── build.gradle.kts
```

---

## 🗄️ Structure de la Base de Données

### Table `client`

```sql
CREATE TABLE client (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    nom TEXT NOT NULL
);
```

### Exemple de Données

```
┌────┬─────────────────┐
│ id │ nom             │
├────┼─────────────────┤
│ 1  │ Ahmed Alami     │
│ 2  │ Sara Bennani    │
│ 3  │ Youssef Tazi    │
│ 4  │ Fatima El Amrani│
└────┴─────────────────┘
```

---

## 📱 Interface Utilisateur

### Section 1 : Informations Client
```
📋 Informations Client
┌─────────────────────────┐
│ Nom du client *         │
│ [                    ]  │
└─────────────────────────┘
```

### Section 2 : Modifier / Supprimer
```
✏️ Modifier / Supprimer
┌─────────────────────────┐
│ ID du client            │
│ [                    ]  │
└─────────────────────────┘
💡 Utilisez 'Afficher' pour connaître les IDs
```

### Section 3 : Actions
```
⚡ Actions
┌──────────────┐  ┌──────────────┐
│ ➕ Ajouter   │  │ 👁️ Afficher  │
└──────────────┘  └──────────────┘
┌──────────────┐  ┌──────────────┐
│ ✏️ Modifier  │  │ 🗑️ Supprimer │
└──────────────┘  └──────────────┘
```

---

## 🎯 Utilisation

### ➕ Ajouter un Client

```
1. Remplir: Nom du client (ex: "Ahmed Alami")
2. Cliquer: ➕ Ajouter
3. L'ID est généré automatiquement
4. Message: "✓ Client ajouté avec succès!"
```

### 👁️ Afficher les Clients

```
1. Cliquer: 👁️ Afficher
2. Un dialogue affiche tous les clients:
   ━━━━━━━━━━━━━━━━━━━━
   👤 ID: 1
   📝 Nom: Ahmed Alami
   ━━━━━━━━━━━━━━━━━━━━
   👤 ID: 2
   📝 Nom: Sara Bennani
   ━━━━━━━━━━━━━━━━━━━━
```

### ✏️ Modifier un Client

```
1. Utiliser 'Afficher' pour connaître l'ID
2. Entrer: ID (ex: 1)
3. Entrer: Nouveau nom (ex: "Ahmed Alaoui")
4. Cliquer: ✏️ Modifier
5. Message: "✓ Client modifié!"
```

### 🗑️ Supprimer un Client

```
1. Entrer: ID du client (ex: 1)
2. Cliquer: 🗑️ Supprimer
3. Confirmer dans le dialogue
4. Message: "✓ Client supprimé!"
```

---

## 🔧 Classe DatabaseHelper

### Méthodes Principales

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

### Requêtes SQL Utilisées

```sql
-- Création de la table
CREATE TABLE client (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    nom TEXT NOT NULL
);

-- Ajouter
INSERT INTO client (nom) VALUES (?);

-- Afficher
SELECT * FROM client;

-- Modifier
UPDATE client SET nom = ? WHERE id = ?;

-- Supprimer
DELETE FROM client WHERE id = ?;
```

---

## ✅ Checklist de Vérification

Avant de lancer l'application:

- [ ] DatabaseHelper.java créé avec le bon package
- [ ] MainActivity.java mis à jour
- [ ] activity_main.xml mis à jour
- [ ] build.gradle.kts configuré (compileSdk 36)
- [ ] Projet synchronisé avec Gradle
- [ ] Aucune erreur de compilation
- [ ] Émulateur/Appareil prêt

---

## 🎨 Design

### Couleurs des Boutons

| Bouton | Couleur | Code | Action |
|--------|---------|------|--------|
| ➕ Ajouter | Vert | #27AE60 | Création |
| 👁️ Afficher | Bleu | #3498DB | Lecture |
| ✏️ Modifier | Orange | #F39C12 | Modification |
| 🗑️ Supprimer | Rouge | #E74C3C | Suppression |

### Thème Material Design

- **CardView** : Élévation 4dp, Radius 8dp
- **TextInputLayout** : Style OutlinedBox
- **Background** : #F5F5F5 (gris clair)
- **Typography** : Roboto (par défaut Android)

---

## 📝 Exemple Complet

### Scénario : Gérer 3 Clients

```
1. Ajouter Client 1:
   Nom: Ahmed Alami
   → ➕ Ajouter
   → ID généré: 1

2. Ajouter Client 2:
   Nom: Sara Bennani
   → ➕ Ajouter
   → ID généré: 2

3. Ajouter Client 3:
   Nom: Youssef Tazi
   → ➕ Ajouter
   → ID généré: 3

4. Afficher tous:
   → 👁️ Afficher
   → Voir les 3 clients avec leurs IDs

5. Modifier Client 2:
   ID: 2
   Nom: Sara Chakir
   → ✏️ Modifier

6. Supprimer Client 3:
   ID: 3
   → 🗑️ Supprimer
   → Confirmer

7. Afficher résultat:
   → 👁️ Afficher
   → Voir 2 clients (1 et 2)
```

---

## 🚨 Problèmes Courants

### Erreur: "Le nom est obligatoire!"
**Solution**: Remplir le champ Nom avant d'ajouter

### Erreur: "ID et Nom sont obligatoires!"
**Solution**: Remplir les deux champs pour modifier

### Erreur: "Client non trouvé"
**Solution**: Vérifier l'ID avec 'Afficher'

### Erreur de compilation
**Solution**: Synchroniser Gradle (File → Sync Project)

---

## 📚 Comparaison avec AppSqlliteTp

| Aspect | AppSqlliteTp | App_Save2 |
|--------|--------------|-----------|
| Base de données | Formation.db | gestion.db |
| Table | formation_table | client |
| Champs | id, titre, type, duree | id, nom |
| Nombre de champs | 4 | 2 |
| Complexité | Moyenne | Simple |
| Boutons | 4 | 4 |
| Structure | Identique | Identique |

---

## 🎉 Résumé

Vous avez maintenant tous les fichiers pour créer **App_Save2** :

✅ **DatabaseHelper.java** - Gestion de gestion.db  
✅ **MainActivity.java** - CRUD complet  
✅ **activity_main.xml** - Interface moderne  
✅ **Guide complet** - Instructions détaillées  

**Suivez les étapes ci-dessus pour créer votre application! 🚀**

---

*Guide créé le : 2026-01-05*  
*Version : 1.0*
