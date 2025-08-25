package com.chicken.fisherymod.fish;

import java.util.ArrayList;
import java.util.List;

public enum FishSpecies {

    // Base fish (found in wild nests) - each with unique drops
    GUPPY("Guppy", FishRarity.COMMON, true, FishMaterialDrops.GUPPY_DROPS),
    CLOWNFISH("Clownfish", FishRarity.COMMON, true, FishMaterialDrops.CLOWNFISH_DROPS),
    GOLDFISH("Goldfish", FishRarity.COMMON, true, FishMaterialDrops.CLOWNFISH_DROPS),
    ANGELFISH("Angelfish", FishRarity.COMMON, true, FishMaterialDrops.ANGELFISH_DROPS),
    DUNGENESS_CRAB("Dungeness Crab", FishRarity.COMMON, true, FishMaterialDrops.DUNGENESS_CRAB_DROPS),

    RED_CRAB("Red Crab", FishRarity.COMMON, true, FishMaterialDrops.RED_CRAB_DROPS),

    // Mutated fish
    BLUEGILL("Bluegill", FishRarity.RARE, false, FishMaterialDrops.BLUEGILL_DROPS),
    TROPICAL_FUSION("Tropical Fusion", FishRarity.RARE, false, FishMaterialDrops.CLOWNFISH_DROPS),
    RAINBOW_FISH("Rainbow Fish", FishRarity.EPIC, false, FishMaterialDrops.CLOWNFISH_DROPS), // * means all dye colors
    GOLDEN_ANGEL("Golden Angel", FishRarity.LEGENDARY, false, FishMaterialDrops.GOLDEN_ANGEL_DROPS),

    // Mutated Crabs
    BLUE_CRAB("Blue Crab", FishRarity.COMMON, false, FishMaterialDrops.BLUE_CRAB_DROPS),
    ROCK_CRAB("Rock Crab", FishRarity.COMMON, false, FishMaterialDrops.ROCK_CRAB_DROPS),
    ARCTIC_CRAB("Arctic Crab", FishRarity.UNCOMMON, false, FishMaterialDrops.ARCTIC_CRAB_DROPS),
    ALBINO_CRAB("Albino Crab", FishRarity.LEGENDARY, false, FishMaterialDrops.ALBINO_CRAB_DROPS),
    FIDDLER_CRAB("Fiddler Crab", FishRarity.UNCOMMON, false, FishMaterialDrops.FIDDLER_CRAB_DROPS),
    MUD_CRAB("Mud Crab", FishRarity.RARE, false, FishMaterialDrops.MUD_CRAB_DROPS),
    BLUER_CRAB("Bluer Crab", FishRarity.EPIC, false, FishMaterialDrops.BLUER_CRAB_DROPS),
    COPPER_CRAB("Copper Crab", FishRarity.UNCOMMON, false, FishMaterialDrops.BLUE_CRAB_DROPS),
    IRON_CRAB("Iron Crab", FishRarity.RARE, false, FishMaterialDrops.IRON_CRAB_DROPS),
    GOLD_CRAB("Gold Crab", FishRarity.RARE, false, FishMaterialDrops.GOLD_CRAB_DROPS),
    LAPIS_CRAB("Lapis Crab", FishRarity.RARE, false, FishMaterialDrops.LAPIS_CRAB_DROPS),
    DIAMOND_CRAB("Diamond Crab", FishRarity.EPIC, false, FishMaterialDrops.DIAMOND_CRAB_DROPS),
    REDSTONE_CRAB("Redstone Crab", FishRarity.RARE, false, FishMaterialDrops.REDSTONE_CRAB_DROPS),
    EMERALD_CRAB("Emerald Crab", FishRarity.EPIC, false, FishMaterialDrops.EMERALD_CRAB_DROPS),
    QUARTZ_CRAB("Quartz Crab", FishRarity.RARE, false, FishMaterialDrops.QUARTZ_CRAB_DROPS),
    KING_CRAB("King Crab", FishRarity.LEGENDARY, false, FishMaterialDrops.CLOWNFISH_DROPS),
    MR_KRABS("MR.Krabs", FishRarity.LEGENDARY, false, FishMaterialDrops.CLOWNFISH_DROPS);


    private final String displayName;
    private final FishRarity rarity;
    private final boolean canSpawnWild;
    private final FishMaterialDrops materialDrops;
    private static List<BreedingRecipe> breedingRecipes;

    FishSpecies(String displayName, FishRarity rarity, boolean canSpawnWild, FishMaterialDrops materialDrops) {
        this.displayName = displayName;
        this.rarity = rarity;
        this.canSpawnWild = canSpawnWild;
        this.materialDrops = materialDrops;
    }

    // Get the material drops for this fish species
    public FishMaterialDrops getMaterialDrops() {
        return materialDrops;
    }

