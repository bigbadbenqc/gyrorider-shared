package com.unihorn.shared

/**
 * Traduction FR / EN : la table de l'app d'abord, puis les textes communs, sinon le français.
 */
object Translation {
    fun tr(fr: String, english: Map<String, String>, enabled: Boolean): String =
        if (!enabled) fr else english[fr] ?: CommonTexts.en[fr] ?: fr
}
