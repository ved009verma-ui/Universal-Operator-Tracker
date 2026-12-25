
package com.example.operatortracker

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*
import android.app.AlertDialog
import java.text.DecimalFormat

class MainActivity : Activity() {

    private val capital = 200000.0
    private val riskLimit = 1000.0
    private lateinit var status: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val scroll = ScrollView(this)
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 24, 24, 24)
            setBackgroundColor(Color.rgb(18, 23, 35))
        }

        scroll.addView(layout)

        fun heading(text: String, size: Float = 22f) {
            layout.addView(TextView(this).apply {
                this.text = text
                textSize = size
                setTextColor(Color.WHITE)
                setPadding(0, 18, 0, 10)
            })
        }

        fun line(text: String) {
            layout.addView(TextView(this).apply {
                this.text = text
                textSize = 15f
                setTextColor(Color.LTGRAY)
                setPadding(0, 7, 0, 7)
            })
        }

        fun button(text: String, action: () -> Unit) {
            layout.addView(Button(this).apply {
                this.text = text
                setOnClickListener { action() }
            })
        }

        heading("UNIVERSAL OPERATOR TRACKER", 23f)
        line("Smart Intraday Analysis Dashboard")

        heading("ACCOUNT & RISK")
        line("Trading Capital: ₹${capital.toInt()}")
        line("Maximum Risk Per Trade: ₹${riskLimit.toInt()}")
        line("Risk Percentage: 0.5%")

        heading("MARKET WATCH")
        line("NIFTY 50")
        line("BANK NIFTY")
        line("NSE STOCKS")
        line("OPTIONS MARKET")

        heading("LIVE MARKET DATA")
        line("Status: Demo Mode")
        line("Groww API: Not Connected")
        line("Live prices: Not Available")

        heading("OPERATOR ACTIVITY")
        line("Volume Analysis: Waiting for data")
        line("OI Analysis: Waiting for data")
        line("Large Buying: Not Confirmed")
        line("Large Selling: Not Confirmed")

        status = TextView(this).apply {
            text = "STATUS: Demo Mode. No real trades."
            textSize = 16f
            setTextColor(Color.YELLOW)
            setPadding(0, 18, 0, 18)
        }
        layout.addView(status)

        button("SHOW DEMO SIGNAL") {
            status.text =
                "DEMO SIGNAL ONLY\nNo live data connected. No trade recommendation."
        }

        heading("RISK CALCULATOR")

        button("CALCULATE POSITION SIZE") {
            val input = EditText(this).apply {
                hint = "Stop Loss distance in ₹ per share"
                inputType = 8194
            }

            AlertDialog.Builder(this)
                .setTitle("Position Size Calculator")
                .setMessage("Enter stop loss distance")
                .setView(input)
                .setPositiveButton("Calculate") { _, _ ->
                    val distance = input.text.toString().toDoubleOrNull()

                    val result = if (distance != null && distance > 0) {
                        val quantity = (riskLimit / distance).toInt()
                        "Maximum Quantity: $quantity shares\n" +
                        "Planned Risk: ₹${quantity * distance}"
                    } else {
                        "Please enter a valid stop loss."
                    }

                    status.text = result
                }
                .setNegativeButton("Cancel", null)
                .show()
        }

        button("RISK REMINDER") {
            status.text =
                "Do not risk more than ₹1,000 per planned trade."
        }

        heading("NEXT DEVELOPMENT")
        line("1. Groww API Integration")
        line("2. Live Market Price")
        line("3. Volume and OI Analysis")
        line("4. Bull Trap / Bear Trap Detection")
        line("5. Smart Trading Alerts")

        setContentView(scroll)
    }
}
