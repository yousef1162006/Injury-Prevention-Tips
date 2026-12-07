package com.example.injurypreventiontips.tips

import com.example.injurypreventiontips.strategy.PreventionStrategy

class ProperEquipment(private val sport: String) : PreventionStrategy {
    override fun apply(): String {
        return "🛡️ Equipment Check for $sport: Check shoes, braces, helmet, and surface"
    }

    override fun warmupRequired(): Boolean {
        TODO("Not yet implemented")
    }
}