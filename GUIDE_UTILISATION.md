# 🎓 Guide d'Utilisation - Application Gestion des Formations

## 📱 Démarrage Rapide

### 1️⃣ Première Utilisation

Lorsque vous lancez l'application pour la première fois :
- La base de données `Formation.db` est créée automatiquement
- Deux tables sont créées : `formation_table` et `participant_table`
- Le mode **Formation** est sélectionné par défaut

---

## 📋 Mode Formation

### ➕ Ajouter une Formation

**Étapes :**
1. Assurez-vous que le bouton radio **📋 Formation** est sélectionné
2. Remplissez les champs :
   - **Titre*** : Nom de la formation (ex: "Java Avancé")
   - **Type*** : Catégorie (ex: "Programmation", "Design", "Marketing")
   - **Durée** : Optionnel (ex: "2 mois", "40 heures")
3. Cliquez sur **➕ Ajouter**
4. Un message de confirmation apparaît

**Exemple :**
```
Titre: Développement Android
Type: Mobile
Durée: 3 mois
```

### 👁️ Voir Toutes les Formations

**Étapes :**
1. Cliquez sur **👁️ Voir Tout**
2. Un dialogue s'affiche avec toutes les formations
3. Pour chaque formation, vous verrez :
   - 📋 ID
   - 📚 Titre
   - 🏷️ Type
   - ⏱️ Durée
   - 👥 Nombre de participants inscrits

**Exemple d'affichage :**
```
━━━━━━━━━━━━━━━━━━━━
📋 ID: 1
📚 Titre: Développement Android
🏷️ Type: Mobile
⏱️ Durée: 3 mois
👥 Participants: 5
━━━━━━━━━━━━━━━━━━━━
```

### ✏️ Modifier une Formation

**Étapes :**
1. Notez l'ID de la formation à modifier (utilisez **👁️ Voir Tout**)
2. Entrez l'**ID** dans le premier champ
3. Remplissez les nouveaux champs (Titre, Type, Durée)
4. Cliquez sur **✏️ Modifier**
5. Un message de confirmation apparaît

**Exemple :**
```
ID: 1
Titre: Développement Android Avancé (modifié)
Type: Mobile
Durée: 4 mois (modifié)
```

### 🗑️ Supprimer une Formation

**Étapes :**
1. Entrez l'**ID** de la formation à supprimer
2. Cliquez sur **🗑️ Supprimer**
3. Un dialogue de confirmation apparaît :
   - Si la formation a des participants, le nombre est affiché
   - Tous les participants seront supprimés (CASCADE)
4. Confirmez avec **Oui** ou annulez avec **Non**

**⚠️ ATTENTION :** La suppression d'une formation supprime automatiquement tous ses participants !

---

## 👥 Mode Participant

### Basculer vers le Mode Participant

1. Cliquez sur le bouton radio **👥 Participant**
2. Les champs changent automatiquement
3. Un nouveau bouton **🔗 Voir avec Formations** apparaît

### ➕ Ajouter un Participant

**Pré-requis :** Au moins une formation doit exister !

**Étapes :**
1. Sélectionnez le mode **👥 Participant**
2. Remplissez les champs :
   - **Nom*** : Nom de famille (ex: "Zawak")
   - **Prénom*** : Prénom (ex: "Hamza")
   - **Email** : Optionnel (ex: "hamza@example.com")
   - **ID Formation*** : ID d'une formation existante (ex: 1)
3. Cliquez sur **➕ Ajouter**
4. Un message de confirmation apparaît

**Exemple :**
```
Nom: Zawak
Prénom: Hamza
Email: hamza.zawak@gmail.com
ID Formation: 1
```

**Erreur courante :**
- Si l'ID Formation n'existe pas, le message "✗ Erreur lors de l'ajout (vérifiez l'ID Formation)" s'affiche

### 👁️ Voir Tous les Participants

**Étapes :**
1. Cliquez sur **👁️ Voir Tout**
2. Un dialogue s'affiche avec tous les participants
3. Pour chaque participant, vous verrez :
   - 👤 ID
   - 📝 Nom
   - 📝 Prénom
   - 📧 Email
   - 🔗 Formation ID

**Exemple d'affichage :**
```
━━━━━━━━━━━━━━━━━━━━
👤 ID: 1
📝 Nom: Zawak
📝 Prénom: Hamza
📧 Email: hamza@example.com
🔗 Formation ID: 1
━━━━━━━━━━━━━━━━━━━━
```

### 🔗 Voir avec Formations (JOIN)

**Fonctionnalité avancée** : Affiche les participants avec les détails de leur formation

**Étapes :**
1. Cliquez sur **🔗 Voir avec Formations (JOIN)**
2. Un dialogue s'affiche avec les données combinées
3. Pour chaque participant, vous verrez :
   - 👤 Prénom Nom
   - 📧 Email
   - 📚 Titre de la formation
   - 🏷️ Type de formation

