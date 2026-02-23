package com.example.tiptimetask

import android.os.Bundle
import android.os.PersistableBundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.tiptimetask.databinding.ActivityMainBinding
import com.google.android.material.snackbar.BaseTransientBottomBar
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {
    private var total = 0.0
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val biding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(biding.root)

        total = savedInstanceState?.getDouble("total") ?: 0.0
        biding.resultTv.text = "$$total"

        biding.calculateBtn.setOnClickListener {
            val serviceText = biding.serviceEt.text.toString()

            if (serviceText.isEmpty()) {
                Toast.makeText(this, "Please enter the service cost", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val cost = serviceText.toDouble()

            val tip = when (biding.group.checkedRadioButtonId) {
                R.id.amazing_rb -> 0.20
                R.id.good_rb -> 0.18
                else -> 0.15
            }
            total = tip * cost
            total = if (biding.roundTipSwitch.isChecked) kotlin.math.floor(total) else total

            biding.resultTv.text = "$$total"

            Snackbar.make(biding.root, "Reset every thing", BaseTransientBottomBar.LENGTH_SHORT)
                .setAction("Proceed") {
                    biding.serviceEt.text?.clear()
                    biding.group.check(R.id.amazing_rb)
                    biding.roundTipSwitch.isChecked = true
                    biding.resultTv.text = "$0.0"
                }.setBackgroundTint(getColor(android.R.color.holo_blue_light))
                .show()
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putDouble("total", total)
    }


}
