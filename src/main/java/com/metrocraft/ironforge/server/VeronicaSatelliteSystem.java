package com.metrocraft.ironforge.server;

import com.metrocraft.ironforge.data.JarvisDialogue;
import com.metrocraft.ironforge.registry.ModEntities;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.player.Player;

public final class VeronicaSatelliteSystem {
    public static void callVeronicaDrop(ServerLevel level, Player player) {
        player.displayClientMessage(Component.literal("[JARVIS] " + JarvisDialogue.pick("veronica", 0)), false);
        ArmorStand pod = ModEntities.SUIT_DRONE.get().create(level);
        if (pod != null) {
            pod.moveTo(player.getX(), player.getY() + 18, player.getZ(), player.getYRot(), 0.0f);
            pod.setCustomName(Component.literal("Veronica Hulkbuster Pod"));
            pod.setCustomNameVisible(true);
            level.addFreshEntity(pod);
        }
    }

    public static void launchHouseParty(ServerLevel level, Player player, int count) {
        player.displayClientMessage(Component.literal("[JARVIS] " + JarvisDialogue.pick("house_party", 0)), false);
        for (int i = 0; i < count; i++) {
            double angle = (Math.PI * 2.0 * i) / count;
            ArmorStand drone = ModEntities.SUIT_DRONE.get().create(level);
            if (drone != null) {
                drone.moveTo(player.getX() + Math.cos(angle) * 3.0, player.getY(), player.getZ() + Math.sin(angle) * 3.0);
                drone.setCustomName(Component.literal("House Party Unit #" + (i + 1)));
                level.addFreshEntity(drone);
            }
        }
    }

    private VeronicaSatelliteSystem() {}
}
