package net.eeebsiekat.createballastsandbouyancy.screen;

import net.eeebsiekat.createballastsandbouyancy.network.ModPackets;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

public class BallastScreen extends AbstractContainerScreen<BallastMenu> {

       private static final ResourceLocation TEXTURE =
               ResourceLocation.fromNamespaceAndPath("createballastsandbouyancy", "textures/gui/ballast_gui.png");

       private EditBox minWeightBox;
       private EditBox maxWeightBox;

       public BallastScreen(BallastMenu menu, Inventory inv, Component title) {
              super(menu, inv, title);
              this.imageWidth = 176;
              this.imageHeight = 140;
       }

       @Override
       protected void init() {
              super.init();
              int x = (width - imageWidth) / 2;
              int y = (height - imageHeight) / 2;

              minWeightBox = new EditBox(font, x + 70, y + 35, 40, 12, Component.literal(""));
              minWeightBox.setValue(String.valueOf(menu.getMinWeight()));
              minWeightBox.setMaxLength(3);
              addRenderableWidget(minWeightBox);

              maxWeightBox = new EditBox(font, x + 70, y + 55, 40, 12, Component.literal(""));
              maxWeightBox.setValue(String.valueOf(menu.getMaxWeight()));
              maxWeightBox.setMaxLength(3);
              addRenderableWidget(maxWeightBox);

              addRenderableWidget(
                      Button.builder(Component.literal("Set"), btn -> sendToServer())
                              .pos(x + 63, y + 80).size(50, 16).build()
              );
       }

       private void sendToServer() {
              try {
                     int min = Math.max(0, Math.min(100, Integer.parseInt(minWeightBox.getValue())));
                     int max = Math.max(min, Math.min(100, Integer.parseInt(maxWeightBox.getValue())));
                     ModPackets.sendBallastUpdate(menu.blockEntity.getBlockPos(), min, max);
                     // Update boxes to show clamped values
                     minWeightBox.setValue(String.valueOf(min));
                     maxWeightBox.setValue(String.valueOf(max));
              } catch (NumberFormatException ignored) {}
       }

       @Override
       protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
              int x = (width - imageWidth) / 2;
              int y = (height - imageHeight) / 2;
              graphics.blit(TEXTURE, x, y, 0, 0, imageWidth, imageHeight);
       }

       @Override
       public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
              super.render(graphics, mouseX, mouseY, partialTick);
              int x = (width - imageWidth) / 2;
              int y = (height - imageHeight) / 2;
              graphics.drawString(font, "Ballast Block", x + 8, y + 8, 0x404040, false);
              graphics.drawString(font, "Current: " + menu.getBallastLevel() + "%", x + 8, y + 20, 0x404040, false);
              graphics.drawString(font, "Min:", x + 8,  y + 38, 0x404040, false);
              graphics.drawString(font, "Max:", x + 8,  y + 58, 0x404040, false);
              graphics.drawString(font, "(0-100)", x + 115, y + 38, 0x808080, false);
              graphics.drawString(font, "(0-100)", x + 115, y + 58, 0x808080, false);
       }
}