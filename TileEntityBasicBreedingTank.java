package com.chicken.fisherymod.tileentity;

import com.chicken.fisherymod.fish.FishSpecies;
import com.chicken.fisherymod.fish.FishTier;
import com.chicken.fisherymod.fish.FishGender;
import com.chicken.fisherymod.items.Fish;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ITickable;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraftforge.items.wrapper.RangedWrapper;
import com.chicken.fisherymod.fish.FishMaterialDrops;

import java.util.List;
import java.util.Random;

public class TileEntityBasicBreedingTank extends TileEntity implements ITickable {

    // Slot layout: 0=male input, 1=female input, 2-9=output slots (8 total)
    private final ItemStackHandler inventory = new ItemStackHandler(10) {
        @Override
        public boolean isItemValid(int slot, ItemStack stack) {
            if (slot == 0 || slot == 1) {
                // Input slots: only accept fish items
                return stack.getItem() instanceof Fish;
            }
            return false; // Output slots don't accept input
        }

        @Override
        protected void onContentsChanged(int slot) {
            TileEntityBasicBreedingTank.this.markDirty();
        }
    };

    // Create capability wrappers for different sides
    private final IItemHandler inputHandler = new RangedWrapper(inventory, 0, 2); // Slots 0-1 (input)
    private final IItemHandler outputHandler = new RangedWrapper(inventory, 2, 10); // Slots 2-9 (output)
    private final IItemHandler combinedHandler = new RangedWrapper(inventory, 0, 10); // All slots

    private int breedingProgress = 0;
    private int maxBreedingTime = 60; // 1 minute in ticks (20 ticks per second)
    private boolean isBreeding = false;

    @Override
    public void update() {
        if (!world.isRemote) { // Server-side only
            // Check if we can start breeding
            if (!isBreeding && canStartBreeding()) {
                startBreeding();
            }

            // Update breeding progress
            if (isBreeding) {
                breedingProgress++;

                if (breedingProgress >= maxBreedingTime) {
                    completeBreeding();
                }
            }
        }
    }

