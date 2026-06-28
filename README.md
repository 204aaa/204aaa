# Château de Saint-Bonnet-les-Oules - Application Android

Une application mobile pour découvrir le **Château de Saint-Bonnet-les-Oules**, un monument historique situé dans la région de la Loire, en France.

## 📌 **Fonctionnalités**

- **Accueil** : Présentation du château avec une brève histoire et des boutons d'action.
- **Carte interactive** : Plan du château avec des marqueurs pour les points d'intérêt (POI).
- **Points d'intérêt** : Détails sur les différentes parties du château (tour, salle des chevaliers, etc.).
- **Événements** : Calendrier des événements à venir (visites guidées, ateliers, concerts, etc.).
- **Histoire** : Faits historiques sur le château, classés par période.
- **Billetterie** : (À venir) Réservation de billets en ligne.

## 🛠️ **Technologies utilisées**

- **Langage** : Kotlin
- **Framework** : Android Studio + Jetpack Compose
- **Architecture** : MVVM (Model-View-ViewModel)
- **Cartographie** : Google Maps API
- **Images** : Coil (pour le chargement asynchrone des images)
- **Navigation** : Jetpack Navigation Component

## 📱 **Capture d'écran**

*(À ajouter après l'implémentation)*

## 🚀 **Installation**

### Prérequis
- Android Studio (version 2022.3.1 ou supérieure)
- SDK Android 34 (ou supérieure)
- Une **clé API Google Maps** (voir ci-dessous)

### Étapes

1. **Cloner le dépôt** :
   ```bash
   git clone https://github.com/204aaa/204aaa.git
   cd 204aaa
   ```

2. **Ouvrir le projet dans Android Studio** :
   - Lancer Android Studio.
   - Sélectionner "Open an Existing Project" et choisir le dossier `204aaa`.

3. **Configurer la clé API Google Maps** :
   - Rendez-vous sur la [console Google Cloud](https://console.cloud.google.com/).
   - Créez un projet et activez l'API **Maps SDK for Android**.
   - Générez une clé API.
   - Remplacez `YOUR_GOOGLE_MAPS_API_KEY` dans `app/src/main/AndroidManifest.xml` par votre clé.

4. **Exécuter l'application** :
   - Connectez un appareil Android ou lancez un émulateur.
   - Cliquez sur le bouton **Run** (▶️) dans Android Studio.

## 📂 **Structure du projet**

```
ChateauSaintBonnetApp/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/chateausaintbonnet/
│   │   │   │   ├── data/          # Modèles et repositories
│   │   │   │   ├── di/            # Injection de dépendances (futur)
│   │   │   │   ├── ui/            # Écrans et composants UI
│   │   │   │   │   ├── home/      # Écran d'accueil
│   │   │   │   │   ├── map/       # Carte interactive
│   │   │   │   │   ├── poi/       # Points d'intérêt
│   │   │   │   │   ├── events/    # Événements
│   │   │   │   │   └── ticket/    # Billetterie
│   │   │   │   ├── viewmodel/    # ViewModels
│   │   │   │   └── MainActivity.kt
│   │   │   └── res/               # Ressources (layouts, images, strings)
│   │   └── test/                  # Tests unitaires
│   └── build.gradle
├── build.gradle
├── settings.gradle
└── README.md
```

## 🔧 **Configuration supplémentaire**

### Ajouter des données réelles
Les données actuelles (points d'intérêt, événements, faits historiques) sont en dur dans les repositories. Pour les remplacer par des données réelles :

1. **Utiliser une API** :
   - Créez une API backend (ex: avec Firebase, Node.js, ou Django).
   - Remplacez les repositories par des appels API (ex: avec Retrofit).

2. **Utiliser Firebase** :
   - Ajoutez Firebase à votre projet (voir [documentation Firebase](https://firebase.google.com/docs/android/setup)).
   - Stockez les données dans Firestore ou Realtime Database.

### Personnaliser l'UI
- Modifiez les couleurs dans `app/src/main/res/values/colors.xml`.
- Modifiez les polices dans `app/src/main/java/com/example/chateausaintbonnet/ui/theme/Type.kt`.
- Ajoutez des images dans `app/src/main/res/drawable/`.

## 📝 **Contribuer**

Les contributions sont les bienvenues ! Voici comment contribuer :

1. Forker le projet.
2. Créer une branche pour votre fonctionnalité (`git checkout -b feature/ma-fonctionnalité`).
3. Commiter vos changements (`git commit -m "Ajout de ma fonctionnalité"`).
4. Pousser vers la branche (`git push origin feature/ma-fonctionnalité`).
5. Ouvrir une Pull Request.

## 📄 **Licence**

Ce projet est sous licence **MIT**. Voir le fichier [LICENSE](LICENSE) pour plus de détails.

## 📞 **Contact**

Pour toute question ou suggestion, contactez-nous à :
- Email : contact@chateau-saint-bonnet.fr *(exemple)*
- Site web : [www.chateau-saint-bonnet.fr](https://www.chateau-saint-bonnet.fr) *(exemple)*

---

**Merci d'utiliser l'application du Château de Saint-Bonnet-les-Oules !** 🏰
