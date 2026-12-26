package com.example.operatortracker

import android.app.Activity
import android.os.Bundle
import android.widget.*
import android.graphics.Color

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(24, 30, 24, 24)
        layout.setBackgroundColor(Color.WHITE)

        val title = TextView(this)
        title.text = "UNIVERSAL OPERATOR TRACKER"
        title.textSize = 22f
        title.setTextColor(Color.BLACK)
        layout.addView(title)

        val subtitle = TextView(this)
        subtitle.text = "Smart Intraday Analysis"
        subtitle.textSize = 17f
        layout.addView(subtitle)

        val capital = EditText(this)
        capital.hint = "Trading Capital (₹)"
        capital.setText("200000")
        layout.addView(capital)

        val stock = EditText(this)
        stock.hint = "Stock Name"
        layout.addView(stock)

        val button = Button(this)
        button.text = "ANALYZE MARKET"
        layout.addView(button)

        val result = TextView(this)
        result.text = "Market analysis will appear here"
        result.textSize = 16f
        layout.addView(result)

        button.setOnClickListener {
            result.text = "Analysis Demo Only\nLive data API not connected."
        }

        setContentView(layout)
    }
}
