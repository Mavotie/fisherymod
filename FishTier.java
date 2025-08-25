package com.chicken.fisherymod.fish;

import net.minecraft.util.text.TextFormatting;
import java.util.Random;

public enum FishTier {
    D("D", 2, 2, false, 0, TextFormatting.WHITE),
    C("C", 3, 2, false, 1, TextFormatting.GREEN),
    B("B", 3, 3, false, 2, TextFormatting.BLUE),
    A("A", 4, 3, false, 3, TextFormatting.GOLD), // Using GOLD instead of orange for better visibility
    S("S", 5, 4, true, 4, TextFormatting.AQUA); // AQUA is cyan

    private final String displayTier;
    private final int materialOutput;
    private final int producedOffspring;
    private final boolean isShiny;
    private final int tierLevel; // Numerical value for calculations
    private final TextFormatting color;

    FishTier(String displayTier, int materialOutput, int producedOffspring, boolean isShiny, int tierLevel, TextFormatting color) {
        this.displayTier = displayTier;
        this.materialOutput = materialOutput;
        this.producedOffspring = producedOffspring;
        this.isShiny = isShiny;
        this.tierLevel = tierLevel;
        this.color = color;
    }

    // Calculate the tier of offspring based on parent tiers
    public static FishTier calculateOffspringTier(FishTier parent1, FishTier parent2, Random random) {
        // Base tier is the higher of the two parents (instead of average)
        // This prevents easy tier regression
        int baseTier = Math.max(parent1.tierLevel, parent2.tierLevel);

        // Calculate tier upgrade chance based on parent tiers
        int maxParentTier = Math.max(parent1.tierLevel, parent2.tierLevel);
        int minParentTier = Math.min(parent1.tierLevel, parent2.tierLevel);

        // Higher chance of tier increase if both parents are high tier
        double tierUpChance = calculateTierUpChance(maxParentTier, minParentTier);

        // Much lower chance of tier regression (only 2% instead of 5%)
        double tierDownChance = calculateTierDownChance(maxParentTier, minParentTier);

        // Roll for tier changes
        double roll = random.nextDouble() * 100;

        if (roll < tierUpChance && baseTier < 4) {
            // Tier up
            baseTier++;
        } else if (roll > (100 - tierDownChance) && baseTier > 0) {
            // Small chance to tier down
            baseTier--;
        }

        // Clamp to valid range
        baseTier = Math.max(0, Math.min(4, baseTier));

        return FishTier.values()[baseTier];
    }

    // Calculate the chance for tier increase based on parent tiers (improved rates)
    private static double calculateTierUpChance(int maxParentTier, int minParentTier) {
        // Base chances for tier increase (improved from original)
        if (maxParentTier == 4 && minParentTier == 4) {
            return 0; // Two S-tier fish can't go higher
        } else if (maxParentTier == 3 && minParentTier == 3) {
            return 35; // Two A-tier: 35% chance for S-tier (was 25%)
        } else if (maxParentTier == 3 && minParentTier >= 2) {
            return 25; // A + B/A: 25% chance (was 15%)
        } else if (maxParentTier == 3 && minParentTier == 1) {
            return 15; // A + C: 15% chance (was 8%)
        } else if (maxParentTier == 3 && minParentTier == 0) {
            return 8;  // A + D: 8% chance (was 3%)
        } else if (maxParentTier == 2 && minParentTier == 2) {
            return 30; // Two B-tier: 30% chance for A-tier (was 20%)
        } else if (maxParentTier == 2 && minParentTier >= 1) {
            return 20; // B + C/B: 20% chance (was 12%)
        } else if (maxParentTier == 2 && minParentTier == 0) {
            return 10; // B + D: 10% chance (was 5%)
        } else if (maxParentTier == 1 && minParentTier == 1) {
            return 25; // Two C-tier: 25% chance for B-tier (was 15%)
        } else if (maxParentTier == 1 && minParentTier == 0) {
            return 15; // C + D: 15% chance (was 8%)
        } else if (maxParentTier == 0 && minParentTier == 0) {
            return 20; // Two D-tier: 20% chance for C-tier (was 10%)
        }

        return 0; // Default: no tier increase
    }

    // Calculate the chance for tier decrease (much lower chances)
    private static double calculateTierDownChance(int maxParentTier, int minParentTier) {
        // Only allow tier regression in very specific circumstances

        // If there's a huge tier gap, small chance of regression
        int tierGap = maxParentTier - minParentTier;

        if (tierGap >= 3) {
            return 3; // 3% chance if parents are 3+ tiers apart (e.g., S + D)
        } else if (tierGap >= 2) {
            return 1.5; // 1.5% chance if parents are 2 tiers apart (e.g., A + D)
        } else {
            return 0.5; // 0.5% chance for same or close tiers
        }
    }

    // Get a random starting tier for wild fish (all start at D-tier)
    public static FishTier getRandomWildTier(Random random) {
        return D; // All wild fish start at D-tier
    }

    // Getters
    public String getDisplayTier() { return displayTier; }
    public int getMaterialOutput() { return materialOutput; }
    public int getProducedOffspring() { return producedOffspring; }
    public boolean isShiny() { return isShiny; }
    public int getTierLevel() { return tierLevel; }
    public TextFormatting getColor() { return color; }

    // Get formatted display name with color
    public String getFormattedDisplayTier() {
        return color + displayTier + TextFormatting.RESET;
    }

    // Get next tier (for display/progression info)
    public FishTier getNextTier() {
        if (tierLevel < 4) {
            return FishTier.values()[tierLevel + 1];
        }
        return this; // S-tier is max
    }

    // Check if this tier can be upgraded
    public boolean canUpgrade() {
        return tierLevel < 4;
    }
}