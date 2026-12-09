package com.unihorn.shared

import android.content.Context
import android.os.PowerManager

/**
 * Mode économie de batterie.
 *
 * Actif si l'utilisateur l'a choisi dans l'app, ou si Android est déjà en économie d'énergie.
 * Chaque app décide quoi ralentir (par ex. la fréquence du GPS).
 */
object BatterySaver {
    fun isActive(context: Context, userChoice: Boolean): Boolean {
        if (userChoice) return true
        val power = context.getSystemService(Context.POWER_SERVICE) as? PowerManager
        return power?.isPowerSaveMode == true
    }
}
