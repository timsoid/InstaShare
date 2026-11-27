package ru.timsoid.instashare

import android.app.Activity
import android.app.AlertDialog
import android.content.Intent
import android.graphics.Color
import android.net.Uri
import android.os.Bundle
import android.text.SpannableString
import android.text.Spanned
import android.text.TextPaint
import android.text.method.LinkMovementMethod
import android.text.style.ClickableSpan
import android.view.View
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import kotlin.concurrent.thread

class SettingsActivity : Activity() {

    companion object {
        private const val SUPPORT_CHAT_URL = "https://t.me/+s-A1zocmj3lkMzdi"
    }

    private lateinit var updateText: TextView
    private lateinit var selectedAppText: TextView

    private var apps: List<AppInfo> = emptyList()
    private var selectedPackage: String = Prefs.DEFAULT_APP_PACKAGE

    private data class AppInfo(val packageName: String, val label: String)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        val prefs = Prefs.get(this)
        val input = findViewById<EditText>(R.id.domain_input)
        input.setText(Prefs.targetDomain(this))

        selectedPackage = Prefs.targetAppPackage(this)
        selectedAppText = findViewById(R.id.selected_app_text)
        updateSelectedAppText()

        findViewById<View>(R.id.choose_app_button).setOnClickListener {
            showAppPicker()
        }

        setupSupportLink()

        findViewById<View>(R.id.save_button).setOnClickListener {
            val domain = input.text.toString().trim()
            if (domain.isEmpty()) {
                Toast.makeText(this, R.string.domain_empty, Toast.LENGTH_SHORT).show()
            } else {
                prefs.edit().putString(Prefs.KEY_DOMAIN, domain).apply()
                Toast.makeText(this, R.string.domain_saved, Toast.LENGTH_SHORT).show()
                finish()
            }
        }

        findViewById<TextView>(R.id.version_text).text =
            getString(R.string.version_format, BuildConfig.VERSION_NAME)
        updateText = findViewById(R.id.update_text)
        checkForUpdate()
    }

    private fun updateSelectedAppText() {
        selectedAppText.text = appLabel(selectedPackage)
    }

    private fun appLabel(pkg: String): String = try {
        packageManager.getApplicationInfo(pkg, 0).loadLabel(packageManager).toString()
    } catch (e: Exception) {
        pkg
    }

    private fun loadLaunchableApps(): List<AppInfo> {
        val intent = Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_LAUNCHER)
        return packageManager.queryIntentActivities(intent, 0)
            .map { ri ->
                AppInfo(ri.activityInfo.packageName, ri.loadLabel(packageManager).toString())
            }
            .distinctBy { it.packageName }
            .sortedBy { it.label.lowercase() }
    }

    private fun setupSupportLink() {
        val textView = findViewById<TextView>(R.id.domain_support_hint)
        val fullText = getString(R.string.domain_support_hint)
        val linkText = getString(R.string.support_chat_link)
        val spannable = SpannableString(fullText)
        val start = fullText.indexOf(linkText)
        if (start >= 0) {
            spannable.setSpan(
                object : ClickableSpan() {
                    override fun onClick(widget: View) {
                        openSupportChat()
                    }

                    override fun updateDrawState(ds: TextPaint) {
                        super.updateDrawState(ds)
                        ds.color = getColor(R.color.accent)
                        ds.isUnderlineText = true
                    }
                },
                start,
                start + linkText.length,
                Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
            )
        }
        textView.text = spannable
        textView.movementMethod = LinkMovementMethod.getInstance()
        textView.highlightColor = Color.TRANSPARENT
    }

    private fun openSupportChat() {
        try {
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(SUPPORT_CHAT_URL)))
        } catch (e: Exception) {
            Toast.makeText(this, R.string.launch_error, Toast.LENGTH_SHORT).show()
        }
    }

    private fun showAppPicker() {
        apps = loadLaunchableApps()
        if (apps.isEmpty()) {
            Toast.makeText(this, R.string.no_apps_found, Toast.LENGTH_SHORT).show()
            return
        }
        val labels = apps.map { it.label }.toTypedArray()
        val checked = apps.indexOfFirst { it.packageName == selectedPackage }.coerceAtLeast(0)
        AlertDialog.Builder(this)
            .setTitle(R.string.choose_app_title)
            .setSingleChoiceItems(labels, checked) { dialog, which ->
                selectedPackage = apps[which].packageName
                Prefs.get(this).edit().putString(Prefs.KEY_APP_PACKAGE, selectedPackage).apply()
                updateSelectedAppText()
                dialog.dismiss()
            }
            .show()
    }

    private fun checkForUpdate() {
        val repo = BuildConfig.GITHUB_REPO
        if (repo.isEmpty()) {
            updateText.visibility = View.GONE
            return
        }
        thread {
            val result = runCatching { UpdateChecker.check(repo, BuildConfig.VERSION_NAME) }
            runOnUiThread {
                if (isFinishing || isDestroyed) return@runOnUiThread
                result.onSuccess { info ->
                    if (info == null) {
                        updateText.setText(R.string.update_latest)
                    } else {
                        updateText.text = getString(R.string.update_available, info.version)
                        updateText.setTextColor(getColor(R.color.update_available))
                        updateText.setOnClickListener {
                            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(info.url)))
                        }
                    }
                }.onFailure {
                    updateText.setText(R.string.update_failed)
                }
            }
        }
    }
}
