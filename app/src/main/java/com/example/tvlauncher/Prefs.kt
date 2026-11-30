package com.example.tvlauncher

import android.content.Context
import android.content.SharedPreferences

class Prefs(context: Context) {

    enum class SortMode { ALPHA, FREQUENT, RECENT }

    private val sp: SharedPreferences = context.applicationContext
        .getSharedPreferences("launcher_prefs", Context.MODE_PRIVATE)

    var columns: Int
        get() = sp.getInt(KEY_COLUMNS, 0)
        set(v) = sp.edit().putInt(KEY_COLUMNS, v).apply()

    var sortMode: SortMode
        get() = SortMode.valueOf(sp.getString(KEY_SORT, SortMode.ALPHA.name)!!)
        set(v) = sp.edit().putString(KEY_SORT, v.name).apply()

    var use24h: Boolean
        get() = sp.getBoolean(KEY_24H, true)
        set(v) = sp.edit().putBoolean(KEY_24H, v).apply()

    var showDate: Boolean
        get() = sp.getBoolean(KEY_DATE, true)
        set(v) = sp.edit().putBoolean(KEY_DATE, v).apply()

    // 0 = Small, 1 = Medium, 2 = Large, 3 = XLarge
    var iconSize: Int
        get() = sp.getInt(KEY_ICON_SIZE, 1)
        set(v) = sp.edit().putInt(KEY_ICON_SIZE, v).apply()

    // 0 = Midnight, 1 = Ukraine, 2 = Cyberpunk, 3 = Forest
    var themeIndex: Int
        get() = sp.getInt(KEY_THEME, 1).coerceIn(0, 3) // По умолчанию украинская
        set(v) = sp.edit().putInt(KEY_THEME, v.coerceIn(0, 3)).apply()

    var animations: Boolean
        get() = sp.getBoolean(KEY_ANIM, true)
        set(v) = sp.edit().putBoolean(KEY_ANIM, v).apply()

    var needRefresh: Boolean
        get() = sp.getBoolean(KEY_REFRESH, false)
        set(v) = sp.edit().putBoolean(KEY_REFRESH, v).apply()

    var sleepEndAt: Long
        get() = sp.getLong(KEY_SLEEP_END, 0L)
        set(v) = sp.edit().putLong(KEY_SLEEP_END, v).apply()

    fun clearSleepTimer() = sp.edit().remove(KEY_SLEEP_END).apply()
    fun sleepRemainingMs(): Long = (sleepEndAt - System.currentTimeMillis()).coerceAtLeast(0L)

    fun hiddenApps(): Set<String> = sp.getStringSet(KEY_HIDDEN, emptySet())!!.toSet()
    fun pinnedApps(): Set<String> = sp.getStringSet(KEY_PINNED, emptySet())!!.toSet()

    fun pinApp(pkg: String) = changeSet(KEY_PINNED, pkg, true)
    fun unpinApp(pkg: String) = changeSet(KEY_PINNED, pkg, false)
    fun hideApp(pkg: String) = changeSet(KEY_HIDDEN, pkg, true)
    fun unhideApp(pkg: String) = changeSet(KEY_HIDDEN, pkg, false)

    fun order(): List<String> = sp.getString(KEY_ORDER, "")!!.split("|").filter { it.isNotEmpty() }
    fun saveOrder(list: List<String>) =
        sp.edit().putString(KEY_ORDER, list.joinToString("|")).apply()

    private fun changeSet(key: String, pkg: String, add: Boolean) {
        val s = sp.getStringSet(key, emptySet())!!.toMutableSet()
        if (add) s.add(pkg) else s.remove(pkg)
        sp.edit().putStringSet(key, s).apply()
    }

    fun recordLaunch(pkg: String) {
        val count = sp.getInt("usage_$pkg", 0) + 1
        sp.edit()
            .putInt("usage_$pkg", count)
            .putLong("last_$pkg", System.currentTimeMillis())
            .apply()
    }

    fun usage(pkg: String): Int = sp.getInt("usage_$pkg", 0)
    fun lastUsed(pkg: String): Long = sp.getLong("last_$pkg", 0L)

    fun resetAll() { sp.edit().clear().apply() }

    companion object {
        private const val KEY_COLUMNS = "columns"
        private const val KEY_SORT = "sort"
        private const val KEY_24H = "use24h"
        private const val KEY_DATE = "showDate"
        private const val KEY_HIDDEN = "hidden_apps"
        private const val KEY_PINNED = "pinned_apps"
        private const val KEY_ICON_SIZE = "icon_size"
        private const val KEY_THEME = "theme_index"
        private const val KEY_ANIM = "animations"
        private const val KEY_REFRESH = "need_refresh"
        private const val KEY_SLEEP_END = "sleep_end"
        private const val KEY_ORDER = "manual_order"
    }
}
