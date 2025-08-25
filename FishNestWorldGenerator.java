package com.chicken.fisherymod.worldgen;

import com.chicken.fisherymod.blocks.ModBlocks;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.fml.common.IWorldGenerator;

import java.util.Random;

public class FishNestWorldGenerator implements IWorldGenerator {

    @Override
    public void generate(Random random, int chunkX, int chunkZ, World world, IChunkGenerator chunkGenerator, IChunkProvider chunkProvider) {
        // Only generate in overworld (dimension 0)
        if (world.provider.getDimension() == 0) {
            generateFishNests(world, random, chunkX * 16, chunkZ * 16);
        }
    }

    private void generateFishNests(World world, Random random, int chunkX, int chunkZ) {
        // Try to generate 0-2 fish nests per chunk (rare)
        int nestsToGenerate = random.nextInt(3); // 0, 1, or 2 nests

        for (int i = 0; i < nestsToGenerate; i++) {
            // Random position in chunk
            int x = chunkX + random.nextInt(16);
            int z = chunkZ + random.nextInt(16);

            // Find suitable Y position (look for water)
            for (int y = 20; y < 60; y++) { // Check reasonable water levels
                BlockPos pos = new BlockPos(x, y, z);
                BlockPos abovePos = pos.up();

                // Check if position is suitable for fish nest
                if (isSuitableForFishNest(world, pos, abovePos)) {
                    world.setBlockState(abovePos, ModBlocks.FISH_NEST.getDefaultState());
                    break; // Only place one nest per attempt
                }
            }
        }
    }

    private boolean isSuitableForFishNest(World world, BlockPos waterPos, BlockPos nestPos) {
        // Water block should be water
        if (world.getBlockState(waterPos).getMaterial() != Material.WATER) {
            return false;
        }

        // Position above water should be empty (air or water)
        Material aboveMaterial = world.getBlockState(nestPos).getMaterial();
        if (aboveMaterial != Material.AIR && aboveMaterial != Material.WATER) {
            return false;
        }

        // Check if we're in a suitable biome (rivers, oceans, swamps)
        Biome biome = world.getBiome(nestPos);
        String biomeName = biome.getBiomeName().toLowerCase();

        return biomeName.contains("river") ||
                biomeName.contains("ocean") ||
                biomeName.contains("swamp") ||
                biomeName.contains("lake");
    }
}
