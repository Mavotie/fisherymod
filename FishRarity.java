package com.chicken.fisherymod.fish;

import net.minecraft.util.text.TextFormatting;

public enum FishRarity {
    COMMON("Common", TextFormatting.WHITE, 50),      // 50% spawn chance in nests
    UNCOMMON("Uncommon", TextFormatting.GREEN, 25),  // 25% spawn chance in nests
    RARE("Rare", TextFormatting.BLUE, 15),           // 15% spawn chance in nests
    EPIC("Epic", TextFormatting.DARK_PURPLE, 8),     // 8% spawn chance in nests
    LEGENDARY("Legendary", TextFormatting.GOLD, 2);  // 2% spawn chance in nests

    private final String displayName;
    private final TextFormatting color;
    private final int spawnWeight; // Used for weighted random selection

    FishRarity(String displayName, TextFormatting color, int spawnWeight) {
        this.displayName = displayName;
        this.color = color;
        this.spawnWeight = spawnWeight;
    }

    public String getDisplayName() {
        return displayName;
    }

    public TextFormatting getColor() {
        return color;
    }

    public int getSpawnWeight() {
        return spawnWeight;
    }
}
