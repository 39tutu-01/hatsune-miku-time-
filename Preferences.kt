package com.dailyreminder

import android.content.Context
import android.content.SharedPreferences

class Preferences(context: Context) {

    private val sp: SharedPreferences =
        context.getSharedPreferences("reminder_prefs", Context.MODE_PRIVATE)

    // ---------- 提醒时间 ----------
    fun getHour(): Int = sp.getInt(KEY_HOUR, 9)      // 默认 9:00
    fun getMinute(): Int = sp.getInt(KEY_MINUTE, 0)
    fun setTime(hour: Int, minute: Int) {
        sp.edit()
            .putInt(KEY_HOUR, hour)
            .putInt(KEY_MINUTE, minute)
            .apply()
    }

    // ---------- 是否开启 ----------
    fun isEnabled(): Boolean = sp.getBoolean(KEY_ENABLED, false)
    fun setEnabled(on: Boolean) {
        sp.edit().putBoolean(KEY_ENABLED, on).apply()
    }

    // ---------- 文案模式：random /顺序轮播 ----------
    fun getMode(): String = sp.getString(KEY_MODE, MODE_RANDOM) ?: MODE_RANDOM
    fun setMode(mode: String) {
        sp.edit().putString(KEY_MODE, mode).apply()
    }

    // 轮播用的游标
    fun getIndex(): Int = sp.getInt(KEY_INDEX, 0)
    fun setIndex(idx: Int) {
        sp.edit().putInt(KEY_INDEX, idx).apply()
    }

    // ---------- 预设文案列表 ----------
    fun getMessages(): List<String> {
        val set = sp.getStringSet(KEY_MESSAGES, null)
        return if (set.isNullOrEmpty()) {
            // 首次安装，写入默认文案
            DEFAULT_MESSAGES.toList()
        } else {
            set.toList().sorted()
        }
    }

    fun addMessage(msg: String) {
        val current = getMessages().toMutableSet()
        current.add(msg)
        sp.edit().putStringSet(KEY_MESSAGES, current).apply()
    }

    fun removeMessage(msg: String) {
        val current = getMessages().toMutableSet()
        current.remove(msg)
        sp.edit().putStringSet(KEY_MESSAGES, current).apply()
    }

    fun pickMessage(): String {
        val list = getMessages()
        if (list.isEmpty()) return "该提醒啦！"
        return when (getMode()) {
            MODE_RANDOM -> list.random()
            else -> {
                val idx = getIndex()
                val msg = list[idx % list.size]
                setIndex(idx + 1)
                msg
            }
        }
    }

    companion object {
        private const val KEY_HOUR = "hour"
        private const val KEY_MINUTE = "minute"
        private const val KEY_ENABLED = "enabled"
        private const val KEY_MODE = "mode"
        private const val MODE_RANDOM = "random"
        private const val KEY_INDEX = "index"
        private const val KEY_MESSAGES = "messages"

        val DEFAULT_MESSAGES = setOf(
            "喝水时间到 💧",
            "起来活动一下，伸个懒腰 🤸",
            "记得吃早餐 🍳",
            "该休息眼睛了 👀",
            "深呼吸，放松一下 🌿",
            "今天也要加油呀 💪"
        )
    }
}
