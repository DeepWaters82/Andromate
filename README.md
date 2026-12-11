# Andromate

Suite d’outils modulaires pour Android, en Material You. Chaque module s’active à part
depuis le hub.

| Module | Ce qu’il fait |
|---|---|
| **Une Main +** | Poignées sur les bords de l’écran : gestes (retour, accueil, notifications, capture…) et menu d’outils avec bascules (Wi-Fi, Bluetooth, données, point d’accès, mode avion, Ne pas déranger, son), applications en plein écran ou en fenêtre, zone audio |
| **Caféine** | Garde l’écran allumé, depuis une tuile des réglages rapides |
| **Modes et routines** | Automatismes « si… alors » : Wi-Fi, Bluetooth, charge, niveau de batterie, ouverture d’une appli → volume, sonnerie, Ne pas déranger, luminosité, rotation, torche, son, notification… ; modes activables à la main |
| **Presse-papier** | Historique des copies, accessible depuis le menu d’outils |
| **DeepBluetooth** | Popup à la connexion d’un appareil Bluetooth, avec sa batterie |
| **Raccourcis** | Icônes d’écran d’accueil vers une page précise des paramètres (Batterie, Écran…) |
| **Touche Essential** | Reprogramme la touche Essential des Nothing Phone (3a) et suivants (appui court, long, double) |
| **Compatibilité** | Vérifie ce qui fonctionne sur le téléphone et produit un rapport |

L’interface est en français.

> **Fonctions expérimentales.** Andromate s’appuie sur des réglages et des écrans du système
> qui changent d’un fabricant à l’autre (Nothing, Pixel, Samsung, Motorola…) : selon le
> téléphone, certaines fonctions peuvent mal marcher ou changer d’une version à l’autre.
> La page **Compatibilité** de l’appli indique ce qui fonctionne sur le vôtre.

## Installation

- **F-Droid** (mises à jour automatiques) : Andromate est dans le même dépôt que
  [Still](https://github.com/DeepWaters82/Still). Dans F-Droid, Réglages › Dépôts › **+**,
  coller l’adresse ci-dessous (ou l’ouvrir sur le téléphone), puis chercher Andromate :
  `https://deepwaters82.github.io/Still/repo?fingerprint=BA48D774196C0C67E27DDC17EAAD0447BCB0E9DF7DEE97B56AC3B19058BA8ED1`
- **Obtainium** : ajouter `https://github.com/DeepWaters82/Andromate` ;
- ou télécharger le dernier APK dans les [Releases](https://github.com/DeepWaters82/Andromate/releases).

Android 7 ou plus récent. Play Protect peut avertir à l’installation (appli inconnue qui
demande l’accessibilité) : « Plus de détails » › « Installer quand même ». Pour le service
d’accessibilité et l’accès aux notifications, Android peut demander d’abord : Infos sur
l’appli › ⋮ › **Autoriser les paramètres restreints**.

**Signature** : depuis la 0.9.1, les APK sont signés avec la clé d’Andromate. Empreinte
SHA-256 du certificat : `d2:14:24:b5:2f:6c:40:14:e8:7a:05:54:06:6b:81:54:06:a5:24:72:ab:b0:ce:62:b5:65:37:b3:b3:18:f5:a6`. Les APK de test précédents (signés avec une
clé de débogage, ou d’identifiant `com.aistudio…`) sont des applis à part : les désinstaller.

## Autorisations

Andromate ne se connecte à aucun serveur : il n’a pas l’autorisation Internet.

- **Service d’accessibilité** : poignées et gestes, menu d’outils, bascules par les tuiles du
  volet de réglages (Android interdit aux applis d’activer le Wi-Fi elles-mêmes), fenêtres réduites
  par l’écran Récents, captures d’écran, lecture de la touche Essential. Il ne lit ni ne transmet
  le contenu des applications.
- **Accès aux notifications** : titre et source de la musique en cours dans la zone audio.
- **Localisation** : Android ne donne le nom du réseau Wi-Fi qu’avec elle (routines limitées à un
  réseau). Elle n’est jamais enregistrée.
- **Appareils à proximité** : nom et batterie des appareils Bluetooth.
- **Accès « Ne pas déranger »**, **modifier les paramètres système** : actions des routines.

### Touche Essential (Nothing)

Android ne permet pas à une appli de désactiver Essential Space. Pour qu’Andromate soit seul sur
la touche, lancez une fois depuis un PC (débogage USB activé) :

```
adb shell pm disable-user --user 0 com.nothing.ntessentialrecorder
```

Pour retrouver Essential Space :

```
adb shell pm enable --user 0 com.nothing.ntessentialrecorder
```

## Compiler

JDK 21 et SDK Android (API 36).

```
./gradlew assembleRelease
```

L’APK release est signé avec la clé de l’auteur si `%USERPROFILE%\.android-keys\andromate.properties`
existe (créé par `tools/creer-cle.ps1`) ; sinon il n’est pas signé.

## Licence

[GPL-3.0](LICENSE)
