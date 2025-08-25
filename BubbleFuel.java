package com.chicken.fisherymod.fuel;

import com.chicken.fisherymod.FisheryMod;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.World;
import net.minecraft.client.util.ITooltipFlag;

import java.util.List;

public enum BubbleFuel {
    BASIC_BUBBLE("Basic Bubble", "basic_bubble", 200, TextFormatting.WHITE, 1),
    ENHANCED_BUBBLE("Enhanced Bubble", "enhanced_bubble", 400, TextFormatting.GREEN, 2),
    ADVANCED_BUBBLE("Advanced Bubble", "advanced_bubble", 800, TextFormatting.BLUE, 3),
    SUPERIOR_BUBBLE("Superior Bubble", "superior_bubble", 1600, TextFormatting.AQUA, 4),
    MASTER_BUBBLE("Master Bubble", "master_bubble", 3200, TextFormatting.GOLD, 5);

    private final String displayName;
    private final String registryName;
    private final int cookTime; // Time in ticks (20 ticks = 1 second)
    private final TextFormatting color;
    private final int tier;
    private Item item;

    BubbleFuel(String displayName, String registryName, int cookTime, TextFormatting color, int tier) {
        this.displayName = displayName;
        this.registryName = registryName;
        this.cookTime = cookTime;
        this.color = color;
        this.tier = tier;
    }

    /**
     * Creates the bubble item with custom behavior
     */
    public Item createItem() {
        if (item == null) {
            item = new BubbleItem(this);
        }
        return item;
    }

    public Item getItem() {
        if (item == null) {
            return createItem();
        }
        return item;
    }

    // Getters
    public String getDisplayName() { return displayName; }
    public String getRegistryName() { return registryName; }
    public int getCookTime() { return cookTime; }
    public TextFormatting getColor() { return color; }
    public int getTier() { return tier; }

    /**
     * Get cooking time in seconds for display
     */
    public double getCookTimeInSeconds() {
        return cookTime / 20.0;
    }

    /**
     * Check if this bubble can be used for a recipe that requires a certain tier
     */
    public boolean canCookTier(int requiredTier) {
        return this.tier >= requiredTier;
    }

    /**
     * Get all bubble items as array for registration
     */
    public static Item[] getAllItems() {
        Item[] items = new Item[values().length];
        for (int i = 0; i < values().length; i++) {
            items[i] = values()[i].createItem();
        }
        return items;
    }

    /**
     * Get bubble fuel data from ItemStack
     */
    public static BubbleFuel getBubbleType(ItemStack stack) {
        if (stack.isEmpty() || !(stack.getItem() instanceof BubbleItem)) {
            return null;
        }
        return ((BubbleItem) stack.getItem()).getBubbleType();
    }

    /**
     * Check if ItemStack is a bubble fuel
     */
    public static boolean isBubbleFuel(ItemStack stack) {
        return getBubbleType(stack) != null;
    }

    /**
     * Get cook time from ItemStack
     */
    public static int getCookTime(ItemStack stack) {
        BubbleFuel bubble = getBubbleType(stack);
        return bubble != null ? bubble.getCookTime() : 0;
    }

    /**
     * Custom bubble item class
     */
    public static class BubbleItem extends Item {
        private final BubbleFuel bubbleType;

        public BubbleItem(BubbleFuel bubbleType) {
            this.bubbleType = bubbleType;
            setRegistryName(FisheryMod.MODID, bubbleType.getRegistryName());
            setUnlocalizedName(FisheryMod.MODID + "." + bubbleType.getRegistryName());
            setCreativeTab(CreativeTabs.MISC);
            setMaxStackSize(64);
        }

        public BubbleFuel getBubbleType() {
            return bubbleType;
        }

        @Override
        public void addInformation(ItemStack stack, World worldIn, List<String> tooltip, ITooltipFlag flagIn) {
            // Add tier information
            tooltip.add(bubbleType.getColor() + "Tier " + bubbleType.getTier() + " Fuel");

            // Add cook time information
            tooltip.add(TextFormatting.GRAY + "Cook Time: " + bubbleType.getCookTimeInSeconds() + "s");

            // Add usage hint
            tooltip.add(TextFormatting.DARK_GRAY + "Used to power fishery machines");
        }

        @Override
        public String getItemStackDisplayName(ItemStack stack) {
            return bubbleType.getColor() + bubbleType.getDisplayName() + TextFormatting.RESET;
        }
    }
}

/**
 * Helper class for managing bubble fuel in tile entities
 */
class BubbleFuelManager {
    private int remainingCookTime = 0;
    private int totalCookTime = 0;
    private boolean isCooking = false;

    /**
     * Try to start cooking with a bubble fuel
     */
    public boolean startCooking(ItemStack bubbleStack) {
        if (!BubbleFuel.isBubbleFuel(bubbleStack)) {
            return false;
        }

        BubbleFuel bubble = BubbleFuel.getBubbleType(bubbleStack);
        this.remainingCookTime = bubble.getCookTime();
        this.totalCookTime = bubble.getCookTime();
        this.isCooking = true;

        // Consume one bubble
        bubbleStack.shrink(1);
        return true;
    }

    /**
     * Update cooking progress (call every tick)
     * @return true if cooking cycle completed
     */
    public boolean updateCooking() {
        if (!isCooking) {
            return false;
        }

        remainingCookTime--;
        if (remainingCookTime <= 0) {
            isCooking = false;
            return true; // Cooking completed
        }
        return false; // Still cooking
    }

    /**
     * Stop cooking (if interrupted)
     */
    public void stopCooking() {
        isCooking = false;
        remainingCookTime = 0;
        totalCookTime = 0;
    }

    /**
     * Get cooking progress (0-100)
     */
    public int getCookingProgress() {
        if (totalCookTime == 0) return 0;
        return ((totalCookTime - remainingCookTime) * 100) / totalCookTime;
    }

    /**
     * Get progress for GUI bar (scaled to bar length)
     */
    public int getScaledProgress(int barLength) {
        if (totalCookTime == 0) return 0;
        return ((totalCookTime - remainingCookTime) * barLength) / totalCookTime;
    }

    // Getters
    public boolean isCooking() { return isCooking; }
    public int getRemainingCookTime() { return remainingCookTime; }
    public int getTotalCookTime() { return totalCookTime; }

    // NBT serialization methods
    public void writeToNBT(net.minecraft.nbt.NBTTagCompound compound) {
        compound.setInteger("remainingCookTime", remainingCookTime);
        compound.setInteger("totalCookTime", totalCookTime);
        compound.setBoolean("isCooking", isCooking);
    }

    public void readFromNBT(net.minecraft.nbt.NBTTagCompound compound) {
        remainingCookTime = compound.getInteger("remainingCookTime");
        totalCookTime = compound.getInteger("totalCookTime");
        isCooking = compound.getBoolean("isCooking");
    }
}