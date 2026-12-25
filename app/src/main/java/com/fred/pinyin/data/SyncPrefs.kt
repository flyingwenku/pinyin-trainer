package com.fred.pinyin.data

import android.content.Context

/** 同步配置；密码存私有 SharedPreferences，不暴露给网页。 */
class SyncPrefs(context: Context) {
    private val sp = context.getSharedPreferences("sync", Context.MODE_PRIVATE)

    var url: String
        get() = sp.getString("url", DEFAULT_URL) ?: DEFAULT_URL
        set(value) { sp.edit().putString("url", value).apply() }

    var user: String
        get() = sp.getString("user", "") ?: ""
        set(value) { sp.edit().putString("user", value).apply() }

    var password: String
        get() = sp.getString("password", "") ?: ""
        set(value) { sp.edit().putString("password", value).apply() }

    var lastSyncAt: Long
        get() = sp.getLong("lastSyncAt", 0L)
        set(value) { sp.edit().putLong("lastSyncAt", value).apply() }

    /** 自动同步间隔（分钟）：0=关闭，可选 1/5/15/30；设备本地配置，不写入 progress.json。 */
    var autoSyncMinutes: Int
        get() {
            val v = sp.getInt("autoSyncMinutes", DEFAULT_AUTO_SYNC_MINUTES)
            return if (v in AUTO_SYNC_OPTIONS) v else DEFAULT_AUTO_SYNC_MINUTES
        }
        set(value) {
            val v = if (value in AUTO_SYNC_OPTIONS) value else DEFAULT_AUTO_SYNC_MINUTES
            sp.edit().putInt("autoSyncMinutes", v).apply()
        }

    /** 仅提示一次「长按标题查看日志」，避免常驻按钮。 */
    var logHintShown: Boolean
        get() = sp.getBoolean("logHintShown", false)
        set(value) { sp.edit().putBoolean("logHintShown", value).apply() }

    val ready: Boolean get() = user.isNotBlank() && password.isNotBlank()

    companion object {
        const val DEFAULT_URL = "https://dav.jianguoyun.com/dav/pinyin/progress.json"
        const val DEFAULT_AUTO_SYNC_MINUTES = 5
        val AUTO_SYNC_OPTIONS = intArrayOf(0, 1, 5, 15, 30)
    }
}
