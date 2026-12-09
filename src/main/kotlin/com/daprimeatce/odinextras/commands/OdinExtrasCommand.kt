package com.daprimeatce.odinextras.commands

import com.daprimeatce.odinextras.OdinExtras
import com.github.stivais.commodore.Commodore
import com.odtheking.odin.OdinMod.mc
import com.odtheking.odin.clickgui.HudManager

val odinExtrasCommand = Commodore("oe", "odinextras") {

    runs {
        mc.schedule { mc.setScreenAndShow(OdinExtras.clickGUI) }
    }

    literal("hud", "gui").runs {
        mc.schedule { mc.setScreenAndShow(HudManager) }
    }
}