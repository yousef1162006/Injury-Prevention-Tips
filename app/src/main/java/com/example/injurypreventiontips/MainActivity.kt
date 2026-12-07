package com.example.injurypreventiontips

import android.os.Bundle
import android.view.View
import android.view.animation.AnimationUtils
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import com.example.injurypreventiontips.recommendation.CrossTrainingRecommendation
import com.example.injurypreventiontips.tips.DynamicWarmup
import com.example.injurypreventiontips.tips.ProperEquipment
import com.example.injurypreventiontips.tips.RecoverySleep
import com.injuryprevention.coach.InjuryPreventionCoach
import com.injuryprevention.tips.*

class MainActivity : AppCompatActivity() {

    private lateinit var tvResult: TextView
    private lateinit var tvHeader: TextView
    private lateinit var btnGeneratePlan: Button
    private lateinit var btnBrainCheck: Button
    private lateinit var btnPosture: Button
    private lateinit var btnBreathing: Button
    private lateinit var resultCard: CardView
    private lateinit var languageSpinner: Spinner

    private var currentLanguage = "ar"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize views
        tvResult = findViewById(R.id.tvResult)
        tvHeader = findViewById(R.id.tvHeaderTitle)
        btnGeneratePlan = findViewById(R.id.btnGeneratePlan)
        btnBrainCheck = findViewById(R.id.btnBrainCheck)
        btnPosture = findViewById(R.id.btnPosture)
        btnBreathing = findViewById(R.id.btnBreathing)
        resultCard = findViewById(R.id.resultCard)
        languageSpinner = findViewById(R.id.languageSpinner)

        val fadeIn = AnimationUtils.loadAnimation(this, R.anim.fade_in)

        // ===== Setup Language Spinner =====
        setupLanguageSpinner()

