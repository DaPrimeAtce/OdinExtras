package com.daprimeatce.odinextras

import com.odtheking.odin.events.core.EventBus
import com.odtheking.odin.features.ModuleManager
import com.daprimeatce.odinextras.commands.*
import com.daprimeatce.odinextras.features.impl.boss.TickTimersAddon
import com.daprimeatce.odinextras.features.impl.skyblock.*
import com.daprimeatce.odinextras.features.impl.nether.*
import com.daprimeatce.odinextras.features.impl.render.*
import com.daprimeatce.odinextras.features.impl.dungeon.*
import com.daprimeatce.odinextras.features.impl.render.SlayerDisplay
import com.daprimeatce.odinextras.features.impl.render.VoidgloomLaserTimer
import com.odtheking.odin.features.ModuleManager.registerModules
import net.fabricmc.api.ClientModInitializer
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback

object OdinExtras : ClientModInitializer {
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

        // Registering too early uses default values rather than values stored in the config
        ChatCommandsPlus.registerChatCommandsOnInitializeClient()

        // Modify existing Odin modules
        SplitsAddon.register()
        TickTimersAddon.register()
        MapInfoAddon.register()
        LeapMenuAddon.register()
        RagnarockAddon.register()
        DoorHighlightAddon.register()

        registerModules(ModuleManager.odinConfig,
            TeammateDeaths, TeammateNametags,   // Dungeon
            KuudraEatenTimer,   // Kuudra
            Chat, ClockDisplay, CPSDisplay, DroppedItemScale, ReindrakeHealthDisplay, SlayerDisplay, VoidgloomLaserTimer,   // Render
            ArrowPoisonDisplay, ChatCommandsPlus, ChatLogger, ServerAlert,   // Skyblock
        )
    }
}

