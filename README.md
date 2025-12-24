# Banking Manager - Application de Gestion Bancaire

## Description
Application Android moderne pour la gestion de comptes bancaires avec support REST API (JSON/XML).

## Fonctionnalités
- ✅ Affichage de la liste des comptes bancaires
- ✅ Ajout de nouveaux comptes (COURANT/EPARGNE)
- ✅ Modification des comptes existants
- ✅ Suppression de comptes avec confirmation
- ✅ Support des formats JSON et XML
- ✅ Interface utilisateur Material Design
- ✅ Architecture propre (Models, Network, Data, UI)

## Architecture du Projet

### Structure des packages
```
com.banking.manager/
├── models/              # Modèles de données
│   ├── BankAccount.java
│   └── AccountListWrapper.java
├── network/             # Configuration réseau
│   ├── ApiClient.java
│   └── BankingApiService.java
├── data/                # Gestion des données
│   └── AccountDataManager.java
└── ui/                  # Interface utilisateur
    ├── AccountListActivity.java
    └── AccountViewAdapter.java
```

### Technologies utilisées
- **Android SDK 35** (minSdk 24)
- **Retrofit 2.9.0** - Client REST
- **Gson** - Parser JSON
- **SimpleXML** - Parser XML
- **Material Components** - UI moderne
- **RecyclerView** - Liste optimisée
- **CardView** - Cartes élégantes

## Configuration API

L'application se connecte à l'API REST sur:
```
http://10.0.2.2:8082/banque/comptes
```

### Endpoints utilisés
- `GET /banque/comptes` - Liste tous les comptes (JSON/XML)
- `POST /banque/comptes` - Créer un compte
- `PUT /banque/comptes/{id}` - Modifier un compte
- `DELETE /banque/comptes/{id}` - Supprimer un compte

## Installation

### Prérequis
- Android Studio Arctic Fox ou supérieur
- JDK 11
- Émulateur Android ou appareil physique (API 24+)
- Serveur REST API en cours d'exécution

### Étapes d'installation
1. Ouvrir Android Studio
2. Sélectionner "Open an Existing Project"
3. Naviguer vers le dossier `TP10H`
4. Attendre la synchronisation Gradle
5. Lancer l'application sur un émulateur/appareil

## Utilisation

### Lancer l'application
1. Démarrer le serveur backend sur le port 8082
2. Lancer l'émulateur Android
3. Cliquer sur "Run" dans Android Studio
4. L'application se lancera automatiquement

### Interface utilisateur

#### Écran principal
- **Chips de sélection** : Basculer entre JSON et XML
- **Liste de comptes** : Affiche tous les comptes dans des cartes
- **Bouton flottant (+)** : Ajouter un nouveau compte

#### Actions disponibles
- **Ajouter** : Cliquer sur le bouton (+) en bas à droite
- **Modifier** : Cliquer sur "Modifier" dans une carte
- **Supprimer** : Cliquer sur "Supprimer" (avec confirmation)

## Différences avec le projet original

### Structure du code
- Package: `com.banking.manager` (au lieu de `ma.projet.restclient`)
- Noms de classes différents (BankAccount vs Compte)
- Architecture avec séparation claire des couches
- Gestionnaire de données centralisé

### Interface utilisateur
- Design Material moderne avec Chips
- Cartes colorées selon le type de compte
- Toolbar personnalisé
- Meilleure disposition des boutons

### Implémentation technique
- Callbacks personnalisés pour la gestion asynchrone
- Logging amélioré
- Gestion d'erreurs plus robuste
- Code mieux commenté et structuré

## Captures d'écran
Pour prendre des captures d'écran:
1. Lancer l'application sur l'émulateur
2. Utiliser les outils de capture d'Android Studio
3. Ou utiliser Ctrl+S dans l'émulateur

## Dépannage

### Erreur de connexion réseau
- Vérifier que le serveur backend est démarré
- Pour émulateur: utiliser `10.0.2.2` au lieu de `localhost`
- Vérifier les permissions Internet dans le manifest

### Erreur de build
```bash
./gradlew clean build
```

### Réinitialiser le projet
```bash
./gradlew clean
```

## Auteur
Projet académique - Architecture TP10H
Date: Décembre 2025

## Licence
Projet éducatif - Utilisation académique uniquement
