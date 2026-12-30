package com.metrocraft.ironforge.registry;

import com.metrocraft.ironforge.IronForgeMod;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(IronForgeMod.MOD_ID);

    public static final DeferredItem<Item> ARC_REACTOR =
            ITEMS.register("arc_reactor", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> TITANIUM_GOLD_INGOT =
            ITEMS.register("titanium_gold_ingot", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> VERONICA_REMOTE =
            ITEMS.register("veronica_remote", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> HOUSE_PARTY_TRANSPONDER =
            ITEMS.register("house_party_transponder", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> SATELLITE_UPLINK_MODULE =
            ITEMS.register("satellite_uplink_module", () -> new Item(new Item.Properties().stacksTo(1)));

    public static final DeferredItem<BlockItem> CHARGING_BAY_ITEM =
            ITEMS.registerSimpleBlockItem("charging_bay", ModBlocks.CHARGING_BAY);
    public static final DeferredItem<BlockItem> SATELLITE_UPLINK_ITEM =
            ITEMS.registerSimpleBlockItem("satellite_uplink", ModBlocks.SATELLITE_UPLINK);
    public static final DeferredItem<BlockItem> SUIT_DISPLAY_STAND_ITEM =
            ITEMS.registerSimpleBlockItem("suit_display_stand", ModBlocks.SUIT_DISPLAY_STAND);

    public static final DeferredItem<Item> MARK_1_CHESTPLATE = ITEMS.register("mark_1_chestplate", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> MARK_2_CHESTPLATE = ITEMS.register("mark_2_chestplate", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> MARK_3_CHESTPLATE = ITEMS.register("mark_3_chestplate", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> MARK_5_CHESTPLATE = ITEMS.register("mark_5_chestplate", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> MARK_6_CHESTPLATE = ITEMS.register("mark_6_chestplate", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> MARK_7_CHESTPLATE = ITEMS.register("mark_7_chestplate", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> MARK_17_CHESTPLATE = ITEMS.register("mark_17_chestplate", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> MARK_33_CHESTPLATE = ITEMS.register("mark_33_chestplate", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> MARK_42_CHESTPLATE = ITEMS.register("mark_42_chestplate", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> MARK_44_CHESTPLATE = ITEMS.register("mark_44_chestplate", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> MARK_45_CHESTPLATE = ITEMS.register("mark_45_chestplate", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> MARK_46_CHESTPLATE = ITEMS.register("mark_46_chestplate", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> MARK_50_CHESTPLATE = ITEMS.register("mark_50_chestplate", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> MARK_85_CHESTPLATE = ITEMS.register("mark_85_chestplate", () -> new Item(new Item.Properties().stacksTo(1)));

    private ModItems() {}
}
