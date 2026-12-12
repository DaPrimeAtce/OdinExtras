package com.daprimeatce.odinextras.features.impl.dungeon

import com.odtheking.odin.OdinMod.mc
import com.odtheking.odin.clickgui.settings.RenderableSetting.Companion.withDependency
import com.odtheking.odin.clickgui.settings.Setting
import com.odtheking.odin.clickgui.settings.impl.BooleanSetting
import com.odtheking.odin.clickgui.settings.impl.NumberSetting
import com.odtheking.odin.events.EntityEvent
import com.odtheking.odin.events.LevelEvent
import com.odtheking.odin.events.RenderExtractEvent
import com.odtheking.odin.events.core.EventBus
import com.odtheking.odin.events.core.on
import com.odtheking.odin.features.impl.dungeon.DoorHighlight
import com.odtheking.odin.utils.Color
import com.odtheking.odin.utils.Colors
import com.odtheking.odin.utils.render.drawTracer
import com.odtheking.odin.utils.skyblock.dungeon.DungeonUtils
import net.minecraft.world.entity.Entity
import net.minecraft.world.entity.decoration.ArmorStand
import net.minecraft.world.level.ClipContext
import net.minecraft.world.phys.HitResult

object DoorHighlightAddon {
    private val keyTracer = BooleanSetting("Key Tracer", false, "Draws a tracer line to the wither and blood keys.")
    private var tracerWidth = NumberSetting("Tracer Width", 4f, 1..10, 1f, "The width of the tracer line.").withDependency { keyTracer.value }

    fun register() {
        val settings = DoorHighlight.settings
        val reordered = LinkedHashMap<String, Setting<*>>()

        reordered["Key Tracer"] = keyTracer
        reordered["Tracer Width"] = tracerWidth
        reordered.putAll(settings)

        settings.clear()
        settings.putAll(reordered)
    }

    // Code for wither/blood keys adapted from Odin, the added code of the tracer itself is only a few lines or so. (TODO: maybe look at compressing this down to just the tracer code)
    // https://github.com/odtheking/Odin/blob/main/src/main/kotlin/com/odtheking/odin/features/impl/dungeon/DoorHighlight.kt

    private var currentKey: KeyType? = null

    init {
        on<EntityEvent.SetData> {
            if (!DungeonUtils.inClear) return@on
            val entity = entity as? ArmorStand ?: return@on
            if (currentKey?.entity == entity) return@on
            currentKey = KeyType.entries.find { it.displayName == entity.name.string } ?: return@on
            currentKey?.entity = entity
        }

        on<RenderExtractEvent> {
            val level = mc.level ?: return@on
            val player = mc.player ?: return@on
            val cameraPos = mc.gameRenderer.mainCamera().position()
            if (!DungeonUtils.inClear) return@on

            if (currentKey == null || currentKey?.entity == null) return@on
            currentKey?.let { keyType ->
                if (keyType.entity?.isAlive == false) {
                    currentKey = null
                    return@on
                }
                val position = keyType.entity?.position() ?: return@on
                val clip = ClipContext(cameraPos, keyType.entity!!.eyePosition, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, player)
                if (level.clip(clip).type == HitResult.Type.BLOCK) return@on // Legitimacy check. Without this, the key tracer would show through walls which is ESP. (Some "legit" mods don't have this check, but I won't name names.)

                if (keyTracer.value) {
                    drawTracer(position.add(0.0, 1.5, 0.0), keyType.color(), true, tracerWidth.value)
                }
            }
        }

        on<LevelEvent.Load> {
            currentKey = null
        }

        EventBus.subscribe(this)
    }

    private enum class KeyType(val displayName: String, val color: () -> Color) {
        Wither("Wither Key", { Colors.BLACK }),
        Blood("Blood Key", { Colors.MINECRAFT_RED });

        var entity: Entity? = null
    }
}