package com.chicken.fisherymod.gui;

import com.chicken.fisherymod.tileentity.TileEntityBasicBreedingTank;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.network.IGuiHandler;

public class GuiHandler implements IGuiHandler {

    public static final int BASIC_BREEDING_TANK_GUI = 0;

    @Override
    public Object getServerGuiElement(int ID, EntityPlayer player, World world, int x, int y, int z) {
        BlockPos pos = new BlockPos(x, y, z);
        TileEntity tileEntity = world.getTileEntity(pos);

        switch (ID) {
            case BASIC_BREEDING_TANK_GUI:
                if (tileEntity instanceof TileEntityBasicBreedingTank) {
                    return new ContainerBasicBreedingTank(player.inventory, (TileEntityBasicBreedingTank) tileEntity);
                }
                break;
        }

        return null;
    }

    @Override
    public Object getClientGuiElement(int ID, EntityPlayer player, World world, int x, int y, int z) {
        BlockPos pos = new BlockPos(x, y, z);
        TileEntity tileEntity = world.getTileEntity(pos);

        switch (ID) {
            case BASIC_BREEDING_TANK_GUI:
                if (tileEntity instanceof TileEntityBasicBreedingTank) {
                    return new GuiBasicBreedingTank(player.inventory, (TileEntityBasicBreedingTank) tileEntity);
                }
                break;
        }

        return null;
    }
}