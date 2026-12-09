package com.daprimeatce.odinextras.utils

import com.odtheking.odin.features.ModuleManager

object MiscUtils {
    // honestly just ripped this from Odin as they removed it in recent builds for some reason and im too lazy right now to look for an alternative
    fun loadConfigurations() {
        for (config in ModuleManager.configs) {
            config.load()
        }
    }

    fun saveConfigurations() {
        for (config in ModuleManager.configs) {
            config.save()
        }
    }
}