# 🗄️ Documentation de la Base de Données SQLite

## 📊 Vue d'Ensemble

**Nom de la base de données :** `Formation.db`  
**Version :** 1  
**Type :** SQLite (base de données locale Android)  
**Localisation :** `/data/data/com.example.appsqllitetp/databases/Formation.db`

---

## 📋 Schéma de la Base de Données

### Table 1 : `formation_table`

**Description :** Stocke les informations sur les formations disponibles.

| Colonne | Type | Contraintes | Description |
|---------|------|-------------|-------------|
| `ID` | INTEGER | PRIMARY KEY, AUTOINCREMENT | Identifiant unique de la formation |
| `titre` | TEXT | NOT NULL | Titre de la formation |
| `type` | TEXT | NOT NULL | Type/catégorie de la formation |
| `duree` | TEXT | NULL | Durée de la formation (optionnel) |

**Requête SQL de création :**
```sql
CREATE TABLE formation_table (
    ID INTEGER PRIMARY KEY AUTOINCREMENT,
    titre TEXT NOT NULL,
    type TEXT NOT NULL,
    duree TEXT
);
```

**Exemple de données :**
```sql
INSERT INTO formation_table (titre, type, duree) VALUES
('Développement Android', 'Mobile', '3 mois'),
('Python pour Débutants', 'Programmation', '6 semaines'),
('Design UI/UX', 'Design', '2 mois'),
('Marketing Digital', 'Marketing', '40 heures');
```

---

### Table 2 : `participant_table`

**Description :** Stocke les informations sur les participants inscrits aux formations.

| Colonne | Type | Contraintes | Description |
|---------|------|-------------|-------------|
| `ID` | INTEGER | PRIMARY KEY, AUTOINCREMENT | Identifiant unique du participant |
| `nom` | TEXT | NOT NULL | Nom de famille du participant |
| `prenom` | TEXT | NOT NULL | Prénom du participant |
| `email` | TEXT | NULL | Adresse email (optionnel) |
| `formation_id` | INTEGER | FOREIGN KEY → formation_table(ID) | Référence à la formation |

**Requête SQL de création :**
```sql
CREATE TABLE participant_table (
    ID INTEGER PRIMARY KEY AUTOINCREMENT,
    nom TEXT NOT NULL,
    prenom TEXT NOT NULL,
    email TEXT,
    formation_id INTEGER,
    FOREIGN KEY(formation_id) REFERENCES formation_table(ID) ON DELETE CASCADE
);
```

**Exemple de données :**
```sql
INSERT INTO participant_table (nom, prenom, email, formation_id) VALUES
('Zawak', 'Hamza', 'hamza@example.com', 1),
('Alami', 'Sara', 'sara@example.com', 1),
('Bennani', 'Youssef', 'youssef@example.com', 2),
('El Amrani', 'Fatima', 'fatima@example.com', 3);
```

---

## 🔗 Relations entre Tables

### Relation 1:N (One-to-Many)

```
formation_table (1) ←──── (N) participant_table
```

- **Une formation** peut avoir **plusieurs participants**
- **Un participant** appartient à **une seule formation**

### Clé Étrangère

```sql
FOREIGN KEY(formation_id) REFERENCES formation_table(ID) ON DELETE CASCADE
```

**Comportement :**
- `ON DELETE CASCADE` : Quand une formation est supprimée, tous ses participants sont automatiquement supprimés
- Garantit l'intégrité référentielle : Un participant ne peut pas référencer une formation inexistante

### Diagramme de Relation

```
┌─────────────────────────┐
│   formation_table       │
├─────────────────────────┤
│ ID (PK)                 │◄──┐
│ titre                   │   │
│ type                    │   │
│ duree                   │   │
└─────────────────────────┘   │
                              │
                              │ formation_id (FK)
                              │ ON DELETE CASCADE
                              │
┌─────────────────────────┐   │
│   participant_table     │   │
├─────────────────────────┤   │
│ ID (PK)                 │   │
│ nom                     │   │
│ prenom                  │   │
│ email                   │   │
│ formation_id (FK)       │───┘
└─────────────────────────┘
```

---

## 📝 Requêtes SQL Principales

