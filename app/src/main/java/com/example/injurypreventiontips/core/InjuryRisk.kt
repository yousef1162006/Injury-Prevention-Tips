package com.example.injurypreventiontips.core

data class InjuryRisk(
    val bodyPart: String,      // جزء الجسم المصاب
    val riskLevel: RiskLevel,  // مستوى الخطورة
    val preventionTip: String  // نصيحة الوقاية
)