package com.metrocraft.ironforge.data;

import java.util.List;

public record SuitSpec(
        String id,
        String mark,
        String name,
        int armor,
        float toughness,
        float flightSpeed,
        int maxBattery,
        float repulsorDamage,
        float unibeamDamage,
        int maxHp,
        String hudHex
) {
    public static final List<SuitSpec> ALL_SUITS = List.of(
        new SuitSpec("mark_1", "Mark I", "Cave Prototype", 14, 1f, 0.7f, 80, 7f, 14f, 120, "#f59e0b"),
        new SuitSpec("mark_2", "Mark II", "Silver Flight Test", 16, 2f, 1.15f, 110, 9f, 18f, 140, "#38bdf8"),
        new SuitSpec("mark_3", "Mark III", "Crimson Classic", 19, 2.5f, 1.35f, 140, 12f, 24f, 180, "#38bdf8"),
        new SuitSpec("mark_5", "Mark V", "Suitcase Armor", 15, 1.5f, 1f, 95, 10f, 18f, 130, "#60a5fa"),
        new SuitSpec("mark_6", "Mark VI", "Tri-Core Reactor", 21, 3f, 1.5f, 180, 14f, 30f, 210, "#22d3ee"),
        new SuitSpec("mark_7", "Mark VII", "Battleframe", 23, 3.5f, 1.65f, 210, 16f, 32f, 240, "#38bdf8"),
        new SuitSpec("mark_17", "Mark XVII", "Heartbreaker", 24, 4f, 1.35f, 260, 15f, 46f, 260, "#67e8f9"),
        new SuitSpec("mark_33", "Mark XXXIII", "Silver Centurion", 22, 3.5f, 1.75f, 220, 18f, 34f, 230, "#38bdf8"),
        new SuitSpec("mark_42", "Mark XLII", "Prodigal Son", 20, 3f, 1.7f, 190, 15f, 29f, 200, "#7dd3fc"),
        new SuitSpec("mark_44", "Mark XLIV", "Hulkbuster (Veronica)", 34, 6f, 1.1f, 400, 24f, 52f, 520, "#f59e0b"),
        new SuitSpec("mark_45", "Mark XLV", "Hex-Plate Frame", 25, 4f, 1.9f, 250, 19f, 38f, 280, "#38bdf8"),
        new SuitSpec("mark_46", "Mark XLVI", "Civil Tactical", 26, 4f, 1.95f, 270, 20f, 40f, 300, "#60a5fa"),
        new SuitSpec("mark_50", "Mark L", "Bleeding Edge Nano", 30, 5f, 2.3f, 340, 25f, 54f, 360, "#22d3ee"),
        new SuitSpec("mark_85", "Mark LXXXV", "Apex Endgame", 36, 6.5f, 2.55f, 420, 28f, 64f, 440, "#38bdf8")
    );
}
