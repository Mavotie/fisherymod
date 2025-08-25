package com.chicken.fisherymod.items;

import com.chicken.fisherymod.FisheryMod;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemFood;

public enum FoodItems {
    // Define your food items here with their properties
    RAW_CRAB_CLAW("Raw Crab Claw", "raw_crab_claw", 1, 0.3f, false),
    COOKED_CRAB_CLAW("Cooked Crab Claw", "cooked_crab_claw", 3, 0.6f, false),

    CANNED_CRAB("Canned Crab", "canned_crab",4,0.7f,false);

    private final String displayName;
    private final String registryName;
    private final int healAmount;
    private final float saturation;
    private final boolean isWolfFood;
    private Item item; // Store the created item

    FoodItems(String displayName, String registryName, int healAmount, float saturation, boolean isWolfFood) {
        this.displayName = displayName;
        this.registryName = registryName;
        this.healAmount = healAmount;
        this.saturation = saturation;
        this.isWolfFood = isWolfFood;
    }

    /**
     * Creates and returns the ItemFood instance for this food item
     */
    public Item createItem() {
        if (item == null) {
            item = new ItemFood(healAmount, saturation, isWolfFood) {
                @Override
                public String getItemStackDisplayName(net.minecraft.item.ItemStack stack) {
                    return displayName;
                }
            };

            item.setRegistryName(FisheryMod.MODID, registryName);
            item.setUnlocalizedName(FisheryMod.MODID + "." + registryName);
            item.setCreativeTab(CreativeTabs.FOOD); // Put food items in food tab
        }
        return item;
    }

    /**
     * Gets the created item (call createItem() first!)
     */
    public Item getItem() {
        if (item == null) {
            return createItem();
        }
        return item;
    }

    // Getters for properties
    public String getDisplayName() { return displayName; }
    public String getRegistryName() { return registryName; }
    public int getHealAmount() { return healAmount; }
    public float getSaturation() { return saturation; }
    public boolean isWolfFood() { return isWolfFood; }

    /**
     * Get all food items as an array of Items for registration
     */
    public static Item[] getAllItems() {
        Item[] items = new Item[values().length];
        for (int i = 0; i < values().length; i++) {
            items[i] = values()[i].createItem();
        }
        return items;
    }
}

