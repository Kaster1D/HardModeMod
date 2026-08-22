package com.hardmode.handler;

import com.hardmode.HardmodeMod;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;

public class LootModifier {

    private static final double LOOT_MULTIPLIER = 2.0;

    public static void register() {
    }

    public static List<ItemStack> getEnhancedDrops(List<ItemStack> originalDrops, Entity killer) {
        if (!HardmodeMod.hardmodeActive) return originalDrops;

        List<ItemStack> enhancedDrops = new ArrayList<>();

        for (ItemStack drop : originalDrops) {
            ItemStack newDrop = drop.copy();

            int newCount = (int) (drop.getCount() * LOOT_MULTIPLIER);
            if (newCount < 1) newCount = 1;
            if (newCount > 64) newCount = 64;
            newDrop.setCount(newCount);

            enhancedDrops.add(newDrop);

            if (Math.random() < 0.15) {
                ItemStack bonus = drop.copy();
                bonus.setCount(1);
                enhancedDrops.add(bonus);
            }
        }

        return enhancedDrops;
    }

    public static int multiplyChestLoot(int originalCount) {
        if (!HardmodeMod.hardmodeActive) return originalCount;
        return (int) (originalCount * 1.5);
    }
}
