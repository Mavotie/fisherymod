package com.chicken.fisherymod.items;

import com.chicken.fisherymod.FisheryMod;
import com.chicken.fisherymod.fish.FishSpecies;
import com.chicken.fisherymod.fish.FishTier;
import com.chicken.fisherymod.fish.FishGender;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.World;
import net.minecraft.client.util.ITooltipFlag;

import java.util.List;
import java.util.Random;

public class Fish extends Item {

    private final FishSpecies species;

    public Fish(FishSpecies species) {
        this.species = species;
        setRegistryName(FisheryMod.MODID, species.getName().toLowerCase());
        setUnlocalizedName(FisheryMod.MODID + "." + species.getName().toLowerCase());
        setCreativeTab(CreativeTabs.MISC);
        setHasSubtypes(true); // Enable different tiers to have different metadata
    }

    public FishSpecies getSpecies() {
        return species;
    }

    // Create a fish item with specific tier and gender
    public static ItemStack createFish(FishSpecies species, FishTier tier, FishGender gender) {
        ItemStack stack = new ItemStack(getItemForSpecies(species));
        setTier(stack, tier);
        setGender(stack, gender);
        return stack;
    }

    // Create a fish item with random gender
    public static ItemStack createFish(FishSpecies species, FishTier tier) {
        return createFish(species, tier, FishGender.getRandomGender(new Random()));
    }

    // Get the appropriate Fish item for a species
    private static Item getItemForSpecies(FishSpecies species) {
        // You'll need to update ModItems to return the right item based on species
        switch (species) {
            case GUPPY: return ModItems.GUPPY;
            case CLOWNFISH: return ModItems.CLOWNFISH;
            case BLUEGILL: return ModItems.BLUEGILL;
            case GOLDFISH: return ModItems.GOLDFISH;
            case ANGELFISH: return ModItems.ANGELFISH;
            case DUNGENESS_CRAB: return ModItems.DUNGENESS_CRAB;
            case BLUE_CRAB: return ModItems.BLUE_CRAB;
            case RED_CRAB: return ModItems.RED_CRAB;
            case ROCK_CRAB: return ModItems.ROCK_CRAB;
            case ARCTIC_CRAB: return ModItems.ARCTIC_CRAB;
            case ALBINO_CRAB: return ModItems.ALBINO_CRAB;
            case FIDDLER_CRAB: return ModItems.FIDDLER_CRAB;
            case MUD_CRAB: return ModItems.MUD_CRAB;
            case BLUER_CRAB: return ModItems.BLUER_CRAB;
            case COPPER_CRAB: return ModItems.COPPER_CRAB;
            case IRON_CRAB: return ModItems.IRON_CRAB;
            case GOLD_CRAB: return ModItems.GOLD_CRAB;
            case LAPIS_CRAB: return ModItems.LAPIS_CRAB;
            case DIAMOND_CRAB: return ModItems.DIAMOND_CRAB;
            case REDSTONE_CRAB: return ModItems.REDSTONE_CRAB;
            case EMERALD_CRAB: return ModItems.EMERALD_CRAB;
            case QUARTZ_CRAB: return ModItems.QUARTZ_CRAB;
            case KING_CRAB: return ModItems.KING_CRAB;
            case MR_KRABS: return ModItems.MR_KRABS;
            // Add more cases as you add more fish
            default: return ModItems.GUPPY; // fallback
        }
    }

    // Set the tier of a fish ItemStack
    public static void setTier(ItemStack stack, FishTier tier) {
        if (!stack.hasTagCompound()) {
            stack.setTagCompound(new NBTTagCompound());
        }
        stack.getTagCompound().setString("FishTier", tier.name());
    }

    // Get the tier of a fish ItemStack
    public static FishTier getTier(ItemStack stack) {
        if (stack.hasTagCompound() && stack.getTagCompound().hasKey("FishTier")) {
            String tierName = stack.getTagCompound().getString("FishTier");
            try {
                return FishTier.valueOf(tierName);
            } catch (IllegalArgumentException e) {
                return FishTier.D; // Default to D tier if invalid
            }
        }
        return FishTier.D; // Default tier for fish without NBT data
    }

    // Set the gender of a fish ItemStack
    public static void setGender(ItemStack stack, FishGender gender) {
        if (!stack.hasTagCompound()) {
            stack.setTagCompound(new NBTTagCompound());
        }
        stack.getTagCompound().setString("FishGender", gender.name());
    }

    // Get the gender of a fish ItemStack
    public static FishGender getGender(ItemStack stack) {
        if (stack.hasTagCompound() && stack.getTagCompound().hasKey("FishGender")) {
            String genderName = stack.getTagCompound().getString("FishGender");
            try {
                return FishGender.valueOf(genderName);
            } catch (IllegalArgumentException e) {
                return FishGender.getRandomGender(new Random()); // Random if invalid
            }
        }
        return FishGender.getRandomGender(new Random()); // Default random gender
    }

    // Check if two fish can breed (opposite genders only)
    public static boolean canBreed(ItemStack fish1, ItemStack fish2) {
        if (fish1.isEmpty() || fish2.isEmpty()) return false;
        if (!(fish1.getItem() instanceof Fish) || !(fish2.getItem() instanceof Fish)) return false;

        // Only need opposite genders for breeding (cross-species allowed)
        return FishGender.canBreed(getGender(fish1), getGender(fish2));
    }

    @Override
    public void addInformation(ItemStack stack, World worldIn, List<String> tooltip, ITooltipFlag flagIn) {
        FishTier tier = getTier(stack);
        FishGender gender = getGender(stack);

        // Add gender information (first line, prominent)
        tooltip.add(gender.getFormattedDisplay());

        // Add tier information to tooltip with color
        tooltip.add("Tier: " + tier.getFormattedDisplayTier());

        // Add rarity information
        tooltip.add(species.getRarity().getColor() + species.getRarity().getDisplayName());

        // Add production info
        tooltip.add(TextFormatting.BLUE + "Material Output: " + tier.getMaterialOutput());
        tooltip.add(TextFormatting.GREEN + "Offspring Count: " + tier.getProducedOffspring());

        if (tier.isShiny()) {
            tooltip.add(TextFormatting.GOLD + "✦ Shiny ✦");
        }
    }
}