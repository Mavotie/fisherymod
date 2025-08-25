package com.chicken.fisherymod.gui;

import com.chicken.fisherymod.FisheryMod;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.util.ResourceLocation;
import com.chicken.fisherymod.tileentity.TileEntityBasicBreedingTank;

public class GuiBasicBreedingTank extends GuiContainer {

    private static final ResourceLocation GUI_TEXTURE = new ResourceLocation(FisheryMod.MODID, "textures/gui/basic_breeding_tank.png");
    private final TileEntityBasicBreedingTank tileEntity;
    private final ContainerBasicBreedingTank container;

    public GuiBasicBreedingTank(InventoryPlayer playerInventory, TileEntityBasicBreedingTank tileEntity) {
        super(new ContainerBasicBreedingTank(playerInventory, tileEntity));
        this.tileEntity = tileEntity;
        this.container = (ContainerBasicBreedingTank) this.inventorySlots;

        this.xSize = 176; // GUI width (175 + 1 for border)
        this.ySize = 166; // GUI height (165 + 1 for border)
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        this.drawDefaultBackground();
        super.drawScreen(mouseX, mouseY, partialTicks);
        this.renderHoveredToolTip(mouseX, mouseY);
    }

    @Override
    protected void drawGuiContainerForegroundLayer(int mouseX, int mouseY) {
        // Draw title
        String title = "Basic Breeding Tank";
        this.fontRenderer.drawString(title, this.xSize / 2 - this.fontRenderer.getStringWidth(title) / 2, 6, 0x404040);

        // Draw "Inventory" label
        this.fontRenderer.drawString("Inventory", 8, 73, 0x404040);

        // Draw gender symbols next to input slots
        this.fontRenderer.drawString("♂", 15, 24, 0x4A90E2); // Male symbol left of male slot
        this.fontRenderer.drawString("♀", 15, 51, 0xD946EF); // Female symbol left of female slot

        // Draw breeding status text
        if (container.isBreeding()) {
            int progress = container.getBreedingProgress();
            int maxProgress = container.getMaxBreedingTime();
            int progressPercent = (progress * 100) / maxProgress;

            String progressText = "Breeding: " + progressPercent + "%";
            this.fontRenderer.drawString(progressText, 75, 65, 0x55AA55);

            // Time remaining
            int secondsLeft = (maxProgress - progress) / 20;
            int minutes = secondsLeft / 60;
            int seconds = secondsLeft % 60;
            String timeText = String.format("%d:%02d", minutes, seconds);
            this.fontRenderer.drawString(timeText, 135, 65, 0x888888);
        } else {
            // Check breeding readiness status
            if (!tileEntity.getInventory().getStackInSlot(0).isEmpty() &&
                    !tileEntity.getInventory().getStackInSlot(1).isEmpty()) {
                String readyText = "Ready to breed!";
                this.fontRenderer.drawString(readyText, 75, 65, 0x55AA55);
            } else if (tileEntity.getInventory().getStackInSlot(0).isEmpty() &&
                    tileEntity.getInventory().getStackInSlot(1).isEmpty()) {
                String emptyText = "Place fish to breed";
                this.fontRenderer.drawString(emptyText, 75, 65, 0x888888);
            } else {
                String waitingText = "Need both genders";
                this.fontRenderer.drawString(waitingText, 75, 65, 0xFFAA00);
            }
        }
    }

    @Override
    protected void drawGuiContainerBackgroundLayer(float partialTicks, int mouseX, int mouseY) {
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        this.mc.getTextureManager().bindTexture(GUI_TEXTURE);

        int x = (this.width - this.xSize) / 2;
        int y = (this.height - this.ySize) / 2;

        // Draw main GUI background (175x165 starting at 1,1 in texture)
        this.drawTexturedModalRect(x, y, 1, 1, 175, 165);

        // Draw breeding progress bar
        if (container.isBreeding()) {
            int progress = container.getBreedingProgress();
            int maxProgress = container.getMaxBreedingTime();

            // Progress bar background (10x51 rectangle at X56 Y16)
            int barX = x + 56;
            int barY = y + 16;
            int barWidth = 8; // 10 pixels minus 2 for border
            int barHeight = 51;

            // Draw progress bar background (empty bar)
            this.drawTexturedModalRect(barX, barY, 180, 1, 10, 51);

            // Draw progress bar fill (green background)
            int fillHeight = (progress * barHeight) / maxProgress;
            if (fillHeight > 0) {
                // Draw from bottom up (breeding progress fills from bottom to top)
                int fillY = barY + barHeight - fillHeight;
                this.drawTexturedModalRect(barX, fillY, 192, 1 + barHeight - fillHeight, 10, fillHeight);
            }
        } else {
            // Draw empty progress bar when not breeding
            int barX = x + 56;
            int barY = y + 16;
            this.drawTexturedModalRect(barX, barY, 180, 1, 10, 51);
        }

        // Draw special highlights for input slots when they contain fish
        // Male slot highlight (blue tint)
        if (!tileEntity.getInventory().getStackInSlot(0).isEmpty()) {
            GlStateManager.color(0.3F, 0.6F, 1.0F, 0.3F);
            this.drawTexturedModalRect(x + 25, y + 20, 204, 1, 18, 18);
        }

        // Female slot highlight (pink tint)
        if (!tileEntity.getInventory().getStackInSlot(1).isEmpty()) {
            GlStateManager.color(0.9F, 0.3F, 0.9F, 0.3F);
            this.drawTexturedModalRect(x + 25, y + 47, 204, 1, 18, 18);
        }

        // Draw connection arrows/hearts when both fish are present
        if (!tileEntity.getInventory().getStackInSlot(0).isEmpty() &&
                !tileEntity.getInventory().getStackInSlot(1).isEmpty()) {
            GlStateManager.color(1.0F, 0.8F, 0.8F, 1.0F);
            // Draw heart or arrow connecting input to output area
            this.drawTexturedModalRect(x + 48, y + 30, 224, 1, 16, 16);
        }

        // Reset color
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
    }
}