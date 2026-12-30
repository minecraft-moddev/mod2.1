package com.metrocraft.ironforge.server;

import com.metrocraft.ironforge.data.JarvisDialogue;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;

public final class ThreatEvolutionHandler {
    @SubscribeEvent
    public static void onMonsterJoin(EntityJoinLevelEvent event) {
        if (event.getLevel().isClientSide()) return;
        if (!(event.getEntity() instanceof Monster monster)) return;
        if (monster.getRandom().nextFloat() > 0.08f) return; // 8% threat evolution chance

        var scale = monster.getAttribute(Attributes.SCALE);
        if (scale != null) scale.setBaseValue(1.85);

        var maxHealth = monster.getAttribute(Attributes.MAX_HEALTH);
        if (maxHealth != null) {
            maxHealth.setBaseValue(maxHealth.getBaseValue() * 3.0);
            monster.setHealth(monster.getMaxHealth());
        }

        var attack = monster.getAttribute(Attributes.ATTACK_DAMAGE);
        if (attack != null) attack.setBaseValue(attack.getBaseValue() * 2.0);

        monster.setCustomName(Component.literal("Titan " + monster.getType().getDescription().getString()));
        monster.setCustomNameVisible(true);

        Player nearest = event.getLevel().getNearestPlayer(monster, 64.0);
        if (nearest != null) {
            nearest.displayClientMessage(Component.literal("[JARVIS] " + JarvisDialogue.pick("threat", monster.tickCount)), false);
        }
    }

    private ThreatEvolutionHandler() {}
}
