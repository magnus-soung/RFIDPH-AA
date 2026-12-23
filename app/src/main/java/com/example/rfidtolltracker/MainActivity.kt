package com.example.rfidtolltracker

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var statusText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(48, 48, 48, 48)
        }

        statusText = TextView(this).apply { textSize = 18f }

        val amountInput = EditText(this).apply {
            hint = "Enter amount (e.g. 500)"
            inputType = android.text.InputType.TYPE_CLASS_NUMBER or android.text.InputType.TYPE_NUMBER_FLAG_DECIMAL
        }

        val btnSetAutosweep = Button(this).apply {
            text = "Set Autosweep Balance"
            setOnClickListener {
                val value = amountInput.text.toString().toFloatOrNull()
                if (value != null) {
                    TollStorage.setExactBalance(this@MainActivity, "Autosweep", value)
                    refreshUI()
                    Toast.makeText(this@MainActivity, "Autosweep updated", Toast.LENGTH_SHORT).show()
                }
            }
        }

        val btnSetEasydrive = Button(this).apply {
            text = "Set Easydrive Balance"
            setOnClickListener {
                val value = amountInput.text.toString().toFloatOrNull()
                if (value != null) {
                    TollStorage.setExactBalance(this@MainActivity, "Easydrive", value)
                    refreshUI()
                    Toast.makeText(this@MainActivity, "Easydrive updated", Toast.LENGTH_SHORT).show()
                }
            }
        }

        layout.addView(statusText)
        layout.addView(amountInput)
        layout.addView(btnSetAutosweep)
        layout.addView(btnSetEasydrive)
        setContentView(layout)

        refreshUI()
    }

    private fun refreshUI() {
        val auto = TollStorage.getAutosweepBalance(this)
        val easy = TollStorage.getEasydriveBalance(this)
        val log = TollStorage.getLastLog(this)
        statusText.text = "Autosweep: ₱%.2f\nEasydrive: ₱%.2f\n\n$log\n".format(auto, easy)
    }
}

