package com.example.forgemod;

import java.util.List;

import net.minecraft.item.Item;
import net.minecraft.item.Items;

public record Quest(String title, String dialog, Item item, int count, Item rewardItem, int rewardCount, int rewardXp) {
    public static final List<Quest> ALL = List.of(
        new Quest("Земляная работа", "Мне нужна земля для форм. Принеси 16 блоков земли.",
            Items.DIRT, 16, Items.IRON_INGOT, 4, 20),
        new Quest("Медный век", "Теперь медь. Принеси 8 медных слитков.",
            Items.COPPER_INGOT, 8, Items.GOLD_INGOT, 4, 40),
        new Quest("Алмазная проба", "Проверим твою удачу. Принеси 4 алмаза.",
            Items.DIAMOND, 4, Items.EXPERIENCE_BOTTLE, 16, 60),
        new Quest("Радуга под землёй", "Глубоко под землёй есть радужная руда. Принеси 3 радужных самоцвета.",
            ModItems.RAINBOW_GEM, 3, Items.ENCHANTED_GOLDEN_APPLE, 1, 100)
    );
}
