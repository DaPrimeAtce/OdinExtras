package com.daprimeatce.odinextras

import com.odtheking.odin.config.ModuleConfig
import com.odtheking.odin.events.core.EventBus
import com.odtheking.odin.features.ModuleManager
import com.daprimeatce.odinextras.commands.*
import com.daprimeatce.odinextras.features.impl.boss.TickTimersAddon
import com.daprimeatce.odinextras.features.impl.skyblock.*
import com.daprimeatce.odinextras.features.impl.nether.*
import com.daprimeatce.odinextras.features.impl.render.*
import com.daprimeatce.odinextras.features.impl.dungeon.*
import com.daprimeatce.odinextras.utils.MiscUtils
import com.odtheking.odin.clickgui.ClickGUI
import com.odtheking.odin.clickgui.ui.Panel
import com.odtheking.odin.features.impl.render.ClickGUIModule.PanelData
import net.fabricmc.api.ClientModInitializer
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback

object OdinExtras : ClientModInitializer {

    // Register modules by adding to the list
    val modules = listOf(OdinExtrasClickGUI,
        // no Boss category modules yet    // Boss
        TeammateDeaths, TeammateNametags,   // Dungeon
        KuudraEatenTimer,   // Kuudra
        Chat, ClockDisplay, CPSDisplay, DroppedItemScale, ReindrakeHealthDisplay, SlayerDisplay, VoidgloomLasers,   // Render
        ArrowPoisonDisplay, ChatCommandsPlus, ChatLogger, ServerAlert   // Skyblock
    )

    val clickGUI: ClickGUI by lazy {
        ClickGUI(modules.groupBy { it.category }.map { (category, modules) ->
            val data = OdinExtrasClickGUI.panelSetting.getOrPut(category.name) { PanelData(category.x, category.y) }
            Panel(category, modules, data)
        })
    }

    override fun onInitializeClient() {
        println("OdinExtras initialized!")

        // Register commands by adding to the array
        ClientCommandRegistrationCallback.EVENT.register { dispatcher, _ ->
            arrayOf(
                odinExtrasCommand, chatCmdsPlusCommand
            ).forEach { commodore -> commodore.register(dispatcher) }
        }

        // Register objects to event bus by adding to the list
        listOf(this).forEach { EventBus.subscribe(it) }

        // Register modules by adding to the list
        ModuleManager.registerModules(ModuleConfig("OdinExtras.json"), *modules.toTypedArray())

        // Registering too early uses default values rather than values stored in the config
        ChatCommandsPlus.registerChatCommandsOnInitializeClient()

        SplitsAddon.register()
        TickTimersAddon.register()
        MapInfoAddon.register()
        LeapMenuAddon.register()
//        ClickGuiAddon.register()
        RagnarockAddon.register()

        MiscUtils.loadConfigurations()
    }
}