    // Add capability support for hoppers
    @Override
    public boolean hasCapability(Capability<?> capability, EnumFacing facing) {
        if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return true;
        }
        return super.hasCapability(capability, facing);
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T> T getCapability(Capability<T> capability, EnumFacing facing) {
        if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            // Different sides expose different inventories
            if (facing == EnumFacing.DOWN) {
                // Bottom: Only output slots (for hoppers pulling items out)
                return (T) outputHandler;
            } else if (facing == EnumFacing.UP || facing == null) {
                // Top/Internal: Only input slots (for hoppers inserting items)
                return (T) inputHandler;
            } else {
                // Sides: All slots (for pipes/other automation)
                return (T) combinedHandler;
            }
        }
        return super.getCapability(capability, facing);
    }

    private boolean canStartBreeding() {
        ItemStack maleSlot = inventory.getStackInSlot(0);
        ItemStack femaleSlot = inventory.getStackInSlot(1);

        // Check if both slots have fish
        if (maleSlot.isEmpty() || femaleSlot.isEmpty()) return false;
        if (!(maleSlot.getItem() instanceof Fish) || !(femaleSlot.getItem() instanceof Fish)) return false;

        // Check if they can breed (opposite genders)
        if (!Fish.canBreed(maleSlot, femaleSlot)) return false;

        // Check if output slots have space
        return hasOutputSpace();
    }

    private boolean hasOutputSpace() {
        int emptySlots = 0;
        for (int i = 2; i < 10; i++) { // Output slots 2-9
            if (inventory.getStackInSlot(i).isEmpty()) {
                emptySlots++;
            }
        }
        return emptySlots >= 2; // Need at least 2 empty slots for minimum output
    }

    private void startBreeding() {
        isBreeding = true;
        breedingProgress = 0;
        markDirty();
    }

    private void completeBreeding() {
        ItemStack maleSlot = inventory.getStackInSlot(0);
        ItemStack femaleSlot = inventory.getStackInSlot(1);

        if (maleSlot.isEmpty() || femaleSlot.isEmpty()) {
            isBreeding = false;
            return;
        }

        // Get parent fish data
        Fish maleFish = (Fish) maleSlot.getItem();
        Fish femaleFish = (Fish) femaleSlot.getItem();

        FishTier maleTier = Fish.getTier(maleSlot);
        FishTier femaleTier = Fish.getTier(femaleSlot);

        FishSpecies maleSpecies = maleFish.getSpecies();
        FishSpecies femaleSpecies = femaleFish.getSpecies();

        Random random = world.rand;

        // Determine offspring count (based on female tier)
        int offspringCount = femaleTier.getProducedOffspring();

        // Determine material output count (based on male tier)
        int materialCount = maleTier.getMaterialOutput();

        // Generate offspring
        for (int i = 0; i < offspringCount && i < 8; i++) { // Max 8 output slots
            FishSpecies offspringSpecies = determineOffspringSpecies(maleSpecies, femaleSpecies, random);

            // Check if this is a mutation (different from both parents)
            boolean isMutation = (offspringSpecies != maleSpecies && offspringSpecies != femaleSpecies);

            FishTier offspringTier;
            if (isMutation) {
                // Mutated fish always start at D tier
                offspringTier = FishTier.D;
            } else {
                // Normal breeding - calculate tier based on parents
                offspringTier = FishTier.calculateOffspringTier(maleTier, femaleTier, random);
            }

            FishGender offspringGender = FishGender.getRandomGender(random);

            ItemStack offspring = Fish.createFish(offspringSpecies, offspringTier, offspringGender);
            insertIntoOutput(offspring);
        }

        // Generate materials (combine both parents' drop pools)
        for (int i = 0; i < materialCount; i++) {
            ItemStack material = generateMaterial(maleSpecies, femaleSpecies, random);
            if (!material.isEmpty()) {
                insertIntoOutput(material);
            }
        }

        // Consume only 1 fish from each input slot (not entire stack)
        ItemStack maleStack = inventory.getStackInSlot(0);
        ItemStack femaleStack = inventory.getStackInSlot(1);

        maleStack.shrink(1);
        femaleStack.shrink(1);

        if (maleStack.isEmpty()) {
            inventory.setStackInSlot(0, ItemStack.EMPTY);
        }
        if (femaleStack.isEmpty()) {
            inventory.setStackInSlot(1, ItemStack.EMPTY);
        }

        // Reset breeding state
        isBreeding = false;
        breedingProgress = 0;
        markDirty();
    }

    private FishSpecies determineOffspringSpecies(FishSpecies parent1, FishSpecies parent2, Random random) {
        // Check for special breeding combinations
        List<FishSpecies.BreedingResult> possibleOffspring = FishSpecies.getPossibleOffspring(parent1, parent2);

        for (FishSpecies.BreedingResult result : possibleOffspring) {
            if (random.nextInt(100) < result.getChancePercent()) {
                return result.getOffspring(); // Mutation occurred!
            }
        }

        // No mutation - return one of the parent species randomly
        return random.nextBoolean() ? parent1 : parent2;
    }

    private ItemStack generateMaterial(FishSpecies maleSpecies, FishSpecies femaleSpecies, Random random) {
        // Get material drops from both parents
        FishMaterialDrops maleDrops = maleSpecies.getMaterialDrops();
        FishMaterialDrops femaleDrops = femaleSpecies.getMaterialDrops();

        // 70% chance to use male drops, 30% chance to use female drops
        FishMaterialDrops chosenDrops = random.nextDouble() < 0.7 ? maleDrops : femaleDrops;

        return chosenDrops.getRandomDrop(random);
    }

    private void insertIntoOutput(ItemStack stack) {
        // First try to stack with existing items
        for (int i = 2; i < 10; i++) { // Output slots 2-9
            ItemStack existingStack = inventory.getStackInSlot(i);
            if (!existingStack.isEmpty() && ItemStack.areItemsEqual(existingStack, stack) &&
                    ItemStack.areItemStackTagsEqual(existingStack, stack)) {

                int maxStackSize = Math.min(existingStack.getMaxStackSize(), inventory.getSlotLimit(i));
                int canAdd = maxStackSize - existingStack.getCount();

                if (canAdd > 0) {
                    int toAdd = Math.min(canAdd, stack.getCount());
                    existingStack.grow(toAdd);
                    stack.shrink(toAdd);

                    if (stack.isEmpty()) {
                        return; // Successfully merged entire stack
                    }
                }
            }
        }

        // If we couldn't stack everything, try to place in empty slot
        if (!stack.isEmpty()) {
            for (int i = 2; i < 10; i++) { // Output slots 2-9
                if (inventory.getStackInSlot(i).isEmpty()) {
                    inventory.setStackInSlot(i, stack.copy());
                    return;
                }
            }
        }
    }

    public ItemStackHandler getInventory() {
        return inventory;
    }

    public int getBreedingProgress() {
        return breedingProgress;
    }

    public int getMaxBreedingTime() {
        return maxBreedingTime;
    }

    public boolean isBreeding() {
        return isBreeding;
    }

    // Required for Container
    public boolean isUsableByPlayer(EntityPlayer player) {
        if (this.world.getTileEntity(this.pos) != this) {
            return false;
        } else {
            return player.getDistanceSq((double) this.pos.getX() + 0.5D,
                    (double) this.pos.getY() + 0.5D,
                    (double) this.pos.getZ() + 0.5D) <= 64.0D;
        }
    }

    @Override
    public void readFromNBT(NBTTagCompound compound) {
        super.readFromNBT(compound);
        inventory.deserializeNBT(compound.getCompoundTag("inventory"));
        breedingProgress = compound.getInteger("breedingProgress");
        maxBreedingTime = compound.getInteger("maxBreedingTime");
        isBreeding = compound.getBoolean("isBreeding");
    }

    @Override
    public NBTTagCompound writeToNBT(NBTTagCompound compound) {
        super.writeToNBT(compound);
        compound.setTag("inventory", inventory.serializeNBT());
        compound.setInteger("breedingProgress", breedingProgress);
        compound.setInteger("maxBreedingTime", maxBreedingTime);
        compound.setBoolean("isBreeding", isBreeding);
        return compound;
    }
}