### 1. Créer une Formation

```sql
INSERT INTO formation_table (titre, type, duree) 
VALUES ('Java Avancé', 'Programmation', '4 mois');
```

### 2. Lire Toutes les Formations

```sql
SELECT * FROM formation_table;
```

### 3. Mettre à Jour une Formation

```sql
UPDATE formation_table 
SET titre = 'Java Expert', 
    type = 'Programmation', 
    duree = '5 mois' 
WHERE ID = 1;
```

### 4. Supprimer une Formation

```sql
DELETE FROM formation_table WHERE ID = 1;
-- Supprime aussi automatiquement tous les participants avec formation_id = 1
```

### 5. Créer un Participant

```sql
INSERT INTO participant_table (nom, prenom, email, formation_id) 
VALUES ('Tazi', 'Ahmed', 'ahmed@example.com', 1);
```

### 6. Lire Tous les Participants

```sql
SELECT * FROM participant_table;
```

### 7. Lire les Participants d'une Formation Spécifique

```sql
SELECT * FROM participant_table 
WHERE formation_id = 1;
```

### 8. Requête JOIN : Participants avec Détails de Formation

```sql
SELECT 
    p.ID,
    p.nom,
    p.prenom,
    p.email,
    f.titre AS formation_titre,
    f.type AS formation_type
FROM participant_table p
LEFT JOIN formation_table f ON p.formation_id = f.ID;
```

**Résultat exemple :**
```
ID | nom    | prenom | email              | formation_titre        | formation_type
---|--------|--------|--------------------|-----------------------|---------------
1  | Zawak  | Hamza  | hamza@example.com  | Développement Android | Mobile
2  | Alami  | Sara   | sara@example.com   | Développement Android | Mobile
3  | Bennani| Youssef| youssef@example.com| Python pour Débutants | Programmation
```

### 9. Compter les Participants par Formation

```sql
SELECT 
    f.ID,
    f.titre,
    COUNT(p.ID) AS nombre_participants
FROM formation_table f
LEFT JOIN participant_table p ON f.ID = p.formation_id
GROUP BY f.ID, f.titre;
```

**Résultat exemple :**
```
ID | titre                  | nombre_participants
---|------------------------|--------------------
1  | Développement Android  | 5
2  | Python pour Débutants  | 3
3  | Design UI/UX           | 0
```

### 10. Trouver les Formations sans Participants

```sql
SELECT f.* 
FROM formation_table f
LEFT JOIN participant_table p ON f.ID = p.formation_id
WHERE p.ID IS NULL;
```

---

## 🔧 Opérations Avancées

### Vérifier l'Intégrité Référentielle

```sql
-- Activer les contraintes de clés étrangères (fait automatiquement dans DatabaseHelper)
PRAGMA foreign_keys = ON;

-- Vérifier les contraintes
PRAGMA foreign_key_check;
```

### Obtenir des Statistiques

```sql
-- Nombre total de formations
SELECT COUNT(*) AS total_formations FROM formation_table;

-- Nombre total de participants
SELECT COUNT(*) AS total_participants FROM participant_table;

-- Formation la plus populaire
SELECT 
    f.titre,
    COUNT(p.ID) AS participants
FROM formation_table f
LEFT JOIN participant_table p ON f.ID = p.formation_id
GROUP BY f.ID, f.titre
ORDER BY participants DESC
LIMIT 1;
```

### Recherche de Participants

```sql
-- Rechercher par nom
SELECT * FROM participant_table 
WHERE nom LIKE '%Zawak%';

-- Rechercher par email
SELECT * FROM participant_table 
WHERE email LIKE '%@example.com';

-- Participants d'un type de formation spécifique
SELECT p.*, f.titre, f.type
FROM participant_table p
JOIN formation_table f ON p.formation_id = f.ID
WHERE f.type = 'Programmation';
```

---

## 🎯 Exemples de Scénarios Complets

### Scénario 1 : Créer une Formation Complète avec Participants

