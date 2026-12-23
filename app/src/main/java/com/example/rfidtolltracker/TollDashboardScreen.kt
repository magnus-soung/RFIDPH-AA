package com.example.rfidtolltracker

import androidx.car.app.CarContext
import androidx.car.app.CarToast
import androidx.car.app.Screen
import androidx.car.app.model.Action
import androidx.car.app.model.CarColor
import androidx.car.app.model.Pane
import androidx.car.app.model.PaneTemplate
import androidx.car.app.model.Row
import androidx.car.app.model.Template

class TollDashboardScreen(carContext: CarContext) : Screen(carContext) {

    override fun onGetTemplate(): Template {
        val autosweep = TollStorage.getAutosweepBalance(carContext)
        val easydrive = TollStorage.getEasydriveBalance(carContext)
        val lastLog = TollStorage.getLastLog(carContext)

        val paneBuilder = Pane.Builder()
            .addRow(
                Row.Builder()
                    .setTitle("Autosweep RFID (SLEX / Skyway / TPLEX)")
                    .addText("Balance: ₱%.2f".format(autosweep))
                    .build()
            )
            .addRow(
                Row.Builder()
                    .setTitle("Easydrive RFID (NLEX / SCTEX / CALAX)")
                    .addText("Balance: ₱%.2f".format(easydrive))
                    .build()
            )
            .addRow(
                Row.Builder()
                    .setTitle("Last Activity")
                    .addText(lastLog)
                    .build()
            )
            // Quick Deduct Action 1 (Autosweep)
            .addAction(
                Action.Builder()
                    .setTitle("-₱100 Autosweep")
                    .setBackgroundColor(CarColor.PRIMARY)
                    .setOnClickListener {
                        TollStorage.updateBalance(carContext, "Autosweep", -100f, "Quick Toll")
                        CarToast.makeText(carContext, "Deducted ₱100 from Autosweep", CarToast.LENGTH_SHORT).show()
                        invalidate() // Refreshes screen immediately
                    }
                    .build()
            )
            // Quick Deduct Action 2 (Easydrive)
            .addAction(
                Action.Builder()
                    .setTitle("-₱100 Easydrive")
                    .setOnClickListener {
                        TollStorage.updateBalance(carContext, "Easydrive", -100f, "Quick Toll")
                        CarToast.makeText(carContext, "Deducted ₱100 from Easydrive", CarToast.LENGTH_SHORT).show()
                        invalidate() // Refreshes screen immediately
                    }
                    .build()
            )

        return PaneTemplate.Builder(paneBuilder.build())
            .setTitle("RFID Toll Balance")
            .setHeaderAction(Action.APP_ICON)
            .build()
    }
}