        // ===== Main Buttons =====
        btnGeneratePlan.setOnClickListener {
            generatePlan()
            resultCard.startAnimation(fadeIn)
        }
        btnBrainCheck.setOnClickListener {
            brainCheck()
            resultCard.startAnimation(fadeIn)
        }
        btnPosture.setOnClickListener {
            checkPosture()
            resultCard.startAnimation(fadeIn)
        }
        btnBreathing.setOnClickListener {
            breathingTechnique()
            resultCard.startAnimation(fadeIn)
        }
    }

    // ===== Setup Language Spinner =====
    private fun setupLanguageSpinner() {
        val languages = arrayOf("🇸🇦 العربية", "🇬🇧 English", "🇫🇷 Français", "🇪🇸 Español", "🇩🇪 Deutsch")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, languages)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        languageSpinner.adapter = adapter

        // Set default selection (Arabic)
        languageSpinner.setSelection(0)

        languageSpinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>, view: View?, position: Int, id: Long) {
                currentLanguage = when (position) {
                    0 -> "ar"
                    1 -> "en"
                    2 -> "fr"
                    3 -> "es"
                    4 -> "de"
                    else -> "ar"
                }
                updateUI()
                tvResult.text = getTranslatedWelcome()
            }

            override fun onNothingSelected(parent: AdapterView<*>) {}
        }
    }

    private fun getTranslatedWelcome(): String {
        return when (currentLanguage) {
            "ar" -> "👋 مرحباً!\n\nاضغط على أي زر لعرض النتيجة"
            "fr" -> "👋 Bienvenue!\n\nAppuyez sur un bouton"
            "es" -> "👋 ¡Bienvenido!\n\nPresiona cualquier botón"
            "de" -> "👋 Willkommen!\n\nDrücke einen Button"
            else -> "👋 Welcome!\n\nPress any button to view results"
        }
    }

    // ===== Update UI =====
    private fun updateUI() {
        when (currentLanguage) {
            "ar" -> {
                tvHeader.text = "🛡️ نظام الوقاية من الإصابات"
                btnGeneratePlan.text = "📋 خطة وقائية كاملة"
                btnBrainCheck.text = "🧠 فحص الدقيقتين"
                btnPosture.text = "🧘 فحص الوضعية"
                btnBreathing.text = "🌬️ تقنية التنفس"
            }
            "en" -> {
                tvHeader.text = "🛡️ Injury Prevention System"
                btnGeneratePlan.text = "📋 Generate Full Plan"
                btnBrainCheck.text = "🧠 2-Minute Brain Check"
                btnPosture.text = "🧘 Posture Audit"
                btnBreathing.text = "🌬️ Breathing Technique"
            }
            "fr" -> {
                tvHeader.text = "🛡️ Système de Prévention"
                btnGeneratePlan.text = "📋 Plan Complet"
                btnBrainCheck.text = "🧠 Vérification 2 min"
                btnPosture.text = "🧘 Audit de Posture"
                btnBreathing.text = "🌬️ Technique de Respiration"
            }
            "es" -> {
                tvHeader.text = "🛡️ Sistema de Prevención"
                btnGeneratePlan.text = "📋 Plan Completo"
                btnBrainCheck.text = "🧠 Control 2 min"
                btnPosture.text = "🧘 Auditoría de Postura"
                btnBreathing.text = "🌬️ Técnica de Respiración"
            }
            "de" -> {
                tvHeader.text = "🛡️ Verletzungspräventionssystem"
                btnGeneratePlan.text = "📋 Vollständigen Plan"
                btnBrainCheck.text = "🧠 2-Minuten Check"
                btnPosture.text = "🧘 Haltungsanalyse"
                btnBreathing.text = "🌬️ Atemtechnik"
            }
        }
    }

    // ===== Core Functions =====
    private fun generatePlan() {
        val coach = InjuryPreventionCoach("أحمد")
        coach.addPrevention(DynamicWarmup())
        coach.addPrevention(ProperEquipment("الجري"))
        coach.addPrevention(LoadManagement(8))
        coach.addPrevention(RecoverySleep(7))
        coach.recordInjury("الركبة اليسرى")
        coach.recordInjury("الركبة اليسرى")
        tvResult.text = getTranslatedPlan()
    }

    private fun brainCheck() {
        tvResult.text = getTranslatedBrainCheck()
    }

    private fun checkPosture() {
        tvResult.text = getTranslatedPosture()
    }

    private fun breathingTechnique() {
        val result = """
            🌬️ ${getTranslatedBreathingTitle()}:
            
            ${getTranslatedBreathing()}
            
            🎯 ${getTranslatedWisdom()}
        """.trimIndent()
        tvResult.text = result
    }

    // ===== Translation Helpers =====
    private fun getTranslatedWisdom(): String {
        return when (currentLanguage) {
            "ar" -> "العقل السليم في الجسم السليم\nتمرن بذكاء، كن آمناً 💪"
            "fr" -> "Un esprit sain dans un corps sain\nEntraînez-vous intelligemment 💪"
            "es" -> "Mente sana en cuerpo sano\nEntrena inteligentemente 💪"
            "de" -> "Ein gesunder Geist in einem gesunden Körper\nTrainiere klug 💪"
            else -> "A healthy mind in a healthy body\nTrain smart, stay safe 💪"
        }
    }

    private fun getTranslatedBreathingTitle(): String {
        return when (currentLanguage) {
            "ar" -> "تقنية التنفس"
            "fr" -> "Technique de Respiration"
            "es" -> "Técnica de Respiración"
            "de" -> "Atemtechnik"
            else -> "Breathing Technique"
        }
    }

    private fun getTranslatedBreathing(): String {
        return when (currentLanguage) {
            "ar" -> "شهيق 4 ثواني → زفير 8 ثواني\nكرر 5 مرات قبل التمرين لتخفيف التوتر"
            "fr" -> "Inspirez 4 sec → Expirez 8 sec\nRépétez 5x avant l'exercice"
            "es" -> "Inhalar 4 seg → Exhalar 8 seg\nRepetir 5x antes del ejercicio"
            "de" -> "Einatmen 4 Sek → Ausatmen 8 Sek\n5x vor dem Training wiederholen"
            else -> "Inhale 4 sec → Exhale 8 sec\nRepeat 5x before exercise"
        }
    }

    private fun getTranslatedPlan(): String {
        return when (currentLanguage) {
            "ar" -> """
                ========== 🛡️ خطة الوقاية للرياضي أحمد ==========
                📋 عدد النصائح: 4

                1. 🔥 الإحماء الديناميكي: حركات الرجلين، دوران الذراعين، لف الجذع، دوران الكاحل
                2. 🛡️ فحص المعدات للجري: تأكد من الحذاء، الواقيات، الخوذة، والأرضية
                3. 📈 زود الحمل التدريبي بحد أقصى 8% في الأسبوع (قاعدة الـ 10%)
                4. 😴 نمت 7 ساعات ✅ راحة كافية - استمر 👍

                🧠 تحليل ذكي: أصبت في الركبة اليسرى قبل كده. ركز الوقاية هناك!
                =============================================================
            """.trimIndent()
            "fr" -> """
                ========== 🛡️ PLAN DE PRÉVENTION pour Ahmed ==========
                📋 Total conseils: 4

                1. 🔥 Échauffement dynamique: Balancements de jambes, cercles de bras
                2. 🛡️ Vérification équipement pour Course: Chaussures, casque
                3. 📈 Augmentez la charge max 8% par semaine (Règle des 10%)
                4. 😴 7 heures de sommeil ✅ Bonne récupération

                🧠 Analyse: Vous vous êtes blessé au genou gauche. Concentrez-vous!
                =============================================================
            """.trimIndent()
            "es" -> """
                ========== 🛡️ PLAN DE PREVENCIÓN para Ahmed ==========
                📋 Total consejos: 4

                1. 🔥 Calentamiento dinámico: Balanceos de piernas, círculos de brazos
                2. 🛡️ Verificación equipo para Correr: Zapatos, casco
                3. 📈 Aumente carga max 8% por semana (Regla del 10%)
                4. 😴 7 horas de sueño ✅ Buena recuperación

                🧠 Análisis: Lesión en rodilla izquierda. ¡Concéntrate!
                =============================================================
            """.trimIndent()
            "de" -> """
                ========== 🛡️ VERLETZUNGSPRÄVENTION für Ahmed ==========
                📋 Total Tipps: 4

                1. 🔥 Dynamisches Aufwärmen: Beinschwünge, Armkreise
                2. 🛡️ Ausrüstungsprüfung für Laufen: Schuhe, Helm
                3. 📈 Erhöhe Last max 8% pro Woche (10% Regel)
                4. 😴 7 Stunden Schlaf ✅ Gute Erholung

                🧠 Analyse: Verletzung am linken Knie. Fokus darauf!
                =============================================================
            """.trimIndent()
            else -> """
                ========== 🛡️ INJURY PREVENTION PLAN for Ahmed ==========
                📋 Total tips: 4

                1. 🔥 Dynamic Warmup: Leg swings, arm circles, trunk twists, ankle rotations
                2. 🛡️ Equipment Check for Running: Check shoes, braces, helmet, and surface
                3. 📈 Increase training load by max 8% per week (10% Rule)
                4. 😴 Slept 7 hours ✅ Good recovery - Keep it up!

                🧠 Smart Analysis: You've injured your Left Knee before. Focus prevention there!
                =============================================================
            """.trimIndent()
        }
    }

    private fun getTranslatedBrainCheck(): String {
        return when (currentLanguage) {
            "ar" -> """
                🧠 فحص الدقيقتين:
                
                اسأل نفسك:
                • الأرضية ناعمة؟
                • الحذاء مش مهترئ؟
                • وضعيتك صحيحة؟
                
                دقيقتين تنقذ ركبتك 🏃
            """.trimIndent()
            "fr" -> """
                🧠 Vérification 2 min:
                
                Demandez-vous:
                • Le sol est-il mou?
                • Vos chaussures sont-elles usées?
                • Votre posture est-elle correcte?
                
                2 minutes sauvent vos genoux 🏃
            """.trimIndent()
            "es" -> """
                🧠 Control 2 min:
                
                Pregúntate:
                • ¿El suelo es blando?
                • ¿Tus zapatos están gastados?
                • ¿Tu postura es correcta?
                
                2 minutos salvan tus rodillas 🏃
            """.trimIndent()
            "de" -> """
                🧠 2-Minuten Check:
                
                Frag dich:
                • Ist der Boden weich?
                • Sind deine Schuhe abgenutzt?
                • Ist deine Haltung korrekt?
                
                2 Minuten retten deine Knie 🏃
            """.trimIndent()
            else -> """
                🧠 2-MINUTE BRAIN CHECK:
                
                Ask yourself:
                • Is the ground soft?
                • Are your shoes worn out?
                • Is your posture correct?
                
                2 minutes saves your knees 🏃
            """.trimIndent()
        }
    }

    private fun getTranslatedPosture(): String {
        return when (currentLanguage) {
            "ar" -> """
                🧘 فحص الوضعية:
                
                ✅ الكتفين مستويين
                ❌ الحوض غير مستوي
                ✅ العمود الفقري محايد
                
                ⚠️ النتيجة: عدم توازن في الوضعية
                
                🔄 التوصية: ${CrossTrainingRecommendation.get("running")}
            """.trimIndent()
            "fr" -> """
                🧘 Audit de Posture:
                
                ✅ Épaules nivelées
                ❌ Hanches déséquilibrées
                ✅ Colonne neutre
                
                ⚠️ Résultat: Déséquilibre postural
                
                🔄 Recommandation: ${CrossTrainingRecommendation.get("running")}
            """.trimIndent()
            "es" -> """
                🧘 Auditoría de Postura:
                
                ✅ Hombros nivelados
                ❌ Caderas desequilibradas
                ✅ Columna neutral
                
                ⚠️ Resultado: Desequilibrio postural
                
                🔄 Recomendación: ${CrossTrainingRecommendation.get("running")}
            """.trimIndent()
            "de" -> """
                🧘 Haltungsanalyse:
                
                ✅ Schultern ausgerichtet
                ❌ Hüften unausgeglichen
                ✅ Wirbelsäule neutral
                
                ⚠️ Ergebnis: Haltungsungleichgewicht
                
                🔄 Empfehlung: ${CrossTrainingRecommendation.get("running")}
            """.trimIndent()
            else -> """
                🧘 POSTURE AUDIT:
                
                ✅ Shoulders Level
                ❌ Hips Imbalanced
                ✅ Spine Neutral
                
                ⚠️ Result: Posture imbalance detected
                
                🔄 Recommendation: ${CrossTrainingRecommendation.get("running")}
            """.trimIndent()
        }
    }
}