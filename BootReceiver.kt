package com.dailyreminder

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

/** 设备重启后重新注册每日闹钟 */
class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == Intent.ACTION_BOOT_COMPLETED ||
            intent.action == "android.intent.action.QUICKBOOT_POWERON"
        ) {
            val prefs = Preferences(context)
            if (prefs.isEnabled()) {
                ReminderScheduler.schedule(context, prefs.getHour(), prefs.getMinute())
            }
        }
    }
}
