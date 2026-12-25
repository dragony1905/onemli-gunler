package com.dragony.onemligunler

import android.app.Application
import com.dragony.onemligunler.data.GunPrefs
import com.dragony.onemligunler.remind.GunNotifier
import com.dragony.onemligunler.remind.GunReminders

/** Startup: light/dark mode, the reminder channel, then catch up on reminders and set the next alarm. */
class App : Application() {
    override fun onCreate() {
        super.onCreate()
        GunPrefs.applyNightMode(this)
        GunNotifier.createChannels(this)
        Thread { GunReminders.sync(this) }.start()
    }
}
