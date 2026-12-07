package com.example.injurypreventiontips.recommendation

object CrossTrainingRecommendation {
    fun get(mainSport: String): String {
        return when (mainSport.lowercase()) {
            "running" -> "🔄 Add swimming or cycling to unload joints"
            "weightlifting" -> "🔄 Add yoga or pilates for flexibility and core strength"
            "swimming" -> "🔄 Add resistance band exercises for rotator cuff stability"
            "cycling" -> "🔄 Add core and back strengthening exercises"
            "yoga" -> "🔄 Add light resistance training for muscular balance"
            else -> "🔄 Change movement pattern twice a week for muscular balance"
        }
    }
}