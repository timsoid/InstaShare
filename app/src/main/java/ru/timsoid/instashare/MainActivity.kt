package ru.timsoid.instashare

import android.app.Activity
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast

/** Невидимый share-target: подменяет домен, копирует ссылку и открывает выбранное приложение. */
class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        processIntent(intent)
    }

    override fun onNewIntent(newIntent: Intent?) {
        super.onNewIntent(newIntent)
        setIntent(newIntent)
        processIntent(newIntent)
    }

    private fun processIntent(currentIntent: Intent?) {
        val sharedText = currentIntent?.getStringExtra(Intent.EXTRA_TEXT) ?: ""
        if (currentIntent?.action == Intent.ACTION_SEND && sharedText.isNotEmpty()) {
            val newText = sharedText.replace("instagram.com", Prefs.targetDomain(this))
            copyToClipboard(newText)
            openTargetApp()
        } else {
            // Запуск из лаунчера (или без текста): показываем настройки.
            startActivity(Intent(this, SettingsActivity::class.java))
        }
        finish()
    }

    private fun copyToClipboard(text: String) {
        val clipboard = getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        clipboard.setPrimaryClip(ClipData.newPlainText("Modified Link", text))
        Toast.makeText(this, R.string.link_copied, Toast.LENGTH_SHORT).show()
    }

    private fun openTargetApp() {
        try {
            val launchIntent = packageManager.getLaunchIntentForPackage(Prefs.targetAppPackage(this))
            if (launchIntent != null) {
                startActivity(launchIntent)
            } else {
                Toast.makeText(this, R.string.app_not_found, Toast.LENGTH_LONG).show()
            }
        } catch (e: Exception) {
            Toast.makeText(this, R.string.launch_error, Toast.LENGTH_SHORT).show()
        }
    }
}
