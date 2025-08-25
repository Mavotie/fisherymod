package com.chicken.fisherymod.gui;

import com.chicken.fisherymod.tileentity.TileEntityBasicBreedingTank;
import com.chicken.fisherymod.items.Fish;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.SlotItemHandler;

public class ContainerBasicBreedingTank extends Container {

    private final TileEntityBasicBreedingTank tileEntity;

    public ContainerBasicBreedingTank(InventoryPlayer playerInventory, TileEntityBasicBreedingTank tileEntity) {
        this.tileEntity = tileEntity;

        // Add tile entity slots
        addSlots();

        // Add player inventory slots
        addPlayerInventory(playerInventory);
    }

    private void addSlots() {
        // Male input slot (slot 0) - at X:25 Y:20
        this.addSlotToContainer(new SlotItemHandler(tileEntity.getInventory(), 0, 26, 21) {
            @Override
            public boolean isItemValid(ItemStack stack) {
                if (!(stack.getItem() instanceof Fish)) return false;
                return Fish.getGender(stack).name().equals("MALE");
            }
        });

        // Female input slot (slot 1) - at X:25 Y:47
        this.addSlotToContainer(new SlotItemHandler(tileEntity.getInventory(), 1, 26, 48) {
            @Override
            public boolean isItemValid(ItemStack stack) {
                if (!(stack.getItem() instanceof Fish)) return false;
                return Fish.getGender(stack).name().equals("FEMALE");
            }
        });

        // Output slots (slots 2-9) - 8 slots in 2 rows, 4 columns
        // Row 1: slots 2-5 at Y:23
        this.addSlotToContainer(new SlotItemHandler(tileEntity.getInventory(), 2, 76, 24) {
            @Override
            public boolean isItemValid(ItemStack stack) {
                return false; // Output slots don't accept input
            }
        });

        this.addSlotToContainer(new SlotItemHandler(tileEntity.getInventory(), 3, 95, 24) {
            @Override
            public boolean isItemValid(ItemStack stack) {
                return false; // Output slots don't accept input
            }
        });

        this.addSlotToContainer(new SlotItemHandler(tileEntity.getInventory(), 4, 114, 24) {
            @Override
            public boolean isItemValid(ItemStack stack) {
                return false; // Output slots don't accept input
            }
        });

        this.addSlotToContainer(new SlotItemHandler(tileEntity.getInventory(), 5, 133, 24) {
            @Override
            public boolean isItemValid(ItemStack stack) {
                return false; // Output slots don't accept input
            }
        });

        // Row 2: slots 6-9 at Y:42
        this.addSlotToContainer(new SlotItemHandler(tileEntity.getInventory(), 6, 76, 43) {
            @Override
            public boolean isItemValid(ItemStack stack) {
                return false; // Output slots don't accept input
            }
        });

        this.addSlotToContainer(new SlotItemHandler(tileEntity.getInventory(), 7, 95, 43) {
            @Override
            public boolean isItemValid(ItemStack stack) {
                return false; // Output slots don't accept input
            }
        });

        this.addSlotToContainer(new SlotItemHandler(tileEntity.getInventory(), 8, 114, 43) {
            @Override
            public boolean isItemValid(ItemStack stack) {
                return false; // Output slots don't accept input
            }
        });

        this.addSlotToContainer(new SlotItemHandler(tileEntity.getInventory(), 9, 133, 43) {
            @Override
            public boolean isItemValid(ItemStack stack) {
                return false; // Output slots don't accept input
            }
        });
    }

    private void addPlayerInventory(InventoryPlayer playerInventory) {
        // Player inventory (3x9) - top left at X:7 Y:83
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) {
                int x = 8 + col * 18; // Start at X:7 + 1 for slot centering
                int y = 84 + row * 18; // Start at Y:83 + 1 for slot centering
                int slotIndex = col + row * 9 + 9; // +9 because hotbar is slots 0-8
                this.addSlotToContainer(new Slot(playerInventory, slotIndex, x, y));
            }
        }

        // Player hotbar (1x9) - top left at X:7 Y:141
        for (int col = 0; col < 9; col++) {
            int x = 8 + col * 18; // Start at X:7 + 1 for slot centering
            int y = 142; // Y:141 + 1 for slot centering
            this.addSlotToContainer(new Slot(playerInventory, col, x, y));
        }
    }

    @Override
    public boolean canInteractWith(EntityPlayer playerIn) {
        return tileEntity.isUsableByPlayer(playerIn);
    }

    @Override
    public ItemStack transferStackInSlot(EntityPlayer playerIn, int index) {
        ItemStack itemstack = ItemStack.EMPTY;
        Slot slot = this.inventorySlots.get(index);

        if (slot != null && slot.getHasStack()) {
            ItemStack itemstack1 = slot.getStack();
            itemstack = itemstack1.copy();

            // If clicking on tile entity slots (0-9: inputs + outputs)
            if (index < 10) {
                // Try to move to player inventory
                if (!this.mergeItemStack(itemstack1, 10, 46, true)) {
                    return ItemStack.EMPTY;
                }
            } else {
                // If clicking on player inventory slots
                if (itemstack1.getItem() instanceof Fish) {
                    // Try to move fish to appropriate input slot
                    String gender = Fish.getGender(itemstack1).name();
                    if (gender.equals("MALE")) {
                        if (!this.mergeItemStack(itemstack1, 0, 1, false)) {
                            return ItemStack.EMPTY;
                        }
                    } else if (gender.equals("FEMALE")) {
                        if (!this.mergeItemStack(itemstack1, 1, 2, false)) {
                            return ItemStack.EMPTY;
                        }
                    }
                } else {
                    return ItemStack.EMPTY;
                }
            }

            if (itemstack1.isEmpty()) {
                slot.putStack(ItemStack.EMPTY);
            } else {
                slot.onSlotChanged();
            }

            if (itemstack1.getCount() == itemstack.getCount()) {
                return ItemStack.EMPTY;
            }

            slot.onTake(playerIn, itemstack1);
        }

        return itemstack;
    }

    // Sync breeding progress to client
    public int getBreedingProgress() {
        return tileEntity.getBreedingProgress();
    }

    public int getMaxBreedingTime() {
        return tileEntity.getMaxBreedingTime();
    }

    public boolean isBreeding() {
        return tileEntity.isBreeding();
    }
}