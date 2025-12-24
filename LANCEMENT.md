# Instructions pour lancer l'application

## Méthode 1: Avec Android Studio (Recommandé)

1. **Ouvrir le projet**
   - Lancer Android Studio
   - File → Open
   - Sélectionner le dossier `TP10H`

2. **Synchroniser le projet**
   - Android Studio va automatiquement synchroniser Gradle
   - Attendre la fin de la synchronisation

3. **Configurer l'émulateur**
   - Tools → Device Manager
   - Créer ou sélectionner un appareil virtuel
   - API Level 24 minimum

4. **Lancer l'application**
   - Cliquer sur le bouton "Run" (▶️)
   - Ou utiliser Shift+F10
   - Sélectionner l'appareil/émulateur

5. **Tester l'application**
   - L'application se lancera automatiquement
   - Vous pouvez prendre des captures d'écran

## Méthode 2: Ligne de commande

```powershell
# Se placer dans le dossier du projet
cd c:\Users\PC\Desktop\5eme_annee\Architecture\TP10\TP10H

# Compiler l'APK
.\gradlew.bat assembleDebug

# L'APK sera dans: app\build\outputs\apk\debug\app-debug.apk
```

## Prendre des captures d'écran

### Depuis l'émulateur Android
1. Lancer l'application
2. Cliquer sur l'icône 📷 dans la barre d'outils de l'émulateur
3. Ou utiliser Ctrl+S

### Depuis Android Studio
1. View → Tool Windows → Logcat
2. Cliquer sur l'icône 📷 "Screen Capture"
3. Sauvegarder l'image

## Vérifier que le serveur backend est actif

L'application nécessite que le serveur REST soit en cours d'exécution:
- URL: http://localhost:8082/banque/comptes
- Vérifier dans un navigateur ou avec Postman

## Résolution des problèmes

### Si Gradle ne fonctionne pas:
```powershell
# Supprimer le dossier .gradle
Remove-Item -Recurse -Force .gradle

# Re-synchroniser
.\gradlew.bat clean build
```

### Si l'application ne trouve pas le serveur:
- Vérifier que le serveur backend tourne sur le port 8082
- Pour l'émulateur Android: utiliser 10.0.2.2 au lieu de localhost
- L'URL est déjà configurée dans ApiClient.java

## Prêt à utiliser!
Le projet est maintenant complet et prêt à être lancé dans Android Studio.
