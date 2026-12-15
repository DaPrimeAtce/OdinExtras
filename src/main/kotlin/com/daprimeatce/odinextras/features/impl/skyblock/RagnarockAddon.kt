package com.daprimeatce.odinextras.features.impl.skyblock

import com.odtheking.odin.OdinMod.mc
import com.odtheking.odin.clickgui.settings.Setting
import com.odtheking.odin.events.LevelEvent
import com.odtheking.odin.events.TickEvent
import com.odtheking.odin.events.core.EventBus
import com.odtheking.odin.events.core.on
import com.odtheking.odin.events.core.onReceive
import com.odtheking.odin.utils.*
import com.odtheking.odin.features.ModuleManager
import com.odtheking.odin.features.impl.skyblock.Ragnarock
import com.daprimeatce.odinextras.features.impl.boss.TickTimersAddon.formatTimer
import com.odtheking.odin.utils.render.getStringWidth
import net.minecraft.client.Minecraft
import net.minecraft.client.gui.GuiGraphicsExtractor
import net.minecraft.network.protocol.game.ClientboundSoundPacket

object RagnarockAddon {     // realistically this could go under TickTimersAddon but Odin already has a module for Ragnarock in the Skyblock tab, so we use it instead
    val ragTimer = Ragnarock.HUD("Ragnarock Timer", "Displays a timer for how long you have remaining after casting Ragnarock. (timer format is dependant on your Tick Timer display settings)", example = {drawRagTimer(true)}) {drawRagTimer(false)}

    var startTimer = false
    var ragTickTime = 200

    fun register() {
        val settings = Ragnarock.settings
        val reordered = LinkedHashMap<String, Setting<*>>()

        reordered["Ragnarock Timer"] = ragTimer
        reordered.putAll(settings)

        settings.clear()
        settings.putAll(reordered)

        if (ragTimer !in ModuleManager.hudSettingsCache) ModuleManager.hudSettingsCache.add(ragTimer)
    }

    private fun GuiGraphicsExtractor.drawRagTimer(example: Boolean): Pair<Int, Int> {
        if (example) text(Minecraft.getInstance().font, formatTimer(200, 200, "§bRagnarock: "), 0, 0, 0xFFFFFFFF.toInt())
        else if (ragTickTime >= 0 && startTimer) text(Minecraft.getInstance().font, formatTimer(ragTickTime, 200, "§bRagnarock: "), 0, 0, 0xFFFFFFFF.toInt())
        return getStringWidth("Ragnarock§b: 10.00s") to 10
    }

    init {
        on<LevelEvent.Load> {
            ragTickTime = 200
            startTimer = false
        }

        on<TickEvent.Server> {
            if (startTimer && ragTimer.isEnabled) ragTickTime--
            if (ragTickTime <= 0) {
                startTimer = false
                ragTickTime = 200
            }
        }

        onReceive<ClientboundSoundPacket> {     //  logic for ragnarock cast detection copied over from base Odin
            if (pitch == 1.4920635f &&
                (sound.value().location.toString() == "hypixel_skyblock:mob.wolf_howl1" || sound.value().location.toString() == "hypixel_skyblock:mob.wolf_howl2") &&
                mc.player?.mainHandItem?.itemId == "RAGNAROCK_AXE" // adapted from https://github.com/odtheking/Odin/pull/179 and fixed
            ) {
                startTimer = true
                ragTickTime = 200
            }
        }
        EventBus.subscribe(this)
    }
}