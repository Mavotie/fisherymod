package com.chicken.fisherymod;

import com.chicken.fisherymod.blocks.ModBlocks;
import com.chicken.fisherymod.items.ModItems;
import com.chicken.fisherymod.proxy.CommonProxy;
import com.chicken.fisherymod.gui.GuiHandler;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import com.chicken.fisherymod.worldgen.FishNestWorldGenerator;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.network.NetworkRegistry;

@Mod(modid = FisheryMod.MODID, name = FisheryMod.NAME, version = FisheryMod.VERSION)
@Mod.EventBusSubscriber
public class FisheryMod {

    public static final String MODID = "fisherymod";
    public static final String NAME = "Fishery Mod";
    public static final String VERSION = "1.0";

    @SidedProxy(clientSide = "com.chicken.fisherymod.proxy.ClientProxy",
            serverSide = "com.chicken.fisherymod.proxy.ServerProxy")
    public static CommonProxy proxy;

    @Mod.Instance(MODID)
    public static FisheryMod instance;

    // No need to declare blocks here anymore - they're in ModBlocks

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        proxy.preInit(event);

        // Register world generator
        GameRegistry.registerWorldGenerator(new FishNestWorldGenerator(), 0);

        // Register GUI handler
        NetworkRegistry.INSTANCE.registerGuiHandler(this, new GuiHandler());
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        proxy.init(event);
    }

    @Mod.EventHandler
    public void postInit(FMLPostInitializationEvent event) {
        proxy.postInit(event);
    }

    // -------------------------
    // Registry Events
    // -------------------------
    @SubscribeEvent
    public static void registerBlocks(RegistryEvent.Register<Block> event) {
        ModBlocks.registerBlocks(event);
    }

    @SubscribeEvent
    public static void registerItems(RegistryEvent.Register<Item> event) {
        // Register ItemBlocks for blocks
        event.getRegistry().register(new ItemBlock(ModBlocks.FISH_NEST).setRegistryName(ModBlocks.FISH_NEST.getRegistryName()));
        event.getRegistry().register(new ItemBlock(ModBlocks.BASIC_BREEDING_TANK).setRegistryName(ModBlocks.BASIC_BREEDING_TANK.getRegistryName()));

        // Register custom items
        ModItems.registerItems(event);
    }
}