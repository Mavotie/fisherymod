package com.chicken.fisherymod.blocks;

import com.chicken.fisherymod.FisheryMod;
import com.chicken.fisherymod.fish.FishSpecies;
import com.chicken.fisherymod.fish.FishTier;
import com.chicken.fisherymod.fish.FishGender;
import com.chicken.fisherymod.items.Fish;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemHoe;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import java.util.List;
import java.util.Random;

public class BlockFishNest extends Block {

    public BlockFishNest() {
        super(Material.SPONGE); // Sponge material works well for aquatic blocks
        setRegistryName(FisheryMod.MODID, "fish_nest");
        setUnlocalizedName(FisheryMod.MODID + ".fish_nest");
        setHardness(0.5F); // Easy to break
        setResistance(0.5F);
        setCreativeTab(CreativeTabs.BUILDING_BLOCKS);
    }

    @Override
    public boolean onBlockActivated(World worldIn, BlockPos pos, IBlockState state, EntityPlayer playerIn, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
        ItemStack heldItem = playerIn.getHeldItem(hand);

        // Check if player is holding a hoe
        if (heldItem.getItem() instanceof ItemHoe) {
            if (!worldIn.isRemote) { // Only on server side
                // Drop 2-3 random fish
                dropFish(worldIn, pos);

                // Damage the hoe
                heldItem.damageItem(1, playerIn);

                // Remove the fish nest block
                worldIn.setBlockToAir(pos);
            }
            return true;
        }

        return false;
    }


    private void dropFish(World world, BlockPos pos) {
        Random random = world.rand;
        List<FishSpecies> wildFish = FishSpecies.getWildFish();

        // Drop 2-3 fish
        int fishCount = 2 + random.nextInt(2); // 2-3 fish

        for (int i = 0; i < fishCount; i++) {
            // Get random wild fish species
            FishSpecies species = wildFish.get(random.nextInt(wildFish.size()));

            // All wild fish start at D-tier with random gender
            FishTier tier = FishTier.getRandomWildTier(random); // Should always be D
            FishGender gender = FishGender.getRandomGender(random);

            // Create the fish item
            ItemStack fishStack = Fish.createFish(species, tier, gender);

            // Drop it in the world
            spawnAsEntity(world, pos, fishStack);
        }
    }

    @Override
    public Item getItemDropped(IBlockState state, Random rand, int fortune) {
        return null; // No default drops - we handle drops manually
    }

    @Override
    public int quantityDropped(Random random) {
        return 0; // No automatic drops
    }

    // Optional: Make fish nests only placeable in/near water
    @Override
    public boolean canPlaceBlockAt(World worldIn, BlockPos pos) {
        // Check if there's water nearby (within 2 blocks)
        for (int x = -2; x <= 2; x++) {
            for (int y = -1; y <= 1; y++) {
                for (int z = -2; z <= 2; z++) {
                    BlockPos checkPos = pos.add(x, y, z);
                    if (worldIn.getBlockState(checkPos).getMaterial() == Material.WATER) {
                        return true;
                    }
                }
            }
        }
        return false; // No water nearby
    }
}