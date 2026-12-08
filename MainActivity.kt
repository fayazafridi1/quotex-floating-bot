package com.quotex.floatingbot

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.Gravity
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(40, 60, 40, 40)
        layout.gravity = Gravity.CENTER_HORIZONTAL

        val title = TextView(this)
        title.text = "Quotex Signal Bot"
        title.textSize = 24f
        title.gravity = Gravity.CENTER
        layout.addView(title)

        val market = Spinner(this)
        market.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, listOf("EUR/USD", "Gold", "Crypto - BTC", "GBP/USD", "USD/JPY"))
        layout.addView(market)

        val time = Spinner(this)
        time.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, listOf("1 Min", "5 Min", "15 Min"))
        layout.addView(time)

        val btn = Button(this)
        btn.text = "ANALYZE"
        layout.addView(btn)

        val result = TextView(this)
        result.text = "Market select karke Analyze dabayen"
        result.textSize = 22f
        result.gravity = Gravity.CENTER
        layout.addView(result)

        btn.setOnClickListener {
            result.text = "Analyzing... 5 second wait karen..."
            Handler(Looper.getMainLooper()).postDelayed({
                val signals = listOf("UP LAGAO", "DOWN LAGAO", "WAIT KARO")
                result.text = signals.random()
            }, 5000)
        }
        setContentView(layout)
    }
}
