package com.daprimeatce.odinextras.features.impl.render

import com.odtheking.odin.clickgui.settings.AlwaysActive
import com.odtheking.odin.clickgui.settings.impl.MapSetting
import com.odtheking.odin.features.Module
import com.odtheking.odin.features.impl.render.ClickGUIModule.PanelData
import com.daprimeatce.odinextras.OdinExtras

@AlwaysActive
object OdinExtrasClickGUI : Module(
    name = "OdinExtras ClickGUI",
    description = "opens OdinExtras Click GUI when a set keybind is pressed. (may be temporary)" // take from recent OdinAddon template changes, but I'd like my modules to show in base Odin ClickGUI instead instead of in a custom one
) {
    val panelSetting by MapSetting("Panel Data", mutableMapOf<String, PanelData>())

    override fun onKeybind() {
        mc.setScreenAndShow(OdinExtras.clickGUI)
    }
}