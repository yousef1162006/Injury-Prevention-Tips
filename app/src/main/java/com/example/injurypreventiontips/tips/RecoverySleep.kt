package com.example.injurypreventiontips.tips

import com.example.injurypreventiontips.strategy.PreventionStrategy

class RecoverySleep(private val hours: Int) : PreventionStrategy {
    override fun apply(): String {
        return "😴 Slept $hours hours" + if (hours >= 7) {
            " ✅ Good recovery - Keep it up! 👍"
        } else {
            " ⚠️ Fatigue injury risk - Sleep more 😴"
        }
    }

    override fun warmupRequired(): Boolean {
        TODO("Not yet implemented")
    }
}