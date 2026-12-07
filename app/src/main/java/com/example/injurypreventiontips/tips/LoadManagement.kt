package com.injuryprevention.tips

import com.example.injurypreventiontips.strategy.PreventionStrategy

class LoadManagement(private val weeklyIncreasePercent: Int) : PreventionStrategy {

    init {
        require(weeklyIncreasePercent <= 10) {
            "⚠️ 10% rule violated! Risk of overtraining"
        }
    }

    override fun apply(): String {
        return "📈 Increase training load by max $weeklyIncreasePercent% per week (10% Rule)"
    }

    override fun warmupRequired(): Boolean {
        TODO("Not yet implemented")
    }
}