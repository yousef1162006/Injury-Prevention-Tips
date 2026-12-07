package com.example.injurypreventiontips.coach

data class PostureAudit(
    val shouldersLevel: Boolean,
    val hipsLevel: Boolean,
    val spineNeutral: Boolean
) {
    fun isBalanced(): Boolean = shouldersLevel && hipsLevel && spineNeutral

    fun advice(): String {
        return if (isBalanced()) {
            "✅ Posture balanced. Injury risk lower"
        } else {
            "⚠️ Posture imbalance detected. Correct before loading"
        }
    }
}