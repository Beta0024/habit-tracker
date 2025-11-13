package com.example.habit_track


import android.animation.ObjectAnimator
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var tvHabitName: TextView
    private lateinit var tvStreak: TextView
    private lateinit var tvQuote: TextView
    private lateinit var progressRing: ProgressBar
    private lateinit var btnComplete: Button

    private lateinit var prefs: SharedPreferences

    private var streak = 0
    private var todayCompleted = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        prefs = getSharedPreferences("HabitData", MODE_PRIVATE)

        // Load saved data
        streak = prefs.getInt("streak", 0)
        todayCompleted = prefs.getBoolean("today_done", false)

        tvHabitName = findViewById(R.id.tvHabitName)
        tvStreak = findViewById(R.id.tvStreak)
        tvQuote = findViewById(R.id.tvQuote)
        progressRing = findViewById(R.id.progressRing)
        btnComplete = findViewById(R.id.btnComplete)

        updateUI()

        btnComplete.setOnClickListener {
            if (!todayCompleted) {
                todayCompleted = true
                streak++
                animateRing()
                updateQuote()
                saveData()
                updateUI()
            }
        }
    }

    private fun updateUI() {
        tvStreak.text = "Streak: $streak days"
        btnComplete.text = if (todayCompleted) "Completed Today" else "Mark as Completed Today"
        progressRing.progress = if (todayCompleted) 100 else 0
    }

    private fun animateRing() {
        val anim = ObjectAnimator.ofInt(progressRing, "progress", 0, 100)
        anim.duration = 800
        anim.start()
    }

    private fun updateQuote() {
        val quotes = listOf(
            "Stay consistent.",
            "One more day stronger.",
            "Small wins build big results.",
            "Your discipline defines you.",
            "Progress, not perfection."
        )
        tvQuote.text = quotes.random()
    }

    private fun saveData() {
        prefs.edit().apply {
            putInt("streak", streak)
            putBoolean("today_done", todayCompleted)
            apply()
        }
    }
}
