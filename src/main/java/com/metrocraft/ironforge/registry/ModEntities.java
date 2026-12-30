package com.metrocraft.ironforge.registry;

import com.metrocraft.ironforge.IronForgeMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.projectile.SmallFireball;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(Registries.ENTITY_TYPE, IronForgeMod.MOD_ID);

    // Backed by safe vanilla base classes during prototype stage so zero missing-entity crashes occur.
    public static final DeferredHolder<EntityType<?>, EntityType<SmallFireball>> REPULSOR_BOLT =
            ENTITY_TYPES.register("repulsor_bolt",
                    () -> EntityType.Builder.<SmallFireball>of(SmallFireball::new, MobCategory.MISC)
                            .sized(0.35f, 0.35f)
                            .build("repulsor_bolt"));

    public static final DeferredHolder<EntityType<?>, EntityType<ArmorStand>> SUIT_DRONE =
            ENTITY_TYPES.register("suit_drone",
                    () -> EntityType.Builder.<ArmorStand>of(ArmorStand::new, MobCategory.MISC)
                            .sized(0.6f, 1.97f)
                            .build("suit_drone"));

    private ModEntities() {}
}
