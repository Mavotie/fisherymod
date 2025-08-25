package com.chicken.fisherymod.fish;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class FishMaterialDrops {
    private final List<WeightedDrop> drops;

    public FishMaterialDrops(WeightedDrop... drops) {
        this.drops = new ArrayList<>();
        for (WeightedDrop drop : drops) {
            this.drops.add(drop);
        }
    }

    // Constructor for backward compatibility with old string array system
    public FishMaterialDrops(String... dropIds) {
        this.drops = new ArrayList<>();
        int equalWeight = 100 / dropIds.length; // Equal distribution
        for (String dropId : dropIds) {
            this.drops.add(new WeightedDrop(dropId, equalWeight));
        }
    }

    /**
     * Returns a random drop from this pool as an ItemStack based on weights
     */
    public ItemStack getRandomDrop(Random rand, int quantity) {
        if (drops.isEmpty()) return ItemStack.EMPTY;

        // Calculate total weight
        int totalWeight = 0;
        for (WeightedDrop drop : drops) {
            totalWeight += drop.weight;
        }

        // Roll for random selection
        int roll = rand.nextInt(totalWeight);
        int currentWeight = 0;

        for (WeightedDrop drop : drops) {
            currentWeight += drop.weight;
            if (roll < currentWeight) {
                Item item = getItemFromId(drop.itemId);
                if (item != null) {
                    return new ItemStack(item, quantity);
                }
            }
        }

        return ItemStack.EMPTY;
    }

    /**
     * Returns a random drop from this pool (single item)
     */
    public ItemStack getRandomDrop(Random rand) {
        return getRandomDrop(rand, 1);
    }

    /**
     * Get all possible drops as ItemStacks
     */
    public ItemStack[] getAllDrops() {
        return drops.stream()
                .map(drop -> getItemFromId(drop.itemId))
                .filter(item -> item != null)
                .map(item -> new ItemStack(item))
                .toArray(ItemStack[]::new);
    }

    private Item getItemFromId(String itemId) {
        try {
            ResourceLocation location = new ResourceLocation(itemId);
            return ForgeRegistries.ITEMS.getValue(location);
        } catch (Exception e) {
            System.err.println("Warning: Could not find item with ID: " + itemId);
            return null;
        }
    }

    public List<WeightedDrop> getDrops() {
        return drops;
    }

    // Helper class for weighted drops
    public static class WeightedDrop {
        public final String itemId;
        public final int weight;

        public WeightedDrop(String itemId, int weight) {
            this.itemId = itemId;
            this.weight = weight;
        }
    }

    // Example drop pools with weights - you can customize these per fish species
    public static final FishMaterialDrops GUPPY_DROPS = new FishMaterialDrops(
            new WeightedDrop("minecraft:fish", 60),              // 60% chance - Raw Fish
            new WeightedDrop("fisherymod:small_scales", 30),     // 30% chance - Small scales
            new WeightedDrop("fisherymod:tiny_pearl", 10)        // 10% chance - Tiny pearl
    );

    public static final FishMaterialDrops CLOWNFISH_DROPS = new FishMaterialDrops(
            new WeightedDrop("minecraft:fish", 50),              // 50% chance - Raw Fish
            new WeightedDrop("fisherymod:orange_scales", 35),    // 35% chance - Orange scales
            new WeightedDrop("fisherymod:coral_fragment", 15)    // 15% chance - Coral fragment
    );

    public static final FishMaterialDrops ANGELFISH_DROPS = new FishMaterialDrops(
            new WeightedDrop("minecraft:fish", 90),              // 45% chance - Raw Fish
            new WeightedDrop("minecraft:feather", 10)            // 10% chance - Feather
    );

    public static final FishMaterialDrops DUNGENESS_CRAB_DROPS = new FishMaterialDrops(
            new WeightedDrop("minecraft:fish", 40),       // 50% chance - Crab shell
            new WeightedDrop("fisherymod:raw_crab_claw", 30),        // 25% chance - Crab claw
            new WeightedDrop("fisherymod:crab_shell", 20),              // 24% chance - Fish (crab meat)
            new WeightedDrop("minecraft:spider_eye", 10)          // 1% chance - Slimeball
    );

    // Rare/Mutated fish drops
    public static final FishMaterialDrops BLUEGILL_DROPS = new FishMaterialDrops(
            new WeightedDrop("minecraft:fish", 40),              // 40% chance - Raw Fish
            new WeightedDrop("fisherymod:blue_scales", 30),      // 30% chance - Blue scales
            new WeightedDrop("fisherymod:lake_pearl", 20),       // 20% chance - Lake pearl
            new WeightedDrop("minecraft:lapis_lazuli", 10)       // 10% chance - Lapis lazuli
    );

    public static final FishMaterialDrops GOLDEN_ANGEL_DROPS = new FishMaterialDrops(
            new WeightedDrop("fisherymod:golden_scales", 40),    // 40% chance - Golden scales
            new WeightedDrop("fisherymod:divine_pearl", 30),     // 30% chance - Divine pearl
            new WeightedDrop("minecraft:gold_nugget", 25),       // 25% chance - Gold nugget
            new WeightedDrop("minecraft:nether_star", 5)         // 5% chance - Nether star
    );

    // Additional fish species drops
    public static final FishMaterialDrops GOLDFISH_DROPS = new FishMaterialDrops(
            new WeightedDrop("minecraft:fish", 50),              // 50% chance - Raw Fish
            new WeightedDrop("fisherymod:golden_scales", 30),    // 30% chance - Golden scales
            new WeightedDrop("fisherymod:wish_pearl", 15),       // 15% chance - Wish pearl
            new WeightedDrop("minecraft:gold_nugget", 5)         // 5% chance - Gold nugget
    );

    public static final FishMaterialDrops TROPICAL_FUSION_DROPS = new FishMaterialDrops(
            new WeightedDrop("minecraft:fish", 35),              // 35% chance - Raw Fish
            new WeightedDrop("fisherymod:fusion_scales", 25),    // 25% chance - Fusion scales
            new WeightedDrop("fisherymod:tropical_essence", 20), // 20% chance - Tropical essence
            new WeightedDrop("minecraft:prismarine_shard", 15),  // 15% chance - Prismarine shard
            new WeightedDrop("minecraft:dye:1", 3),              // 3% chance - Red dye
            new WeightedDrop("minecraft:dye:11", 2)              // 2% chance - Yellow dye
    );

    public static final FishMaterialDrops RAINBOW_FISH_DROPS = new FishMaterialDrops(
            new WeightedDrop("fisherymod:rainbow_scales", 30),   // 30% chance - Rainbow scales
            new WeightedDrop("fisherymod:prismatic_pearl", 25),  // 25% chance - Prismatic pearl
            new WeightedDrop("minecraft:fish", 20),              // 20% chance - Raw Fish
            new WeightedDrop("minecraft:dye:1", 5),              // 5% chance each for various dyes
            new WeightedDrop("minecraft:dye:2", 5),              // Green dye
            new WeightedDrop("minecraft:dye:4", 5),              // Blue dye
            new WeightedDrop("minecraft:dye:11", 5),             // Yellow dye
            new WeightedDrop("minecraft:dye:5", 5)               // Purple dye
    );

    public static final FishMaterialDrops BLUE_CRAB_DROPS = new FishMaterialDrops(
            new WeightedDrop("minecraft:fish", 40),
            new WeightedDrop("fisherymod:raw_crab_claw", 30),
            new WeightedDrop("fisherymod:crab_shell", 20),
            new WeightedDrop("minecraft:spider_eye", 5),
            new WeightedDrop("minecraft:lapis_lazuli",5)
    );

    public static final FishMaterialDrops RED_CRAB_DROPS = new FishMaterialDrops(
            new WeightedDrop("minecraft:fish", 40),
            new WeightedDrop("fisherymod:raw_crab_claw", 30),
            new WeightedDrop("fisherymod:crab_shell", 20),
            new WeightedDrop("minecraft:spider_eye", 5),
            new WeightedDrop("minecraft:dye:1",5)
    );
    public static final FishMaterialDrops ROCK_CRAB_DROPS = new FishMaterialDrops(
            new WeightedDrop("minecraft:cobblestone", 40),
            new WeightedDrop("fisherymod:raw_crab_claw", 35),
            new WeightedDrop("fisherymod:crab_shell", 20),
            new WeightedDrop("minecraft:spider_eye", 5)
    );

    public static final FishMaterialDrops ARCTIC_CRAB_DROPS = new FishMaterialDrops(
            new WeightedDrop("minecraft:snowball", 40),
            new WeightedDrop("fisherymod:raw_crab_claw", 20),
            new WeightedDrop("fisherymod:crab_shell", 10),
            new WeightedDrop("minecraft:spider_eye", 10),
            new WeightedDrop("minecraft:ice", 10),
            new WeightedDrop("minecraft:spider_eye", 10)
    );
    public static final FishMaterialDrops ALBINO_CRAB_DROPS = new FishMaterialDrops(
            new WeightedDrop("minecraft:dye", 40),
            new WeightedDrop("fisherymod:raw_albino_crab_claw", 35),
            new WeightedDrop("fisherymod:crab_shell", 20),
            new WeightedDrop("minecraft:spider_eye", 5)
    );
    public static final FishMaterialDrops FIDDLER_CRAB_DROPS = new FishMaterialDrops(
            new WeightedDrop("fisherymod:raw_crab_claw", 59),
            new WeightedDrop("fisherymod:crab_shell", 40),
            new WeightedDrop("minecraft:noteblock",1)
    );
    public static final FishMaterialDrops MUD_CRAB_DROPS = new FishMaterialDrops(
            new WeightedDrop("minecraft:dirt", 44),
            new WeightedDrop("fisherymod:raw_crab_claw", 35),
            new WeightedDrop("fisherymod:crab_shell", 20),
            new WeightedDrop("minecraft:grass", 1)
    );
    public static final FishMaterialDrops BLUER_CRAB_DROPS = new FishMaterialDrops(
            new WeightedDrop("minecraft:fish", 40),
            new WeightedDrop("fisherymod:raw_crab_claw", 30),
            new WeightedDrop("fisherymod:crab_shell", 20),
            new WeightedDrop("minecraft:lapis_lazuli",10)
    );
    public static final FishMaterialDrops IRON_CRAB_DROPS = new FishMaterialDrops(
            new WeightedDrop("minecraft:iron_nugget", 45),
            new WeightedDrop("fisherymod:raw_crab_claw",30),
            new WeightedDrop("fisherymod:crab_shell", 20),
            new WeightedDrop("minecraft:iron_ingot",5)
    );
    public static final FishMaterialDrops GOLD_CRAB_DROPS = new FishMaterialDrops(
            new WeightedDrop("minecraft:gold_nugget", 45),
            new WeightedDrop("fisherymod:raw_crab_claw",30),
            new WeightedDrop("fisherymod:crab_shell", 20),
            new WeightedDrop("minecraft:gold_ingot",5)
    );
    public static final FishMaterialDrops LAPIS_CRAB_DROPS = new FishMaterialDrops(
            new WeightedDrop("minecraft:fish", 30),
            new WeightedDrop("fisherymod:raw_crab_claw", 25),
            new WeightedDrop("fisherymod:crab_shell", 20),
            new WeightedDrop("minecraft:lapis_lazuli",25)
    );
    public static final FishMaterialDrops DIAMOND_CRAB_DROPS = new FishMaterialDrops(
            new WeightedDrop("minecraft:fish", 40),
            new WeightedDrop("fisherymod:raw_crab_claw", 35),
            new WeightedDrop("fisherymod:crab_shell", 24),
            new WeightedDrop("minecraft:diamond",1)
    );
    public static final FishMaterialDrops EMERALD_CRAB_DROPS = new FishMaterialDrops(
            new WeightedDrop("minecraft:fish", 40),
            new WeightedDrop("fisherymod:raw_crab_claw", 35),
            new WeightedDrop("fisherymod:crab_shell", 24),
            new WeightedDrop("minecraft:emerald",1)
    );
    public static final FishMaterialDrops REDSTONE_CRAB_DROPS = new FishMaterialDrops(
            new WeightedDrop("fisherymod:raw_crab_claw", 25),
            new WeightedDrop("fisherymod:crab_shell", 25),
            new WeightedDrop("minecraft:redstone",50)
    );
    public static final FishMaterialDrops QUARTZ_CRAB_DROPS = new FishMaterialDrops(
            new WeightedDrop("fisherymod:raw_crab_claw", 25),
            new WeightedDrop("fisherymod:crab_shell", 25),
            new WeightedDrop("minecraft:quartz",50)
    );
}