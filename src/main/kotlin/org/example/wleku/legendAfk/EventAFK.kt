package org.example.wleku.legendAfk

import net.kyori.adventure.text.event.ClickEvent
import org.bukkit.Material
import org.bukkit.entity.Player
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.block.Action
import org.bukkit.event.player.PlayerInteractEvent
import org.bukkit.event.player.PlayerMoveEvent

class EventAFK(var plugin: LegendAfk): Listener {

    val isAFK = plugin.config.getString("isAfk").toString()
    val notAFK = plugin.config.getString("notAfk").toString()

    val messageEnabled = plugin.config.getString("enableMessage").toBoolean()

    fun debug(player: Player) {
        // player.sendMessage("name now : ${player.displayName}")
    }

    @EventHandler
    fun onAFK (event: PlayerMoveEvent) {
        val player = event.player
        val from = event.from
        val to = event.to ?: return

        val moved = (from.x != to.x) || (from.y != to.y) || (from.z != to.z)

        if (plugin.config.getString("moveAFK")!!.toBoolean() == true) {
            if (moved) {
                player.setDisplayName("§7${player.name}")
                if (messageEnabled == true) {
                    player.sendMessage(notAFK)
                }
            } else {
                player.server.scheduler.runTaskLater(plugin, Runnable {
                    if (messageEnabled == true) {
                        player.sendMessage(isAFK)
                    }
                }, 60L)
                player.setDisplayName("§r${player.name}")

            }
        }

        if (plugin.config.getString("debug")!!.toBoolean() == true) {
            debug(player)
        }
    }

    @EventHandler
    fun onMove (event: PlayerInteractEvent) {
        val player = event.player
        val block = event.clickedBlock ?: return
        val clicked = (event.action == Action.LEFT_CLICK_BLOCK) || (event.action == Action.LEFT_CLICK_AIR) || (event.action == Action.RIGHT_CLICK_AIR) || (event.action == Action.RIGHT_CLICK_BLOCK)

        if (plugin.config.getString("interactAFK")!!.toBoolean() == true) {
            if (clicked) {

                player.setDisplayName("§7${player.name}")

                if (messageEnabled == true) {
                    player.sendMessage(notAFK)
                }
            } else {
                player.server.scheduler.runTaskLater(plugin, Runnable {
                    if (messageEnabled == true) {
                        player.sendMessage(isAFK)
                    }
                }, 60L)
                player.setDisplayName("§r${player.name}")
            }
        }

        if (plugin.config.getString("debug")!!.toBoolean() == true) {
            debug(player)
        }
    }
}