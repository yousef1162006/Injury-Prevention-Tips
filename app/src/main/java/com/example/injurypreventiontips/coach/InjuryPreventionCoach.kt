// ============================================================
// PACKAGE: com.injuryprevention.coach
// CLASS TYPE: Class
// FILE NAME: InjuryPreventionCoach.kt
// ============================================================
package com.injuryprevention.coach

import com.example.injurypreventiontips.core.ActivityType
import com.example.injurypreventiontips.strategy.PreventionStrategy


class InjuryPreventionCoach(private val athleteName: String) {

    private val preventionList = mutableListOf<PreventionStrategy>()
    private val injuryHistory = mutableMapOf<String, Int>()

    fun addPrevention(prevention: PreventionStrategy): InjuryPreventionCoach = apply {
        preventionList.add(prevention)
    }

    fun recordInjury(bodyPart: String) {
        val count = injuryHistory.getOrDefault(bodyPart, 0) + 1
        injuryHistory[bodyPart] = count
        println("📌 Injury recorded in $bodyPart. Total: $count")
    }

    fun getMostVulnerablePart(): String? {
        return injuryHistory.maxByOrNull { it.value }?.key
    }

    fun runSmartCheck(): String {
        val vulnerable = getMostVulnerablePart()
        return if (vulnerable != null) {
            "🧠 Smart Analysis: You've injured your $vulnerable before. Focus prevention there!"
        } else {
            "🧠 Smart Analysis: No previous injuries. Keep the classic rules strong"
        }
    }

    fun generateFullPlan(): String {
        val sb = StringBuilder()
        sb.appendLine("\n========== 🛡️ INJURY PREVENTION PLAN for $athleteName ==========")
        sb.appendLine("📋 Total tips: ${preventionList.size}\n")

        preventionList.forEachIndexed { index, tip ->
            sb.appendLine("${index + 1}. ${tip.apply()}\n")
        }

        sb.appendLine("🧠 ${runSmartCheck()}")
        sb.appendLine("=============================================================")
        return sb.toString()
    }

    fun twoMinuteBrainCheck(activity: ActivityType): String {
        return when (activity) {
            ActivityType.RUNNING -> "🏃 Ask yourself: Is the ground soft? Are your shoes worn out? 2 minutes saves knees"
            ActivityType.WEIGHTLIFTING -> "🏋️ Is your spine neutral? Are collars tight? Don't rush reps"
            ActivityType.SWIMMING -> "🏊 Is your rotator cuff healthy? Breathing rhythm steady? Warm up properly"
            ActivityType.CYCLING -> "🚲 Saddle height correct? Knee over pedal? Helmet on?"
            ActivityType.YOGA -> "🧘 No wrist pain? Don't force flexibility. Progress gradually"
            ActivityType.GENERAL -> "🧠 Sharp pain = STOP immediately. Dull ache = ADJUST posture"
        }
    }
}