package ru.timsoid.instashare

import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

data class UpdateInfo(val version: String, val url: String)

object UpdateChecker {

    /**
     * Возвращает UpdateInfo, если на GitHub есть версия новее [currentVersion],
     * null, если обновлений нет. Бросает исключение при сетевой ошибке.
     * Вызывать только из фонового потока.
     */
    fun check(repo: String, currentVersion: String): UpdateInfo? {
        val conn = URL("https://api.github.com/repos/$repo/releases/latest")
            .openConnection() as HttpURLConnection
        try {
            conn.connectTimeout = 5000
            conn.readTimeout = 5000
            conn.setRequestProperty("Accept", "application/vnd.github+json")
            if (conn.responseCode == 404) return null // релизов пока нет
            if (conn.responseCode != 200) error("HTTP ${conn.responseCode}")
            val json = JSONObject(conn.inputStream.bufferedReader().use { it.readText() })
            val tag = json.getString("tag_name")
            val url = json.getString("html_url")
            return if (isNewer(tag, currentVersion)) UpdateInfo(tag.removePrefix("v"), url) else null
        } finally {
            conn.disconnect()
        }
    }

    /** Числовое сравнение версий вида "1.10.2" / "v1.4". */
    fun isNewer(remote: String, current: String): Boolean {
        val a = parse(remote)
        val b = parse(current)
        for (i in 0 until maxOf(a.size, b.size)) {
            val x = a.getOrElse(i) { 0 }
            val y = b.getOrElse(i) { 0 }
            if (x != y) return x > y
        }
        return false
    }

    private fun parse(v: String): List<Int> =
        v.trim().removePrefix("v").removePrefix("V")
            .split('.')
            .map { part -> part.takeWhile { it.isDigit() }.toIntOrNull() ?: 0 }
}
