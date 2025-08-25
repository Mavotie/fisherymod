package com.chicken.fisherymod.proxy;

import com.chicken.fisherymod.blocks.ModBlocks;
import com.chicken.fisherymod.items.ModItems;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;

@Mod.EventBusSubscriber(Side.CLIENT)
public class ClientProxy extends CommonProxy {

    @Override
    public void preInit(FMLPreInitializationEvent event) {
        super.preInit(event);
    }

    @Override
    public void init(FMLInitializationEvent event) {
        super.init(event);
    }

    @Override
    public void postInit(FMLPostInitializationEvent event) {
        super.postInit(event);
    }

    @SubscribeEvent
    public static void registerModels(ModelRegistryEvent event) {
        // Fish
        registerItemModel(ModItems.GUPPY);
        registerItemModel(ModItems.CLOWNFISH);
        registerItemModel(ModItems.BLUEGILL);
        registerItemModel(ModItems.GOLDFISH);
        registerItemModel(ModItems.DUNGENESS_CRAB);
        registerItemModel(ModItems.ANGELFISH);
        registerItemModel(ModItems.BLUE_CRAB);
        registerItemModel(ModItems.RED_CRAB);
        registerItemModel(ModItems.ROCK_CRAB);
        registerItemModel(ModItems.ARCTIC_CRAB);
        registerItemModel(ModItems.ALBINO_CRAB);
        registerItemModel(ModItems.FIDDLER_CRAB);
        registerItemModel(ModItems.MUD_CRAB);
        registerItemModel(ModItems.BLUER_CRAB);
        registerItemModel(ModItems.COPPER_CRAB);
        registerItemModel(ModItems.IRON_CRAB);
        registerItemModel(ModItems.GOLD_CRAB);
        registerItemModel(ModItems.LAPIS_CRAB);
        registerItemModel(ModItems.DIAMOND_CRAB);
        registerItemModel(ModItems.REDSTONE_CRAB);
        registerItemModel(ModItems.EMERALD_CRAB);
        registerItemModel(ModItems.QUARTZ_CRAB);
        registerItemModel(ModItems.KING_CRAB);
        registerItemModel(ModItems.MR_KRABS);
        registerItemModel(ModItems.RAW_CRAB_CLAW);
        registerItemModel(ModItems.COOKED_CRAB_CLAW);
        registerItemModel(ModItems.CRAB_SHELL);
        registerItemModel(ModItems.CANNED_CRAB);

        // Register block item models
        registerItemModel(Item.getItemFromBlock(ModBlocks.FISH_NEST));
        registerItemModel(Item.getItemFromBlock(ModBlocks.BASIC_BREEDING_TANK));
    }

    private static void registerItemModel(Item item) {
        ModelLoader.setCustomModelResourceLocation(item, 0,
                new ModelResourceLocation(item.getRegistryName(), "inventory"));
    }
}