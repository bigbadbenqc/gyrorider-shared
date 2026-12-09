package com.unihorn.shared

import android.content.Context
import org.json.JSONObject

/**
 * Sauvegarde et restauration des réglages dans un fichier JSON.
 *
 * Chaque fichier de préférences (par ex. "speed") devient un objet JSON du même nom.
 * Le fichier porte un champ "format" pour vérifier qu'il vient bien de GyroRider.
 */
object SettingsBackup {
    private const val FORMAT = "gyrorider-settings-v1"

    /** Renvoie le contenu JSON des fichiers de préférences demandés. */
    fun exportJson(context: Context, names: List<String>): String {
        val root = JSONObject()
        root.put("format", FORMAT)
        names.forEach { name ->
            val obj = JSONObject()
            context.getSharedPreferences(name, Context.MODE_PRIVATE).all.forEach { (key, value) ->
                when (value) {
                    is Boolean, is Int, is Long, is Float, is String -> obj.put(key, value)
                    else -> Unit // Ensembles de texte : non gérés.
                }
            }
            root.put(name, obj)
        }
        return root.toString(2)
    }

    /**
     * Restaure les réglages. Lève une exception si le fichier n'est pas une sauvegarde GyroRider.
     * Renvoie le nombre de réglages restaurés.
     */
    fun importJson(context: Context, json: String, names: List<String>): Int {
        val root = JSONObject(json)
        require(root.optString("format") == FORMAT) { "Fichier de réglages inconnu" }
        var count = 0
        names.forEach { name ->
            val obj = root.optJSONObject(name) ?: return@forEach
            val editor = context.getSharedPreferences(name, Context.MODE_PRIVATE).edit()
            obj.keys().forEach { key ->
                when (val value = obj.get(key)) {
                    is Boolean -> editor.putBoolean(key, value)
                    is Int -> editor.putInt(key, value)
                    is Long -> editor.putLong(key, value)
                    is Double -> editor.putFloat(key, value.toFloat())
                    is String -> editor.putString(key, value)
                    else -> return@forEach
                }
                count++
            }
            editor.apply()
        }
        return count
    }
}
