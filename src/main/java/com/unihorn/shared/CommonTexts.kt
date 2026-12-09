package com.unihorn.shared

/**
 * Textes communs à Horn et Speed (FR -> EN).
 * Les textes propres à une app restent dans sa table ; en cas de conflit, la table de l'app gagne.
 */
object CommonTexts {
    val en: Map<String, String> = mapOf(
        "Réglages" to "Settings",
        "Apparence" to "Appearance",
        "Fond, couleurs, transparence" to "Background, colours, transparency",
        "Version et aide" to "Version and help",
        "Garder l'écran allumé" to "Keep screen on",
        "Annuler" to "Cancel",
        "Thème" to "Theme",
        "Sombre" to "Dark",
        "Clair" to "Light",
        "Version" to "Version",
        "Aide" to "Help",
        "Économie de batterie" to "Battery saver",
        "Sauvegarde" to "Backup",
        "Enregistre tes réglages dans un fichier, pour les retrouver après une réinstallation ou sur un autre téléphone." to "Save your settings to a file, to get them back after a reinstall or on another phone.",
        "Exporter les réglages" to "Export settings",
        "Importer les réglages" to "Import settings",
        "Réglages exportés." to "Settings exported.",
        "Export impossible." to "Export failed.",
        "Réglages importés." to "Settings imported.",
        "Fichier de réglages invalide." to "Invalid settings file.",
        "Infos" to "About",
        "Ajouter une image" to "Add a picture",
        "Introduction au démarrage" to "Startup intro",
    )
}
