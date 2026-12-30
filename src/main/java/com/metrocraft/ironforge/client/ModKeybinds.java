package com.metrocraft.ironforge.client;

import com.metrocraft.ironforge.IronForgeMod;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import org.lwjgl.glfw.GLFW;

@EventBusSubscriber(modid = IronForgeMod.MOD_ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class ModKeybinds {
    public static final String CATEGORY = "key.categories.ironforge";

    public static final KeyMapping REPULSOR = new KeyMapping("key.ironforge.repulsor", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_R, CATEGORY);
    public static final KeyMapping UNIBEAM = new KeyMapping("key.ironforge.unibeam", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_U, CATEGORY);
    public static final KeyMapping MASK_TOGGLE = new KeyMapping("key.ironforge.mask", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_M, CATEGORY);
    public static final KeyMapping SECONDARY_SUIT = new KeyMapping("key.ironforge.secondary", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_H, CATEGORY);
    public static final KeyMapping LIGHTS = new KeyMapping("key.ironforge.lights", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_L, CATEGORY);
    public static final KeyMapping FLIGHT = new KeyMapping("key.ironforge.flight", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_F, CATEGORY);
    public static final KeyMapping ARC_REACTOR = new KeyMapping("key.ironforge.arc_reactor", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_J, CATEGORY);

    @SubscribeEvent
    public static void registerKeys(RegisterKeyMappingsEvent event) {
        event.register(REPULSOR);
        event.register(UNIBEAM);
        event.register(MASK_TOGGLE);
        event.register(SECONDARY_SUIT);
        event.register(LIGHTS);
        event.register(FLIGHT);
        event.register(ARC_REACTOR);
    }

    private ModKeybinds() {}
}
