package com.metrocraft.ironforge.registry;

import com.metrocraft.ironforge.IronForgeMod;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(IronForgeMod.MOD_ID);

    public static final DeferredBlock<Block> CHARGING_BAY = BLOCKS.register("charging_bay",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(4.0f, 8.0f).lightLevel(s -> 7)));

    public static final DeferredBlock<Block> SATELLITE_UPLINK = BLOCKS.register("satellite_uplink",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLUE).strength(3.5f, 6.0f).lightLevel(s -> 5)));

    public static final DeferredBlock<Block> SUIT_DISPLAY_STAND = BLOCKS.register("suit_display_stand",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.QUARTZ).strength(2.5f, 5.0f).noOcclusion()));

    private ModBlocks() {}
}
