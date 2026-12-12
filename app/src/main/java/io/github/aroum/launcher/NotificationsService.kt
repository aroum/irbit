package io.github.aroum.launcher

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent

class NotificationsService : AccessibilityService() {
    override fun onAccessibilityEvent(event: AccessibilityEvent?) = Unit
    override fun onInterrupt() = Unit

    override fun onServiceConnected() {
        instance = this
    }

    override fun onDestroy() {
        if (instance === this) instance = null
        super.onDestroy()
    }

    companion object {
        private var instance: NotificationsService? = null

        fun openPanel(quickSettings: Boolean): Boolean {
            val action = if (quickSettings) AccessibilityService.GLOBAL_ACTION_QUICK_SETTINGS
            else AccessibilityService.GLOBAL_ACTION_NOTIFICATIONS
            return instance?.performGlobalAction(action) == true
        }
    }
}
