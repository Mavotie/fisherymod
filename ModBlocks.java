package com.chicken.fisherymod.blocks;

import com.chicken.fisherymod.tileentity.TileEntityBasicBreedingTank;
import net.minecraft.block.Block;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.registry.GameRegistry;

public class ModBlocks {

    // Initialize blocks as static fields
    public static Block FISH_NEST = new BlockFishNest();
    public static Block BASIC_BREEDING_TANK = new BasicBreedingTank();

    // Called from main mod class registration event
    public static void registerBlocks(RegistryEvent.Register<Block> event) {
        event.getRegistry().registerAll(
                FISH_NEST,
                BASIC_BREEDING_TANK
        );

        // Register tile entities
        registerTileEntities();
    }

    private static void registerTileEntities() {
        GameRegistry.registerTileEntity(TileEntityBasicBreedingTank.class, "basic_breeding_tank");
    }
}