```sql
-- Étape 1: Créer la formation
INSERT INTO formation_table (titre, type, duree) 
VALUES ('React Native', 'Mobile', '3 mois');

-- Étape 2: Récupérer l'ID de la formation créée
-- Supposons que l'ID retourné est 5

-- Étape 3: Ajouter des participants
INSERT INTO participant_table (nom, prenom, email, formation_id) VALUES
('Idrissi', 'Karim', 'karim@example.com', 5),
('Chakir', 'Leila', 'leila@example.com', 5),
('Mansouri', 'Omar', 'omar@example.com', 5);

-- Étape 4: Vérifier le résultat
SELECT 
    p.nom,
    p.prenom,
    f.titre AS formation
FROM participant_table p
JOIN formation_table f ON p.formation_id = f.ID
WHERE f.ID = 5;
```

### Scénario 2 : Transférer des Participants vers une Autre Formation

```sql
-- Transférer tous les participants de la formation 1 vers la formation 2
UPDATE participant_table 
SET formation_id = 2 
WHERE formation_id = 1;
```

### Scénario 3 : Supprimer une Formation et ses Participants

```sql
-- Grâce à ON DELETE CASCADE, cette requête supprime aussi les participants
DELETE FROM formation_table WHERE ID = 1;

-- Vérifier que les participants ont été supprimés
SELECT * FROM participant_table WHERE formation_id = 1;
-- Résultat: 0 lignes
```

---

## 📊 Contraintes et Validations

### Contraintes Implémentées

1. **PRIMARY KEY** : Garantit l'unicité de chaque enregistrement
2. **AUTOINCREMENT** : Génère automatiquement les IDs
3. **NOT NULL** : Empêche les valeurs nulles pour les champs obligatoires
4. **FOREIGN KEY** : Garantit l'intégrité référentielle
5. **ON DELETE CASCADE** : Suppression en cascade

### Validations Côté Application

L'application Java effectue des validations supplémentaires :
- Vérification des champs vides
- Vérification de l'existence de l'ID Formation avant insertion
- Confirmation avant suppression
- Messages d'erreur explicites

---

## 🔍 Débogage et Inspection

### Voir la Structure des Tables

```sql
-- Structure de formation_table
PRAGMA table_info(formation_table);

-- Structure de participant_table
PRAGMA table_info(participant_table);
```

### Voir les Index

```sql
-- Lister tous les index
SELECT * FROM sqlite_master WHERE type = 'index';
```

### Exporter les Données

```sql
-- Sauvegarder toutes les formations
.mode csv
.output formations_backup.csv
SELECT * FROM formation_table;
.output stdout

-- Sauvegarder tous les participants
.output participants_backup.csv
SELECT * FROM participant_table;
.output stdout
```

---

## 📱 Accès via Android Device Monitor

Pour inspecter la base de données sur un appareil Android :

1. Ouvrir Android Studio
2. Aller dans `View → Tool Windows → Device File Explorer`
3. Naviguer vers `/data/data/com.example.appsqllitetp/databases/`
4. Télécharger `Formation.db`
5. Ouvrir avec un outil SQLite (DB Browser for SQLite, etc.)

---

## 🚀 Optimisations Possibles

### Index pour Améliorer les Performances

```sql
-- Index sur formation_id pour accélérer les JOIN
CREATE INDEX idx_participant_formation 
ON participant_table(formation_id);

-- Index sur type pour accélérer les recherches
CREATE INDEX idx_formation_type 
ON formation_table(type);
```

### Vues pour Simplifier les Requêtes

```sql
-- Vue pour afficher les participants avec leurs formations
CREATE VIEW v_participants_formations AS
SELECT 
    p.ID AS participant_id,
    p.nom,
    p.prenom,
    p.email,
    f.ID AS formation_id,
    f.titre AS formation_titre,
    f.type AS formation_type,
    f.duree AS formation_duree
FROM participant_table p
LEFT JOIN formation_table f ON p.formation_id = f.ID;

-- Utilisation de la vue
SELECT * FROM v_participants_formations;
```

---

## 📚 Ressources

- [Documentation SQLite](https://www.sqlite.org/docs.html)
- [Android SQLite Guide](https://developer.android.com/training/data-storage/sqlite)
- [Foreign Keys in SQLite](https://www.sqlite.org/foreignkeys.html)

---

**Dernière mise à jour :** 2026-01-05
