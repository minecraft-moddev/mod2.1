package com.metrocraft.ironforge.client;

import com.metrocraft.ironforge.IronForgeMod;
import com.metrocraft.ironforge.server.ArmorControlHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderGuiEvent;

@EventBusSubscriber(modid = IronForgeMod.MOD_ID, value = Dist.CLIENT)
public final class JarvisHudOverlay {
    public static boolean maskOpen = true;
    private static float visorProgress = 1.0f;

    @SubscribeEvent
    public static void onRenderGui(RenderGuiEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) return;

        ArmorControlHandler.SuitRuntime rt = ArmorControlHandler.get(mc.player);
        GuiGraphics gg = event.getGuiGraphics();
        int w = gg.guiWidth();
        int h = gg.guiHeight();

        // Smooth animated faceplate visor slide
        float target = maskOpen ? 1.0f : 0.0f;
        visorProgress += (target - visorProgress) * 0.14f;

        // 10-second Arc Reactor removal dim screen blackout
        if (rt.arcDimTicks > 0) {
            float alpha = Math.min(0.88f, (rt.arcDimTicks / (float) ArmorControlHandler.ARC_REMOVAL_TICKS) * 0.9f + 0.25f);
            int argb = ((int) (alpha * 255) << 24);
            gg.fill(0, 0, w, h, argb);
            gg.drawCenteredString(mc.font, "ARC REACTOR OFFLINE — " + ((rt.arcDimTicks + 19) / 20) + "s", w / 2, h / 2, 0xFFF59E0B);
            return;
        }

        if (visorProgress < 0.05f) return;

        int color = rt.jarvisOnline ? 0xAA38BDF8 : 0xAAEF4444;
        // Minimal low-memory corner bracket telemetry
        gg.fill(16, 16, 76, 18, color);
        gg.fill(16, 16, 18, 60, color);
        gg.fill(w - 76, 16, w - 16, 18, color);
        gg.fill(w - 18, 16, w - 16, 60, color);

        gg.drawString(mc.font, rt.jarvisOnline ? "JARVIS ONLINE" : "JARVIS OFFLINE", 24, 24, color, true);
        gg.drawString(mc.font, "PWR: " + rt.battery + " EU", 24, 36, 0xFFE2E8F0, true);
        if (rt.despawnTicks > 0) {
            int s = rt.despawnTicks / 20;
            gg.drawString(mc.font, String.format("DESPAWN: %d:%02d", s / 60, s % 60), 24, 48, 0xFFF59E0B, true);
        }
    }

    private JarvisHudOverlay() {}
}
