package com.unihorn.shared

/**
 * Traduction FR / EN : la clé est le texte français, la valeur est la traduction anglaise.
 * Chaque app garde sa propre table ; ce module fournit seulement le mécanisme.
 */
object Translation {
    fun tr(fr: String, english: Map<String, String>, enabled: Boolean): String =
        if (!enabled) fr else english[fr] ?: fr
}
