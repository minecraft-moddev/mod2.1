package com.metrocraft.ironforge.server;

import com.metrocraft.ironforge.data.JarvisDialogue;
import com.metrocraft.ironforge.registry.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public final class ArmorControlHandler {
    public static final int ARC_REMOVAL_TICKS = 200; // 10 seconds @ 20 TPS
    public static final int DESPAWN_TICKS = 7200;    // 6 minutes @ 20 TPS

    public static final class SuitRuntime {
        public int battery = 420;
        public int arcDimTicks = 0;
        public int despawnTicks = 0;
        public boolean lightsOn = true;
        public boolean jarvisOnline = true;
        public boolean fallingOffline = false;
        public BlockPos chargingBayPos = null;
    }

    private static final Map<UUID, SuitRuntime> STATE = new ConcurrentHashMap<>();

    public static SuitRuntime get(Player player) {
        return STATE.computeIfAbsent(player.getUUID(), id -> new SuitRuntime());
    }

    public static void triggerArcReactorRemoval(Player player) {
        SuitRuntime rt = get(player);
        rt.arcDimTicks = ARC_REMOVAL_TICKS;
        rt.lightsOn = false;
        rt.jarvisOnline = false;
        player.getAbilities().flying = false;
        player.displayClientMessage(Component.literal("[JARVIS] " + JarvisDialogue.pick("arc_reactor", 0)), true);
    }

    public static void triggerDamageRecallOrDespawn(Player player, Level level) {
        SuitRuntime rt = get(player);
        BlockPos foundBay = findNearbyChargingBay(level, player.blockPosition(), 48);
        if (foundBay != null) {
            rt.chargingBayPos = foundBay;
            rt.despawnTicks = 0;
            player.displayClientMessage(Component.literal("[JARVIS] " + JarvisDialogue.pick("damage_recall", 0)), false);
        } else {
            rt.despawnTicks = DESPAWN_TICKS;
            player.displayClientMessage(Component.literal("[JARVIS] No Charging Bay found. Suit despawns in 6:00."), false);
        }
    }

    private static BlockPos findNearbyChargingBay(Level level, BlockPos origin, int radius) {
        BlockPos.MutableBlockPos m = new BlockPos.MutableBlockPos();
        for (int dx = -radius; dx <= radius; dx += 4) {
            for (int dz = -radius; dz <= radius; dz += 4) {
                for (int dy = -12; dy <= 12; dy += 4) {
                    m.set(origin.getX() + dx, origin.getY() + dy, origin.getZ() + dz);
                    if (level.isLoaded(m) && level.getBlockState(m).is(ModBlocks.CHARGING_BAY.get())) {
                        return m.immutable();
                    }
                }
            }
        }
        return null;
    }

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;
        // Run low-memory checks every 20 ticks (1 second)
        if (player.tickCount % 20 != 0) return;

        SuitRuntime rt = get(player);
        if (rt.arcDimTicks > 0) {
            rt.arcDimTicks = Math.max(0, rt.arcDimTicks - 20);
            if (rt.arcDimTicks == 0) {
                rt.jarvisOnline = rt.battery > 0;
                rt.lightsOn = rt.battery > 0;
                player.displayClientMessage(Component.literal("[JARVIS] " + JarvisDialogue.pick("arc_reactor", 6)), true);
            }
        }

        if (rt.battery <= 0 && !rt.fallingOffline) {
            rt.fallingOffline = true;
            rt.lightsOn = false;
            rt.jarvisOnline = false;
            player.getAbilities().flying = false;
            player.displayClientMessage(Component.literal("[JARVIS] " + JarvisDialogue.pick("falling", player.tickCount)), true);
        }

        if (rt.despawnTicks > 0) {
            rt.despawnTicks = Math.max(0, rt.despawnTicks - 20);
            int secs = rt.despawnTicks / 20;
            if (secs > 0 && (secs % 60 == 0 || secs == 30 || secs == 10)) {
                player.displayClientMessage(Component.literal(
                        String.format("[JARVIS] Suit despawn countdown: %d:%02d remaining.", secs / 60, secs % 60)
                ), true);
            } else if (rt.despawnTicks == 0) {
                player.displayClientMessage(Component.literal("[JARVIS] " + JarvisDialogue.pick("despawn", 6)), false);
            }
        }
    }

    private ArmorControlHandler() {}
}
