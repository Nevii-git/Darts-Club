# Darts Club 🎯

Application Android de gestion de parties de fléchettes, en français, avec annonces vocales natives en anglais britannique.

**Version : 1.4.2 (versionCode 15).**

## Fonctionnalités

- X01 (301, 501, 701), Cricket, Shanghai, Horloge, High Score, Killer, Bob’s 27, 170 et Cricket Cut-Throat.
- Profils de joueurs, records, historique et ratios de victoire.
- Assistance aux finitions, annulation des saisies et validation de la victoire.
- Adversaire virtuel, Legs et Sets, sauvegardes JSON et export CSV.
- Synthèse vocale Android, fonctionnement local.

## Compilation

Prérequis : Android Studio, JDK 17, SDK Android 35, Gradle 8.9. Le plugin Android Gradle est en version 8.7.3.

Ouvrir le dossier racine dans Android Studio et configurer le Gradle JDK sur Java 17. Le Gradle Wrapper n’est pas fourni dans les archives sources initiales. Avec Gradle 8.9 installé, le générer une fois depuis la racine :

```powershell
gradle wrapper --gradle-version 8.9
.\gradlew.bat assembleDebug
```

Sous Linux/macOS : `./gradlew assembleDebug` après génération du wrapper.

APK : `app/build/outputs/apk/debug/app-debug.apk`.

Il est recommandé de versionner les fichiers du wrapper généré (`gradlew`, `gradlew.bat`, `gradle/wrapper/`). Ne pas publier de clé de signature privée ni de données personnelles.

## Architecture

- `app/src/main/assets/index.html` : interface et logique des jeux.
- `app/src/main/java/fr/dartsclub/app/MainActivity.java` : WebView et fonctions Android.
- `app/src/main/AndroidManifest.xml` : configuration Android.

## Mises à jour

Conserver l’identifiant `fr.dartsclub.app`, la signature et le stockage existants. Incrémenter le versionCode pour les prochaines versions. Ne pas désinstaller l’application avant une mise à jour si les données doivent être conservées.

## État du projet

Archive reconstruite à partir des sources distribuées et du dernier pack V1.4.2. La compilation de cette archive n’a pas été relancée. Les modifications locales éventuelles ne sont pas incluses. La correction d’une ancienne volée nécessite de ressaisir les lancers suivants ; la saisie rapide nécessite une saisie individuelle pour les finitions. Les statistiques Legs/Sets sont comptées par manche. Aucune licence de redistribution n’a été choisie.

## V1.4.2
Killer : tirage unique et vies 3/5/7. Challenge : cible imposée par le joueur précédent, 5/10/15/20 tours, Bull et répétitions facultatifs, égalités partagées. BOT : six niveaux et trois variantes adaptatives. L'adaptation utilise les dix dernières parties du même mode pour X01 et Challenge ; les autres modes utilisent un profil de départ. Interface : accueil, catégories et navigation masquée en jeu. Compilation Android à vérifier localement. Gradle Wrapper à récupérer du projet existant.

## Captures d’écran — V1.4.2

| Accueil | Modes de jeu |
| :---: | :---: |
| <img src="screenshots/01-accueil.png" width="350" alt="Accueil de Darts Club"> | <img src="screenshots/02-modes.png" width="350" alt="Modes de jeu"> |

| Partie de 501 | Statistiques individuelles |
| :---: | :---: |
| <img src="screenshots/03-501.png" width="350" alt="501 et suggestion de finition"> | <img src="screenshots/04-statistiques.png" width="350" alt="Ratios de victoire"> |