    // Initialize breeding recipes (called once during mod initialization)
    public static void initializeBreedingRecipes() {
        breedingRecipes = new ArrayList<>();

        // Breeding recipes
        breedingRecipes.add(new BreedingRecipe(GUPPY, CLOWNFISH, BLUEGILL, 15)); // 15% chance
        breedingRecipes.add(new BreedingRecipe(GUPPY, GOLDFISH, TROPICAL_FUSION, 8)); // 8% chance
        breedingRecipes.add(new BreedingRecipe(ANGELFISH, GOLDFISH, GOLDEN_ANGEL, 5)); // 5% chance
        breedingRecipes.add(new BreedingRecipe(BLUEGILL, TROPICAL_FUSION, RAINBOW_FISH, 3)); // 3% chance

        //Crab Lines
        breedingRecipes.add(new BreedingRecipe(DUNGENESS_CRAB,RED_CRAB,BLUE_CRAB,20));
        breedingRecipes.add(new BreedingRecipe(DUNGENESS_CRAB,BLUE_CRAB,ROCK_CRAB,15));
        breedingRecipes.add(new BreedingRecipe(BLUE_CRAB,ROCK_CRAB,ARCTIC_CRAB,15));
        breedingRecipes.add(new BreedingRecipe(ARCTIC_CRAB,DUNGENESS_CRAB,ALBINO_CRAB,1));
        breedingRecipes.add(new BreedingRecipe(ROCK_CRAB,DUNGENESS_CRAB,FIDDLER_CRAB,20));
        breedingRecipes.add(new BreedingRecipe(ROCK_CRAB,ARCTIC_CRAB,MUD_CRAB,12));
        breedingRecipes.add(new BreedingRecipe(BLUE_CRAB,BLUE_CRAB,BLUER_CRAB,4));
        breedingRecipes.add(new BreedingRecipe(ROCK_CRAB,ROCK_CRAB,COPPER_CRAB,10));
        breedingRecipes.add(new BreedingRecipe(COPPER_CRAB,COPPER_CRAB,IRON_CRAB,10));
        breedingRecipes.add(new BreedingRecipe(IRON_CRAB,IRON_CRAB,GOLD_CRAB,7));
        breedingRecipes.add(new BreedingRecipe(BLUER_CRAB,ROCK_CRAB,LAPIS_CRAB,15));
        breedingRecipes.add(new BreedingRecipe(LAPIS_CRAB,GOLD_CRAB,DIAMOND_CRAB,5));
        breedingRecipes.add(new BreedingRecipe(ROCK_CRAB,RED_CRAB,REDSTONE_CRAB,7));
        breedingRecipes.add(new BreedingRecipe(DIAMOND_CRAB,REDSTONE_CRAB,EMERALD_CRAB,5));
        breedingRecipes.add(new BreedingRecipe(ALBINO_CRAB,ROCK_CRAB,QUARTZ_CRAB,25));
        breedingRecipes.add(new BreedingRecipe(DIAMOND_CRAB,EMERALD_CRAB,KING_CRAB,3));
        breedingRecipes.add(new BreedingRecipe(EMERALD_CRAB,GOLD_CRAB,MR_KRABS,3));
    }

    // Get possible offspring from breeding two fish species
    public static List<BreedingResult> getPossibleOffspring(FishSpecies parent1, FishSpecies parent2) {
        List<BreedingResult> results = new ArrayList<>();

        if (breedingRecipes == null) {
            initializeBreedingRecipes();
        }

        for (BreedingRecipe recipe : breedingRecipes) {
            if (recipe.matches(parent1, parent2)) {
                results.add(new BreedingResult(recipe.getOffspring(), recipe.getChance()));
            }
        }

        return results;
    }

    // Get all fish that can spawn in wild nests
    public static List<FishSpecies> getWildFish() {
        List<FishSpecies> wildFish = new ArrayList<>();
        for (FishSpecies species : values()) {
            if (species.canSpawnWild) {
                wildFish.add(species);
            }
        }
        return wildFish;
    }

    // Getters
    public String getDisplayName() { return displayName; }
    public FishRarity getRarity() { return rarity; }
    public boolean canSpawnWild() { return canSpawnWild; }
    public String getName() { return name().toLowerCase(); } // For registry names

    // Helper classes
    public static class BreedingRecipe {
        private final FishSpecies parent1;
        private final FishSpecies parent2;
        private final FishSpecies offspring;
        private final int chancePercent;

        public BreedingRecipe(FishSpecies parent1, FishSpecies parent2, FishSpecies offspring, int chancePercent) {
            this.parent1 = parent1;
            this.parent2 = parent2;
            this.offspring = offspring;
            this.chancePercent = chancePercent;
        }

        public boolean matches(FishSpecies p1, FishSpecies p2) {
            return (parent1 == p1 && parent2 == p2) || (parent1 == p2 && parent2 == p1);
        }

        public FishSpecies getOffspring() { return offspring; }
        public int getChance() { return chancePercent; }
    }

    public static class BreedingResult {
        private final FishSpecies offspring;
        private final int chancePercent;

        public BreedingResult(FishSpecies offspring, int chancePercent) {
            this.offspring = offspring;
            this.chancePercent = chancePercent;
        }

        public FishSpecies getOffspring() { return offspring; }
        public int getChancePercent() { return chancePercent; }
    }
}