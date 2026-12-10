package com.owner.tapee

import android.app.Activity
import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.Switch
import android.widget.TextView

class SettingsActivity : Activity() {
    private val preferences by lazy { getSharedPreferences("tapee_settings", MODE_PRIVATE) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = Color.rgb(8, 8, 8)
        window.navigationBarColor = Color.rgb(8, 8, 8)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(22), dp(18), dp(22), dp(24))
            setBackgroundColor(Color.rgb(12, 12, 13))
        }
        root.addView(TextView(this).apply {
            text = "SETTINGS"
            textSize = 20f
            setTextColor(Color.WHITE)
            typeface = android.graphics.Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER_VERTICAL
            setPadding(0, 0, 0, dp(18))
        })
        root.addView(TextView(this).apply {
            text = "CAMERA"
            textSize = 12f
            setTextColor(Color.rgb(190, 170, 130))
            typeface = android.graphics.Typeface.DEFAULT_BOLD
            setPadding(0, dp(10), 0, dp(8))
        })
        addSwitch(root, "Continuous autofocus", "Keep the subject in focus.", "auto_focus", true)
        addSwitch(root, "Show date stamp", "Display a date on the camera preview.", "show_date_stamp", false)
        root.addView(TextView(this).apply {
            text = "OpenTape is being rebuilt as a native Kotlin camera app. Additional camera and media controls will return as their new implementations are completed."
            textSize = 13f
            setTextColor(Color.LTGRAY)
            setPadding(0, dp(24), 0, dp(16))
        })
        root.addView(TextView(this).apply {
            text = "DONE"
            textSize = 13f
            gravity = Gravity.CENTER
            setTextColor(Color.BLACK)
            setBackgroundColor(Color.rgb(232, 216, 181))
            setPadding(dp(18), dp(12), dp(18), dp(12))
            setOnClickListener { finish() }
        }, LinearLayout.LayoutParams(-1, -2))
        setContentView(root)
    }

    private fun addSwitch(
        parent: LinearLayout,
        title: String,
        summary: String,
        key: String,
        defaultValue: Boolean
    ) {
        val row = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(0, dp(10), 0, dp(10))
        }
        row.addView(Switch(this).apply {
            text = title
            textSize = 15f
            setTextColor(Color.WHITE)
            isChecked = preferences.getBoolean(key, defaultValue)
            setOnCheckedChangeListener { _, checked ->
                preferences.edit().putBoolean(key, checked).apply()
            }
        })
        row.addView(TextView(this).apply {
            text = summary
            textSize = 12f
            setTextColor(Color.LTGRAY)
            setPadding(0, dp(3), 0, 0)
        })
        parent.addView(row, LinearLayout.LayoutParams(-1, -2))
    }

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()
}