**Exemple d'affichage :**
```
📊 PARTICIPANTS AVEC LEURS FORMATIONS

━━━━━━━━━━━━━━━━━━━━
👤 Hamza Zawak
📧 hamza@example.com
📚 Formation: Développement Android
🏷️ Type: Mobile
━━━━━━━━━━━━━━━━━━━━
```

### ✏️ Modifier un Participant

**Étapes :**
1. Notez l'ID du participant à modifier
2. Entrez l'**ID** dans le premier champ
3. Remplissez les nouveaux champs
4. Cliquez sur **✏️ Modifier**

### 🗑️ Supprimer un Participant

**Étapes :**
1. Entrez l'**ID** du participant
2. Cliquez sur **🗑️ Supprimer**
3. Un message de confirmation apparaît

---

## 🎯 Scénarios d'Utilisation Complets

### Scénario 1 : Créer une Formation et Inscrire des Participants

**Étape 1 : Créer la formation**
```
Mode: 📋 Formation
Titre: Python pour Débutants
Type: Programmation
Durée: 6 semaines
Action: ➕ Ajouter
```

**Étape 2 : Vérifier l'ID de la formation**
```
Action: 👁️ Voir Tout
Résultat: ID = 1
```

**Étape 3 : Ajouter le premier participant**
```
Mode: 👥 Participant
Nom: Alami
Prénom: Sara
Email: sara.alami@email.com
ID Formation: 1
Action: ➕ Ajouter
```

**Étape 4 : Ajouter d'autres participants**
```
Répétez l'étape 3 avec d'autres noms
```

**Étape 5 : Voir le résultat**
```
Mode: 👥 Participant
Action: 🔗 Voir avec Formations (JOIN)
```

### Scénario 2 : Modifier une Formation

**Situation :** La durée d'une formation a changé

```
Mode: 📋 Formation
Action: 👁️ Voir Tout (noter l'ID)

ID: 1
Titre: Python pour Débutants
Type: Programmation
Durée: 8 semaines (modifié de 6 à 8)
Action: ✏️ Modifier
```

### Scénario 3 : Supprimer une Formation Complète

**Situation :** Une formation est annulée

```
Mode: 📋 Formation
ID: 1
Action: 🗑️ Supprimer
Confirmation: "Cette formation a 3 participant(s). Voulez-vous vraiment la supprimer?"
Réponse: Oui
Résultat: Formation + 3 participants supprimés
```

---

## ⚠️ Messages d'Erreur Courants

### "Titre et Type sont obligatoires!"
**Cause :** Vous avez oublié de remplir un champ obligatoire
**Solution :** Remplissez tous les champs marqués avec *

### "✗ Erreur lors de l'ajout (vérifiez l'ID Formation)"
**Cause :** L'ID Formation n'existe pas dans la base de données
**Solution :** Utilisez **👁️ Voir Tout** en mode Formation pour voir les IDs disponibles

### "✗ Formation non trouvée"
**Cause :** L'ID entré n'existe pas
**Solution :** Vérifiez l'ID avec **👁️ Voir Tout**

---

## 💡 Astuces et Bonnes Pratiques

### ✅ Bonnes Pratiques

1. **Toujours noter les IDs** : Utilisez **👁️ Voir Tout** pour voir les IDs avant de modifier/supprimer
2. **Vérifier avant de supprimer** : Utilisez **👁️ Voir Tout** pour voir combien de participants sont liés
3. **Créer les formations d'abord** : Créez toujours les formations avant d'ajouter des participants
4. **Utiliser des noms descriptifs** : Donnez des titres clairs à vos formations

### 🎨 Comprendre les Couleurs

- **Vert** (➕ Ajouter) : Action de création
- **Bleu** (👁️ Voir Tout) : Action de consultation
- **Orange** (✏️ Modifier) : Action de modification
- **Rouge** (🗑️ Supprimer) : Action de suppression (attention!)
- **Violet** (🔗 JOIN) : Action avancée

### 📊 Comprendre les Relations

```
Formation (ID=1)
    ├── Participant 1 (formation_id=1)
    ├── Participant 2 (formation_id=1)
    └── Participant 3 (formation_id=1)

Si vous supprimez Formation (ID=1)
→ Les 3 participants sont aussi supprimés automatiquement
```

---

## 🔧 Dépannage

### L'application ne démarre pas
- Vérifiez que toutes les dépendances sont installées
- Synchronisez Gradle (File → Sync Project with Gradle Files)

### Les champs ne s'affichent pas correctement
- Vérifiez que Material Design est bien dans les dépendances
- Nettoyez le projet (Build → Clean Project)

### Les données ne s'enregistrent pas
- Vérifiez que vous avez rempli tous les champs obligatoires (*)
- Vérifiez les messages d'erreur affichés

---

## 📞 Support

Pour toute question ou problème :
1. Consultez le fichier `README.md`
2. Vérifiez les messages d'erreur affichés
3. Utilisez **👁️ Voir Tout** pour déboguer

---

**Bonne utilisation ! 🎉**
