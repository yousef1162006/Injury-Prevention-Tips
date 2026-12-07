package com.example.injurypreventiontips.tips

import com.example.injurypreventiontips.strategy.PreventionStrategy


class DynamicWarmup : PreventionStrategy {
    override fun apply(): String {
        return "🔥 Dynamic Warmup: Leg swings, arm circles, trunk twists, ankle rotations"
    }

    override fun warmupRequired(): Boolean {
        TODO("Not yet implemented")
    }
}

