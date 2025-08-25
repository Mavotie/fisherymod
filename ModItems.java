package com.chicken.fisherymod.items;

import com.chicken.fisherymod.fish.FishSpecies;
import com.chicken.fisherymod.FisheryMod;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraftforge.event.RegistryEvent;
import com.chicken.fisherymod.fuel.BubbleFuel;

public class ModItems {

    // Fish items (existing)
    public static Item GUPPY = new Fish(FishSpecies.GUPPY);
    public static Item CLOWNFISH = new Fish(FishSpecies.CLOWNFISH);
    public static Item BLUEGILL = new Fish(FishSpecies.BLUEGILL);
    public static Item GOLDFISH = new Fish(FishSpecies.GOLDFISH);
    public static Item DUNGENESS_CRAB = new Fish(FishSpecies.DUNGENESS_CRAB);
    public static Item ANGELFISH = new Fish(FishSpecies.ANGELFISH);
    public static Item BLUE_CRAB = new Fish(FishSpecies.BLUE_CRAB);
    public static Item RED_CRAB = new Fish(FishSpecies.RED_CRAB);
    public static Item ROCK_CRAB = new Fish(FishSpecies.ROCK_CRAB);
    public static Item ARCTIC_CRAB = new Fish(FishSpecies.ARCTIC_CRAB);
    public static Item ALBINO_CRAB = new Fish(FishSpecies.ALBINO_CRAB);
    public static Item FIDDLER_CRAB = new Fish(FishSpecies.FIDDLER_CRAB);
    public static Item MUD_CRAB = new Fish(FishSpecies.MUD_CRAB);
    public static Item BLUER_CRAB = new Fish(FishSpecies.BLUER_CRAB);
    public static Item COPPER_CRAB = new Fish(FishSpecies.COPPER_CRAB);
    public static Item IRON_CRAB = new Fish(FishSpecies.IRON_CRAB);
    public static Item GOLD_CRAB = new Fish(FishSpecies.GOLD_CRAB);
    public static Item LAPIS_CRAB = new Fish(FishSpecies.LAPIS_CRAB);
    public static Item DIAMOND_CRAB = new Fish(FishSpecies.DIAMOND_CRAB);
    public static Item REDSTONE_CRAB = new Fish(FishSpecies.REDSTONE_CRAB);
    public static Item EMERALD_CRAB = new Fish(FishSpecies.EMERALD_CRAB);
    public static Item QUARTZ_CRAB = new Fish(FishSpecies.QUARTZ_CRAB);
    public static Item KING_CRAB = new Fish(FishSpecies.KING_CRAB);
    public static Item MR_KRABS = new Fish(FishSpecies.MR_KRABS);

    // Food items - accessible via the enum
    public static Item RAW_CRAB_CLAW;
    public static Item COOKED_CRAB_CLAW;
    public static Item CANNED_CRAB;


    // Bubble Fuel items - direct references for easier access
    public static Item BASIC_BUBBLE;
    public static Item ENHANCED_BUBBLE;
    public static Item ADVANCED_BUBBLE;
    public static Item SUPERIOR_BUBBLE;
    public static Item MASTER_BUBBLE;

    // Material items - Simple crafting materials
    public static Item CRAB_SHELL = createBasicItem("crab_shell", CreativeTabs.MATERIALS);


    // Advanced materials (maybe for higher tier crafting)


    /**
     * Helper method to create basic material items with minimal setup
     */
    private static Item createBasicItem(String name, CreativeTabs tab) {
        Item item = new Item();
        item.setRegistryName(FisheryMod.MODID, name);
        item.setUnlocalizedName(FisheryMod.MODID + "." + name);
        item.setCreativeTab(tab);
        return item;
    }

    // Called from main mod class registration event
    public static void registerItems(RegistryEvent.Register<Item> event) {
        // Register fish items
        event.getRegistry().registerAll(
                GUPPY,
                CLOWNFISH,
                BLUEGILL,
                GOLDFISH,
                DUNGENESS_CRAB,
                ANGELFISH,
                BLUE_CRAB,
                RED_CRAB,
                ROCK_CRAB,
                ARCTIC_CRAB,
                ALBINO_CRAB,
                FIDDLER_CRAB,
                MUD_CRAB,
                BLUER_CRAB,
                COPPER_CRAB,
                IRON_CRAB,
                GOLD_CRAB,
                LAPIS_CRAB,
                DIAMOND_CRAB,
                REDSTONE_CRAB,
                EMERALD_CRAB,
                QUARTZ_CRAB,
                KING_CRAB,
                MR_KRABS
        );

        // Register food items from enum
        event.getRegistry().registerAll(FoodItems.getAllItems());

        event.getRegistry().registerAll(BubbleFuel.getAllItems());

        // Register material items
        event.getRegistry().registerAll(

                CRAB_SHELL//,

        );

        // Initialize direct references for food items (optional, for easier access)
        RAW_CRAB_CLAW = FoodItems.RAW_CRAB_CLAW.getItem();
        COOKED_CRAB_CLAW = FoodItems.COOKED_CRAB_CLAW.getItem();
        CANNED_CRAB = FoodItems.CANNED_CRAB.getItem();

        // Initialize direct references for bubble fuels
        BASIC_BUBBLE = BubbleFuel.BASIC_BUBBLE.getItem();
        ENHANCED_BUBBLE = BubbleFuel.ENHANCED_BUBBLE.getItem();
        ADVANCED_BUBBLE = BubbleFuel.ADVANCED_BUBBLE.getItem();
        SUPERIOR_BUBBLE = BubbleFuel.SUPERIOR_BUBBLE.getItem();
        MASTER_BUBBLE = BubbleFuel.MASTER_BUBBLE.getItem();
    }
}