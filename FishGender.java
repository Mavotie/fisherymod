package com.chicken.fisherymod.fish;

import net.minecraft.util.text.TextFormatting;
import java.util.Random;

public enum FishGender {
    MALE("Male", "♂", TextFormatting.BLUE),
    FEMALE("Female", "♀", TextFormatting.LIGHT_PURPLE);

    private final String displayName;
    private final String symbol;
    private final TextFormatting color;

    FishGender(String displayName, String symbol, TextFormatting color) {
        this.displayName = displayName;
        this.symbol = symbol;
        this.color = color;
    }

    // Get a random gender (50/50 split)
    public static FishGender getRandomGender(Random random) {
        return random.nextBoolean() ? MALE : FEMALE;
    }

    // Check if two fish can breed (must be opposite genders)
    public static boolean canBreed(FishGender gender1, FishGender gender2) {
        return gender1 != gender2;
    }

    // Get the opposite gender
    public FishGender getOpposite() {
        return this == MALE ? FEMALE : MALE;
    }

    // Getters
    public String getDisplayName() { return displayName; }
    public String getSymbol() { return symbol; }
    public TextFormatting getColor() { return color; }

    // Formatted display with color and symbol
    public String getFormattedDisplay() {
        return color + symbol + " " + displayName;
    }
}