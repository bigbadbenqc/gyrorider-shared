# GyroRider Shared

Module Android commun aux applications GyroRider Horn et GyroRider Speed.

Il est inclus comme sous-module dans `native/shared` de chaque application.

## Contenu

- `SettingsBackup` : exporter et importer les réglages dans un fichier JSON.
- `BatterySaver` : savoir si le mode économie de batterie est actif.

## Utilisation dans une application

```
git submodule add https://github.com/bigbadbenqc/gyrorider-shared native/shared
```

Puis dans `settings.gradle.kts` : `include(":shared")`, et dans `app/build.gradle.kts` :
`implementation(project(":shared"))`.
