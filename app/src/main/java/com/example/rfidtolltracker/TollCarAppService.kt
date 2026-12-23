package com.example.rfidtolltracker

import android.content.Intent
import androidx.car.app.CarAppService
import androidx.car.app.Screen
import androidx.car.app.Session
import androidx.car.app.validation.HostValidator

class TollCarAppService : CarAppService() {
    override fun createHostValidator(): HostValidator {
        // Allows testing on Desktop Head Unit (DHU) and sideloaded APKs
        return HostValidator.ALLOW_ALL_HOSTS_VALIDATOR
    }

    override fun onCreateSession(): Session {
        return object : Session() {
            override fun onCreateScreen(intent: Intent): Screen {
                return TollDashboardScreen(carContext)
            }
        }
    }
}

