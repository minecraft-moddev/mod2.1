package com.metrocraft.ironforge;

import com.metrocraft.ironforge.registry.ModBlocks;
import com.metrocraft.ironforge.registry.ModEntities;
import com.metrocraft.ironforge.registry.ModItems;
import com.metrocraft.ironforge.server.ArmorControlHandler;
import com.metrocraft.ironforge.server.ThreatEvolutionHandler;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import org.slf4j.Logger;
import com.mojang.logging.LogUtils;

@Mod(IronForgeMod.MOD_ID)
public class IronForgeMod {
    public static final String MOD_ID = "ironforge";
    public static final Logger LOGGER = LogUtils.getLogger();

    public IronForgeMod(IEventBus modEventBus) {
        ModItems.ITEMS.register(modEventBus);
        ModBlocks.BLOCKS.register(modEventBus);
        ModEntities.ENTITY_TYPES.register(modEventBus);

        NeoForge.EVENT_BUS.register(ArmorControlHandler.class);
        NeoForge.EVENT_BUS.register(ThreatEvolutionHandler.class);

        LOGGER.info("IronForge Armor Systems initialized safely for NeoForge 21.1.77 (MC 1.21.1).");
    }
}
