package com.example.operatortracker

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {
    private val capital = 200000.0
    private val riskLimit = 1000.0
    private lateinit var status: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val scroll = ScrollView(this)
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(22, 26, 22, 26)
            setBackgroundColor(Color.rgb(245, 247, 250))
        }
        scroll.addView(layout)

        fun heading(text: String, size: Float = 22f) {
            layout.addView(TextView(this).apply {
                this.text = text
                textSize = size
                setTextColor(Color.rgb(25, 40, 60))
                setPadding(0, 12, 0, 10)
            })
        }
        fun line(text: String) {
            layout.addView(TextView(this).apply {
                this.text = text
                textSize = 16f
                setTextColor(Color.DKGRAY)
                setPadding(0, 5, 0, 5)
            })
        }
        fun button(text: String, action: () -> Unit) {
            layout.addView(Button(this).apply {
                this.text = text
                setOnClickListener { action() }
            })
        }

        heading("UNIVERSAL OPERATOR TRACKER", 21f)
        line("Lite • Android 10 compatible starter")
        heading("Account & Risk")
        line("Broker: Groww (API not connected)")
        line("Trading capital: ₹${"%,.0f".format(capital)}")
        line("Maximum planned risk per trade: ₹${"%,.0f".format(riskLimit)}")
        line("Risk limit: 0.5% of capital")
        heading("Market Watch")
        line("NIFTY 50  •  BANK NIFTY  •  Stocks  •  Options")
        line("Live prices: Not connected — demo mode")
        heading("Operator Activity")
        line("Large buying/selling detection requires live exchange data and volume/order-flow feed.")
        status = TextView(this).apply {
            text = "Status: Demo mode. No real orders will be placed."
            textSize = 15f
            setTextColor(Color.rgb(160, 90, 0))
            setPadding(0, 12, 0, 12)
        }
        layout.addView(status)

        button("Show Demo Signal") {
            status.text = "DEMO ONLY: Wait / No trade. Live data is not connected."
        }
        button("Calculate Position Size") {
            val input = EditText(this).apply {
                hint = "Stop-loss distance in ₹ per share"
                inputType = 8194
            }
            val box = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(30, 20, 30, 10)
                addView(input)
            }
            AlertDialog.Builder(this)
                .setTitle("Risk Calculator")
                .setView(box)
                .setPositiveButton("Calculate") { _, _ ->
                    val distance = input.text.toString().toDoubleOrNull()
                    val result = if (distance != null && distance > 0)
                        "Maximum quantity: ${kotlin.math.floor(riskLimit / distance).toInt()} shares"
                    else "Please enter a valid stop-loss distance."
                    status.text = result
                }
                .setNegativeButton("Cancel", null)
                .show()
        }
        button("Risk Reminder") {
            status.text = "Rule: Do not risk more than ₹1,000 on one trade. This is a planning limit, not a guarantee."
        }
        heading("Next integration steps", 18f)
        line("1. Obtain official Groww API access and credentials.")
        line("2. Connect through a secure backend; never store API secrets in the APK.")
        line("3. Add verified live quotes, candles, volume and chart indicators.")
        line("4. Validate signals in paper trading before considering live execution.")
        line("This starter app does not provide verified operator positions or live buy/sell calls.")
        setContentView(scroll)
    }
}
