package com.chicken.fisherymod.blocks;

import com.chicken.fisherymod.FisheryMod;
import com.chicken.fisherymod.gui.GuiHandler;
import com.chicken.fisherymod.tileentity.TileEntityBasicBreedingTank;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.items.ItemStackHandler;

public class BasicBreedingTank extends Block {

    public BasicBreedingTank(){
        super(Material.GLASS);
        setRegistryName(FisheryMod.MODID, "basic_breeding_tank");
        setUnlocalizedName(FisheryMod.MODID + ".basic_breeding_tank");
        setHardness(1.0f);
        setResistance(100.0f);
        setCreativeTab(CreativeTabs.BUILDING_BLOCKS);
    }

    @Override
    public boolean hasTileEntity(IBlockState state) {
        return true;
    }

    @Override
    public TileEntity createTileEntity(World world, IBlockState state) {
        return new TileEntityBasicBreedingTank();
    }

    @Override
    public boolean onBlockActivated(World worldIn, BlockPos pos, IBlockState state, EntityPlayer playerIn,
                                    EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
        if (!worldIn.isRemote) {
            TileEntity tileEntity = worldIn.getTileEntity(pos);
            if (tileEntity instanceof TileEntityBasicBreedingTank) {
                playerIn.openGui(FisheryMod.instance, GuiHandler.BASIC_BREEDING_TANK_GUI,
                        worldIn, pos.getX(), pos.getY(), pos.getZ());
            }
        }
        return true;
    }

    @Override
    public void breakBlock(World worldIn, BlockPos pos, IBlockState state) {
        TileEntity tileEntity = worldIn.getTileEntity(pos);
        if (tileEntity instanceof TileEntityBasicBreedingTank) {
            TileEntityBasicBreedingTank tank = (TileEntityBasicBreedingTank) tileEntity;
            ItemStackHandler inventory = tank.getInventory();

            // Drop all items from the tank
            for (int i = 0; i < inventory.getSlots(); i++) {
                ItemStack stack = inventory.getStackInSlot(i);
                if (!stack.isEmpty()) {
                    spawnAsEntity(worldIn, pos, stack);
                }
            }
        }
        super.breakBlock(worldIn, pos, state);
    }
}