package com.example.rfidtolltracker

import android.content.Context
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object TollStorage {
    private const val PREFS_NAME = "rfid_toll_prefs"
    private const val KEY_AUTOSWEEP = "balance_autosweep"
    private const val KEY_EASYDRIVE = "balance_easydrive"
    private const val KEY_LAST_LOG = "last_log"

    fun getAutosweepBalance(context: Context): Float {
        return context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .getFloat(KEY_AUTOSWEEP, 1000.0f)
    }

    fun getEasydriveBalance(context: Context): Float {
        return context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .getFloat(KEY_EASYDRIVE, 1000.0f)
    }

    fun getLastLog(context: Context): String {
        return context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .getString(KEY_LAST_LOG, "No recent toll deductions") ?: "No recent toll deductions"
    }

    fun updateBalance(context: Context, provider: String, delta: Float, note: String) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val current = if (provider == "Autosweep") getAutosweepBalance(context) else getEasydriveBalance(context)
        val updated = (current + delta).coerceAtLeast(0f)

        val timestamp = SimpleDateFormat("MMM dd, hh:mm a", Locale.getDefault()).format(Date())
        val actionText = if (delta >= 0) "+₱%.2f".format(delta) else "-₱%.2f".format(-delta)
        val logEntry = "$provider $actionText ($note) • $timestamp"

        prefs.edit()
            .putFloat(if (provider == "Autosweep") KEY_AUTOSWEEP else KEY_EASYDRIVE, updated)
            .putString(KEY_LAST_LOG, logEntry)
            .apply()
    }

    fun setExactBalance(context: Context, provider: String, amount: Float) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val timestamp = SimpleDateFormat("MMM dd, hh:mm a", Locale.getDefault()).format(Date())
        prefs.edit()
            .putFloat(if (provider == "Autosweep") KEY_AUTOSWEEP else KEY_EASYDRIVE, amount.coerceAtLeast(0f))
            .putString(KEY_LAST_LOG, "$provider set to ₱%.2f • $timestamp".format(amount))
            .apply()
    }
}
