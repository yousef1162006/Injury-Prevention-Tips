package com.example.injurypreventiontips.strategy

interface PreventionStrategy {

    // تطبيق النصيحة
    fun apply(): String

    // هل يحتاج إحماء؟
    fun warmupRequired(): Boolean
}