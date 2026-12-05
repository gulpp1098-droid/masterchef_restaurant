package net.mcreator.omnichef.client.gui;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.GuiGraphics;

import net.mcreator.omnichef.world.inventory.ChefsDiaryItemDetailsGUIMenu;
import net.mcreator.omnichef.init.OmnichefModScreens;

import com.mojang.blaze3d.systems.RenderSystem;

public class ChefsDiaryItemDetailsGUIScreen extends AbstractContainerScreen<ChefsDiaryItemDetailsGUIMenu> implements OmnichefModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private static final ResourceLocation BACKGROUND = ResourceLocation.parse("omnichef:textures/screens/chefs_diary_item_details_gui.png");
	private static final ResourceLocation IMAGE_0 = ResourceLocation.parse("omnichef:textures/screens/chefsdiary2.png");

	public ChefsDiaryItemDetailsGUIScreen(ChefsDiaryItemDetailsGUIMenu container, Inventory inventory, Component text) {
		super(container, inventory, text);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
		this.imageWidth = 0;
		this.imageHeight = 0;
	}

	@Override
	public void updateMenuState(int elementType, String name, Object elementState) {
		menuStateUpdateActive = true;
		menuStateUpdateActive = false;
	}

	@Override
	public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
		super.render(guiGraphics, mouseX, mouseY, partialTicks);
		this.renderTooltip(guiGraphics, mouseX, mouseY);
		guiTools$sizedTextLabelTooltips : {
			String guiTools$sizedLabelText6 = menu.getMenuState(0, "gui_tools:sized:sized_text_label_page_1_1", "Page 1 / 1");
			if (true && (mouseX >= this.leftPos + 32 && mouseX < this.leftPos + 100 && mouseY >= this.topPos + 60 && mouseY < this.topPos + 70) && this.guiTools$isSizedTextTruncated(guiTools$sizedLabelText6, 68, 1.00F))
				guiGraphics.renderTooltip(font, net.minecraft.network.chat.Component.literal(guiTools$sizedLabelText6), mouseX, mouseY);
		}
		if (true && (mouseX >= this.leftPos + 36 && mouseX < this.leftPos + 131 && mouseY >= this.topPos + -66 && mouseY < this.topPos + -56)) {
			String guiTools$text = menu.getMenuState(0, "gui_tools:sized:dependent_row_0", "Need 1 to Unlock");
			if (guiTools$advancedTextTruncated(this.font, guiTools$text, 95, 10, 1.0F, false, ""))
				guiGraphics.renderTooltip(font, net.minecraft.network.chat.Component.literal(guiTools$text), mouseX, mouseY);
		}
		if (true && (mouseX >= this.leftPos + 36 && mouseX < this.leftPos + 131 && mouseY >= this.topPos + -41 && mouseY < this.topPos + -31)) {
			String guiTools$text = menu.getMenuState(0, "gui_tools:sized:dependent_row_1", "Need 1 to Unlock");
			if (guiTools$advancedTextTruncated(this.font, guiTools$text, 95, 10, 1.0F, false, ""))
				guiGraphics.renderTooltip(font, net.minecraft.network.chat.Component.literal(guiTools$text), mouseX, mouseY);
		}
		if (true && (mouseX >= this.leftPos + 36 && mouseX < this.leftPos + 131 && mouseY >= this.topPos + -15 && mouseY < this.topPos + -5)) {
			String guiTools$text = menu.getMenuState(0, "gui_tools:sized:dependent_row_2", "Need 1 to Unlock");
			if (guiTools$advancedTextTruncated(this.font, guiTools$text, 95, 10, 1.0F, false, ""))
				guiGraphics.renderTooltip(font, net.minecraft.network.chat.Component.literal(guiTools$text), mouseX, mouseY);
		}
		if (true && (mouseX >= this.leftPos + 36 && mouseX < this.leftPos + 131 && mouseY >= this.topPos + 10 && mouseY < this.topPos + 20)) {
			String guiTools$text = menu.getMenuState(0, "gui_tools:sized:dependent_row_3", "Need 1 to Unlock");
			if (guiTools$advancedTextTruncated(this.font, guiTools$text, 95, 10, 1.0F, false, ""))
				guiGraphics.renderTooltip(font, net.minecraft.network.chat.Component.literal(guiTools$text), mouseX, mouseY);
		}
		if (true && (mouseX >= this.leftPos + 36 && mouseX < this.leftPos + 131 && mouseY >= this.topPos + 35 && mouseY < this.topPos + 45)) {
			String guiTools$text = menu.getMenuState(0, "gui_tools:sized:dependent_row_4", "Need 1 to Unlock");
			if (guiTools$advancedTextTruncated(this.font, guiTools$text, 95, 10, 1.0F, false, ""))
				guiGraphics.renderTooltip(font, net.minecraft.network.chat.Component.literal(guiTools$text), mouseX, mouseY);
		}
		if (true && (mouseX >= this.leftPos + -95 && mouseX < this.leftPos + -52 && mouseY >= this.topPos + -99 && mouseY < this.topPos + -90)) {
			String guiTools$text = menu.getMenuState(0, "gui_tools:sized:label_variant_page", "variant page");
			if (guiTools$advancedTextTruncated(this.font, guiTools$text, 43, 9, 1.0F, true, ""))
				guiGraphics.renderTooltip(font, net.minecraft.network.chat.Component.literal(guiTools$text), mouseX, mouseY);
		}
		guiTools$itemDisplayTooltips : {
			guiTools$itemDisplayTooltip0 : {
				if (!(true))
					break guiTools$itemDisplayTooltip0;
				if (mouseX < this.leftPos + -118 || mouseX >= this.leftPos + -102 || mouseY < this.topPos + -37 || mouseY >= this.topPos + -21)
					break guiTools$itemDisplayTooltip0;
				boolean guiTools$displayMasked0 = !(false);
				net.minecraft.world.item.ItemStack guiTools$tooltipStack0 = menu.getMenuState(3, "1", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$tooltipStack0 == null || guiTools$tooltipStack0.isEmpty())
					break guiTools$itemDisplayTooltip0;
				guiGraphics.renderTooltip(font, guiTools$tooltipStack0, mouseX, mouseY);
			}
			guiTools$itemDisplayTooltip1 : {
				if (!(true))
					break guiTools$itemDisplayTooltip1;
				if (mouseX < this.leftPos + -92 || mouseX >= this.leftPos + -76 || mouseY < this.topPos + -37 || mouseY >= this.topPos + -21)
					break guiTools$itemDisplayTooltip1;
				boolean guiTools$displayMasked1 = !(false);
				net.minecraft.world.item.ItemStack guiTools$tooltipStack1 = menu.getMenuState(3, "2", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$tooltipStack1 == null || guiTools$tooltipStack1.isEmpty())
					break guiTools$itemDisplayTooltip1;
				guiGraphics.renderTooltip(font, guiTools$tooltipStack1, mouseX, mouseY);
			}
			guiTools$itemDisplayTooltip2 : {
				if (!(true))
					break guiTools$itemDisplayTooltip2;
				if (mouseX < this.leftPos + -66 || mouseX >= this.leftPos + -50 || mouseY < this.topPos + -37 || mouseY >= this.topPos + -21)
					break guiTools$itemDisplayTooltip2;
				boolean guiTools$displayMasked2 = !(false);
				net.minecraft.world.item.ItemStack guiTools$tooltipStack2 = menu.getMenuState(3, "3", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$tooltipStack2 == null || guiTools$tooltipStack2.isEmpty())
					break guiTools$itemDisplayTooltip2;
				guiGraphics.renderTooltip(font, guiTools$tooltipStack2, mouseX, mouseY);
			}
			guiTools$itemDisplayTooltip3 : {
				if (!(true))
					break guiTools$itemDisplayTooltip3;
				if (mouseX < this.leftPos + -118 || mouseX >= this.leftPos + -102 || mouseY < this.topPos + -11 || mouseY >= this.topPos + 5)
					break guiTools$itemDisplayTooltip3;
				boolean guiTools$displayMasked3 = !(false);
				net.minecraft.world.item.ItemStack guiTools$tooltipStack3 = menu.getMenuState(3, "4", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$tooltipStack3 == null || guiTools$tooltipStack3.isEmpty())
					break guiTools$itemDisplayTooltip3;
				guiGraphics.renderTooltip(font, guiTools$tooltipStack3, mouseX, mouseY);
			}
			guiTools$itemDisplayTooltip4 : {
				if (!(true))
					break guiTools$itemDisplayTooltip4;
				if (mouseX < this.leftPos + -92 || mouseX >= this.leftPos + -76 || mouseY < this.topPos + -11 || mouseY >= this.topPos + 5)
					break guiTools$itemDisplayTooltip4;
				boolean guiTools$displayMasked4 = !(false);
				net.minecraft.world.item.ItemStack guiTools$tooltipStack4 = menu.getMenuState(3, "5", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$tooltipStack4 == null || guiTools$tooltipStack4.isEmpty())
					break guiTools$itemDisplayTooltip4;
				guiGraphics.renderTooltip(font, guiTools$tooltipStack4, mouseX, mouseY);
			}
			guiTools$itemDisplayTooltip5 : {
				if (!(true))
					break guiTools$itemDisplayTooltip5;
				if (mouseX < this.leftPos + -66 || mouseX >= this.leftPos + -50 || mouseY < this.topPos + -11 || mouseY >= this.topPos + 5)
					break guiTools$itemDisplayTooltip5;
				boolean guiTools$displayMasked5 = !(false);
				net.minecraft.world.item.ItemStack guiTools$tooltipStack5 = menu.getMenuState(3, "6", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$tooltipStack5 == null || guiTools$tooltipStack5.isEmpty())
					break guiTools$itemDisplayTooltip5;
				guiGraphics.renderTooltip(font, guiTools$tooltipStack5, mouseX, mouseY);
			}
			guiTools$itemDisplayTooltip6 : {
				if (!(true))
					break guiTools$itemDisplayTooltip6;
				if (mouseX < this.leftPos + -118 || mouseX >= this.leftPos + -102 || mouseY < this.topPos + 16 || mouseY >= this.topPos + 32)
					break guiTools$itemDisplayTooltip6;
				boolean guiTools$displayMasked6 = !(false);
				net.minecraft.world.item.ItemStack guiTools$tooltipStack6 = menu.getMenuState(3, "7", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$tooltipStack6 == null || guiTools$tooltipStack6.isEmpty())
					break guiTools$itemDisplayTooltip6;
				guiGraphics.renderTooltip(font, guiTools$tooltipStack6, mouseX, mouseY);
			}
			guiTools$itemDisplayTooltip7 : {
				if (!(true))
					break guiTools$itemDisplayTooltip7;
				if (mouseX < this.leftPos + -92 || mouseX >= this.leftPos + -76 || mouseY < this.topPos + 16 || mouseY >= this.topPos + 32)
					break guiTools$itemDisplayTooltip7;
				boolean guiTools$displayMasked7 = !(false);
				net.minecraft.world.item.ItemStack guiTools$tooltipStack7 = menu.getMenuState(3, "8", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$tooltipStack7 == null || guiTools$tooltipStack7.isEmpty())
					break guiTools$itemDisplayTooltip7;
				guiGraphics.renderTooltip(font, guiTools$tooltipStack7, mouseX, mouseY);
			}
			guiTools$itemDisplayTooltip8 : {
				if (!(true))
					break guiTools$itemDisplayTooltip8;
				if (mouseX < this.leftPos + -66 || mouseX >= this.leftPos + -50 || mouseY < this.topPos + 16 || mouseY >= this.topPos + 32)
					break guiTools$itemDisplayTooltip8;
				boolean guiTools$displayMasked8 = !(false);
				net.minecraft.world.item.ItemStack guiTools$tooltipStack8 = menu.getMenuState(3, "9", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$tooltipStack8 == null || guiTools$tooltipStack8.isEmpty())
					break guiTools$itemDisplayTooltip8;
				guiGraphics.renderTooltip(font, guiTools$tooltipStack8, mouseX, mouseY);
			}
			guiTools$itemDisplayTooltip9 : {
				if (!(true))
					break guiTools$itemDisplayTooltip9;
				if (mouseX < this.leftPos + -140 || mouseX >= this.leftPos + -116 || mouseY < this.topPos + -98 || mouseY >= this.topPos + -74)
					break guiTools$itemDisplayTooltip9;
				boolean guiTools$displayMasked9 = false;
				if (guiTools$displayMasked9)
					break guiTools$itemDisplayTooltip9;
				net.minecraft.world.item.ItemStack guiTools$tooltipStack9 = menu.getMenuState(3, "0", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$tooltipStack9 == null || guiTools$tooltipStack9.isEmpty())
					break guiTools$itemDisplayTooltip9;
				guiGraphics.renderTooltip(font, guiTools$tooltipStack9, mouseX, mouseY);
			}
			guiTools$itemDisplayTooltip10 : {
				if (!(true))
					break guiTools$itemDisplayTooltip10;
				if (mouseX < this.leftPos + 13 || mouseX >= this.leftPos + 29 || mouseY < this.topPos + -72 || mouseY >= this.topPos + -56)
					break guiTools$itemDisplayTooltip10;
				boolean guiTools$displayMasked10 = false;
				if (guiTools$displayMasked10)
					break guiTools$itemDisplayTooltip10;
				net.minecraft.world.item.ItemStack guiTools$tooltipStack10 = menu.getMenuState(3, "10", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$tooltipStack10 == null || guiTools$tooltipStack10.isEmpty())
					break guiTools$itemDisplayTooltip10;
				guiGraphics.renderTooltip(font, guiTools$tooltipStack10, mouseX, mouseY);
			}
			guiTools$itemDisplayTooltip11 : {
				if (!(true))
					break guiTools$itemDisplayTooltip11;
				if (mouseX < this.leftPos + 13 || mouseX >= this.leftPos + 29 || mouseY < this.topPos + -46 || mouseY >= this.topPos + -30)
					break guiTools$itemDisplayTooltip11;
				boolean guiTools$displayMasked11 = false;
				if (guiTools$displayMasked11)
					break guiTools$itemDisplayTooltip11;
				net.minecraft.world.item.ItemStack guiTools$tooltipStack11 = menu.getMenuState(3, "11", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$tooltipStack11 == null || guiTools$tooltipStack11.isEmpty())
					break guiTools$itemDisplayTooltip11;
				guiGraphics.renderTooltip(font, guiTools$tooltipStack11, mouseX, mouseY);
			}
			guiTools$itemDisplayTooltip12 : {
				if (!(true))
					break guiTools$itemDisplayTooltip12;
				if (mouseX < this.leftPos + 13 || mouseX >= this.leftPos + 29 || mouseY < this.topPos + -20 || mouseY >= this.topPos + -4)
					break guiTools$itemDisplayTooltip12;
				boolean guiTools$displayMasked12 = false;
				if (guiTools$displayMasked12)
					break guiTools$itemDisplayTooltip12;
				net.minecraft.world.item.ItemStack guiTools$tooltipStack12 = menu.getMenuState(3, "12", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$tooltipStack12 == null || guiTools$tooltipStack12.isEmpty())
					break guiTools$itemDisplayTooltip12;
				guiGraphics.renderTooltip(font, guiTools$tooltipStack12, mouseX, mouseY);
			}
			guiTools$itemDisplayTooltip13 : {
				if (!(true))
					break guiTools$itemDisplayTooltip13;
				if (mouseX < this.leftPos + 13 || mouseX >= this.leftPos + 29 || mouseY < this.topPos + 5 || mouseY >= this.topPos + 21)
					break guiTools$itemDisplayTooltip13;
				boolean guiTools$displayMasked13 = false;
				if (guiTools$displayMasked13)
					break guiTools$itemDisplayTooltip13;
				net.minecraft.world.item.ItemStack guiTools$tooltipStack13 = menu.getMenuState(3, "13", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$tooltipStack13 == null || guiTools$tooltipStack13.isEmpty())
					break guiTools$itemDisplayTooltip13;
				guiGraphics.renderTooltip(font, guiTools$tooltipStack13, mouseX, mouseY);
			}
			guiTools$itemDisplayTooltip14 : {
				if (!(true))
					break guiTools$itemDisplayTooltip14;
				if (mouseX < this.leftPos + 13 || mouseX >= this.leftPos + 29 || mouseY < this.topPos + 31 || mouseY >= this.topPos + 47)
					break guiTools$itemDisplayTooltip14;
				boolean guiTools$displayMasked14 = false;
				if (guiTools$displayMasked14)
					break guiTools$itemDisplayTooltip14;
				net.minecraft.world.item.ItemStack guiTools$tooltipStack14 = menu.getMenuState(3, "14", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$tooltipStack14 == null || guiTools$tooltipStack14.isEmpty())
					break guiTools$itemDisplayTooltip14;
				guiGraphics.renderTooltip(font, guiTools$tooltipStack14, mouseX, mouseY);
			}
			guiTools$itemDisplayTooltip15 : {
				if (!(true))
					break guiTools$itemDisplayTooltip15;
				if (mouseX < this.leftPos + -118 || mouseX >= this.leftPos + -102 || mouseY < this.topPos + -38 || mouseY >= this.topPos + -22)
					break guiTools$itemDisplayTooltip15;
				boolean guiTools$displayMasked15 = false;
				net.minecraft.world.item.ItemStack guiTools$tooltipStack15 = menu.getMenuState(3, "15", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$tooltipStack15 == null || guiTools$tooltipStack15.isEmpty())
					break guiTools$itemDisplayTooltip15;
				guiGraphics.renderTooltip(font, guiTools$tooltipStack15, mouseX, mouseY);
			}
			guiTools$itemDisplayTooltip16 : {
				if (!(true))
					break guiTools$itemDisplayTooltip16;
				if (mouseX < this.leftPos + -92 || mouseX >= this.leftPos + -76 || mouseY < this.topPos + -38 || mouseY >= this.topPos + -22)
					break guiTools$itemDisplayTooltip16;
				boolean guiTools$displayMasked16 = false;
				net.minecraft.world.item.ItemStack guiTools$tooltipStack16 = menu.getMenuState(3, "16", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$tooltipStack16 == null || guiTools$tooltipStack16.isEmpty())
					break guiTools$itemDisplayTooltip16;
				guiGraphics.renderTooltip(font, guiTools$tooltipStack16, mouseX, mouseY);
			}
			guiTools$itemDisplayTooltip17 : {
				if (!(true))
					break guiTools$itemDisplayTooltip17;
				if (mouseX < this.leftPos + -66 || mouseX >= this.leftPos + -50 || mouseY < this.topPos + -38 || mouseY >= this.topPos + -22)
					break guiTools$itemDisplayTooltip17;
				boolean guiTools$displayMasked17 = false;
				net.minecraft.world.item.ItemStack guiTools$tooltipStack17 = menu.getMenuState(3, "17", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$tooltipStack17 == null || guiTools$tooltipStack17.isEmpty())
					break guiTools$itemDisplayTooltip17;
				guiGraphics.renderTooltip(font, guiTools$tooltipStack17, mouseX, mouseY);
			}
			guiTools$itemDisplayTooltip18 : {
				if (!(true))
					break guiTools$itemDisplayTooltip18;
				if (mouseX < this.leftPos + -118 || mouseX >= this.leftPos + -102 || mouseY < this.topPos + -12 || mouseY >= this.topPos + 4)
					break guiTools$itemDisplayTooltip18;
				boolean guiTools$displayMasked18 = false;
				net.minecraft.world.item.ItemStack guiTools$tooltipStack18 = menu.getMenuState(3, "18", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$tooltipStack18 == null || guiTools$tooltipStack18.isEmpty())
					break guiTools$itemDisplayTooltip18;
				guiGraphics.renderTooltip(font, guiTools$tooltipStack18, mouseX, mouseY);
			}
			guiTools$itemDisplayTooltip19 : {
				if (!(true))
					break guiTools$itemDisplayTooltip19;
				if (mouseX < this.leftPos + -92 || mouseX >= this.leftPos + -76 || mouseY < this.topPos + -12 || mouseY >= this.topPos + 4)
					break guiTools$itemDisplayTooltip19;
				boolean guiTools$displayMasked19 = false;
				net.minecraft.world.item.ItemStack guiTools$tooltipStack19 = menu.getMenuState(3, "19", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$tooltipStack19 == null || guiTools$tooltipStack19.isEmpty())
					break guiTools$itemDisplayTooltip19;
				guiGraphics.renderTooltip(font, guiTools$tooltipStack19, mouseX, mouseY);
			}
			guiTools$itemDisplayTooltip20 : {
				if (!(true))
					break guiTools$itemDisplayTooltip20;
				if (mouseX < this.leftPos + -66 || mouseX >= this.leftPos + -50 || mouseY < this.topPos + -12 || mouseY >= this.topPos + 4)
					break guiTools$itemDisplayTooltip20;
				boolean guiTools$displayMasked20 = false;
				net.minecraft.world.item.ItemStack guiTools$tooltipStack20 = menu.getMenuState(3, "20", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$tooltipStack20 == null || guiTools$tooltipStack20.isEmpty())
					break guiTools$itemDisplayTooltip20;
				guiGraphics.renderTooltip(font, guiTools$tooltipStack20, mouseX, mouseY);
			}
			guiTools$itemDisplayTooltip21 : {
				if (!(true))
					break guiTools$itemDisplayTooltip21;
				if (mouseX < this.leftPos + -118 || mouseX >= this.leftPos + -102 || mouseY < this.topPos + 15 || mouseY >= this.topPos + 31)
					break guiTools$itemDisplayTooltip21;
				boolean guiTools$displayMasked21 = false;
				net.minecraft.world.item.ItemStack guiTools$tooltipStack21 = menu.getMenuState(3, "21", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$tooltipStack21 == null || guiTools$tooltipStack21.isEmpty())
					break guiTools$itemDisplayTooltip21;
				guiGraphics.renderTooltip(font, guiTools$tooltipStack21, mouseX, mouseY);
			}
			guiTools$itemDisplayTooltip22 : {
				if (!(true))
					break guiTools$itemDisplayTooltip22;
				if (mouseX < this.leftPos + -92 || mouseX >= this.leftPos + -76 || mouseY < this.topPos + 15 || mouseY >= this.topPos + 31)
					break guiTools$itemDisplayTooltip22;
				boolean guiTools$displayMasked22 = false;
				net.minecraft.world.item.ItemStack guiTools$tooltipStack22 = menu.getMenuState(3, "22", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$tooltipStack22 == null || guiTools$tooltipStack22.isEmpty())
					break guiTools$itemDisplayTooltip22;
				guiGraphics.renderTooltip(font, guiTools$tooltipStack22, mouseX, mouseY);
			}
			guiTools$itemDisplayTooltip23 : {
				if (!(true))
					break guiTools$itemDisplayTooltip23;
				if (mouseX < this.leftPos + -66 || mouseX >= this.leftPos + -50 || mouseY < this.topPos + 15 || mouseY >= this.topPos + 31)
					break guiTools$itemDisplayTooltip23;
				boolean guiTools$displayMasked23 = false;
				net.minecraft.world.item.ItemStack guiTools$tooltipStack23 = menu.getMenuState(3, "23", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$tooltipStack23 == null || guiTools$tooltipStack23.isEmpty())
					break guiTools$itemDisplayTooltip23;
				guiGraphics.renderTooltip(font, guiTools$tooltipStack23, mouseX, mouseY);
			}
			guiTools$itemDisplayTooltip24 : {
				if (!(true))
					break guiTools$itemDisplayTooltip24;
				if (mouseX < this.leftPos + 13 || mouseX >= this.leftPos + 29 || mouseY < this.topPos + -72 || mouseY >= this.topPos + -56)
					break guiTools$itemDisplayTooltip24;
				boolean guiTools$displayMasked24 = !(false);
				net.minecraft.world.item.ItemStack guiTools$tooltipStack24 = menu.getMenuState(3, "24", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$tooltipStack24 == null || guiTools$tooltipStack24.isEmpty())
					break guiTools$itemDisplayTooltip24;
				guiGraphics.renderTooltip(font, guiTools$tooltipStack24, mouseX, mouseY);
			}
			guiTools$itemDisplayTooltip25 : {
				if (!(true))
					break guiTools$itemDisplayTooltip25;
				if (mouseX < this.leftPos + 13 || mouseX >= this.leftPos + 29 || mouseY < this.topPos + -46 || mouseY >= this.topPos + -30)
					break guiTools$itemDisplayTooltip25;
				boolean guiTools$displayMasked25 = !(false);
				net.minecraft.world.item.ItemStack guiTools$tooltipStack25 = menu.getMenuState(3, "25", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$tooltipStack25 == null || guiTools$tooltipStack25.isEmpty())
					break guiTools$itemDisplayTooltip25;
				guiGraphics.renderTooltip(font, guiTools$tooltipStack25, mouseX, mouseY);
			}
			guiTools$itemDisplayTooltip26 : {
				if (!(true))
					break guiTools$itemDisplayTooltip26;
				if (mouseX < this.leftPos + 13 || mouseX >= this.leftPos + 29 || mouseY < this.topPos + -20 || mouseY >= this.topPos + -4)
					break guiTools$itemDisplayTooltip26;
				boolean guiTools$displayMasked26 = !(false);
				net.minecraft.world.item.ItemStack guiTools$tooltipStack26 = menu.getMenuState(3, "26", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$tooltipStack26 == null || guiTools$tooltipStack26.isEmpty())
					break guiTools$itemDisplayTooltip26;
				guiGraphics.renderTooltip(font, guiTools$tooltipStack26, mouseX, mouseY);
			}
			guiTools$itemDisplayTooltip27 : {
				if (!(true))
					break guiTools$itemDisplayTooltip27;
				if (mouseX < this.leftPos + 13 || mouseX >= this.leftPos + 29 || mouseY < this.topPos + 5 || mouseY >= this.topPos + 21)
					break guiTools$itemDisplayTooltip27;
				boolean guiTools$displayMasked27 = !(false);
				net.minecraft.world.item.ItemStack guiTools$tooltipStack27 = menu.getMenuState(3, "27", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$tooltipStack27 == null || guiTools$tooltipStack27.isEmpty())
					break guiTools$itemDisplayTooltip27;
				guiGraphics.renderTooltip(font, guiTools$tooltipStack27, mouseX, mouseY);
			}
			guiTools$itemDisplayTooltip28 : {
				if (!(true))
					break guiTools$itemDisplayTooltip28;
				if (mouseX < this.leftPos + 13 || mouseX >= this.leftPos + 29 || mouseY < this.topPos + 31 || mouseY >= this.topPos + 47)
					break guiTools$itemDisplayTooltip28;
				boolean guiTools$displayMasked28 = !(false);
				net.minecraft.world.item.ItemStack guiTools$tooltipStack28 = menu.getMenuState(3, "28", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$tooltipStack28 == null || guiTools$tooltipStack28.isEmpty())
					break guiTools$itemDisplayTooltip28;
				guiGraphics.renderTooltip(font, guiTools$tooltipStack28, mouseX, mouseY);
			}
		}
	}

	@Override
	protected void renderBg(GuiGraphics guiGraphics, float partialTicks, int mouseX, int mouseY) {
		RenderSystem.setShaderColor(1, 1, 1, 1);
		RenderSystem.enableBlend();
		RenderSystem.defaultBlendFunc();
		guiTools$alphaBlit(guiGraphics, BACKGROUND, this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight, this.imageWidth, this.imageHeight);
		guiTools$orderedLayers : {
			guiTools$alphaBlit(guiGraphics, IMAGE_0, this.leftPos + -178, this.topPos + -125, 0, 0, 340, 230, 340, 230);
			guiTools$itemDisplay0 : {
				if (!(true))
					break guiTools$itemDisplay0;
				net.minecraft.world.item.ItemStack guiTools$displayStack0 = menu.getMenuState(3, "1", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$displayStack0 == null || guiTools$displayStack0.isEmpty())
					break guiTools$itemDisplay0;
				boolean guiTools$displayMasked0 = !(false);
				guiGraphics.pose().pushPose();
				try {
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + -118), (1.0F - 1.0f) * (this.topPos + -37), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					if (guiTools$displayMasked0) {
						com.mojang.blaze3d.systems.RenderSystem.setShaderColor(0.8f, 0.0f, 0.0f, 0.5f);
						try {
							guiGraphics.renderFakeItem(guiTools$displayStack0, this.leftPos + -118, this.topPos + -37);
						} finally {
							com.mojang.blaze3d.systems.RenderSystem.setShaderColor(1, 1, 1, 1);
						}
					} else {
						guiGraphics.renderFakeItem(guiTools$displayStack0, this.leftPos + -118, this.topPos + -37);
					}
				} finally {
					guiGraphics.pose().popPose();
				}
			}
			guiTools$itemDisplay1 : {
				if (!(true))
					break guiTools$itemDisplay1;
				net.minecraft.world.item.ItemStack guiTools$displayStack1 = menu.getMenuState(3, "2", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$displayStack1 == null || guiTools$displayStack1.isEmpty())
					break guiTools$itemDisplay1;
				boolean guiTools$displayMasked1 = !(false);
				guiGraphics.pose().pushPose();
				try {
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + -92), (1.0F - 1.0f) * (this.topPos + -37), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					if (guiTools$displayMasked1) {
						com.mojang.blaze3d.systems.RenderSystem.setShaderColor(0.8f, 0.0f, 0.0f, 0.5f);
						try {
							guiGraphics.renderFakeItem(guiTools$displayStack1, this.leftPos + -92, this.topPos + -37);
						} finally {
							com.mojang.blaze3d.systems.RenderSystem.setShaderColor(1, 1, 1, 1);
						}
					} else {
						guiGraphics.renderFakeItem(guiTools$displayStack1, this.leftPos + -92, this.topPos + -37);
					}
				} finally {
					guiGraphics.pose().popPose();
				}
			}
			guiTools$itemDisplay2 : {
				if (!(true))
					break guiTools$itemDisplay2;
				net.minecraft.world.item.ItemStack guiTools$displayStack2 = menu.getMenuState(3, "3", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$displayStack2 == null || guiTools$displayStack2.isEmpty())
					break guiTools$itemDisplay2;
				boolean guiTools$displayMasked2 = !(false);
				guiGraphics.pose().pushPose();
				try {
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + -66), (1.0F - 1.0f) * (this.topPos + -37), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					if (guiTools$displayMasked2) {
						com.mojang.blaze3d.systems.RenderSystem.setShaderColor(0.8f, 0.0f, 0.0f, 0.5f);
						try {
							guiGraphics.renderFakeItem(guiTools$displayStack2, this.leftPos + -66, this.topPos + -37);
						} finally {
							com.mojang.blaze3d.systems.RenderSystem.setShaderColor(1, 1, 1, 1);
						}
					} else {
						guiGraphics.renderFakeItem(guiTools$displayStack2, this.leftPos + -66, this.topPos + -37);
					}
				} finally {
					guiGraphics.pose().popPose();
				}
			}
			guiTools$itemDisplay3 : {
				if (!(true))
					break guiTools$itemDisplay3;
				net.minecraft.world.item.ItemStack guiTools$displayStack3 = menu.getMenuState(3, "4", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$displayStack3 == null || guiTools$displayStack3.isEmpty())
					break guiTools$itemDisplay3;
				boolean guiTools$displayMasked3 = !(false);
				guiGraphics.pose().pushPose();
				try {
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + -118), (1.0F - 1.0f) * (this.topPos + -11), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					if (guiTools$displayMasked3) {
						com.mojang.blaze3d.systems.RenderSystem.setShaderColor(0.8f, 0.0f, 0.0f, 0.5f);
						try {
							guiGraphics.renderFakeItem(guiTools$displayStack3, this.leftPos + -118, this.topPos + -11);
						} finally {
							com.mojang.blaze3d.systems.RenderSystem.setShaderColor(1, 1, 1, 1);
						}
					} else {
						guiGraphics.renderFakeItem(guiTools$displayStack3, this.leftPos + -118, this.topPos + -11);
					}
				} finally {
					guiGraphics.pose().popPose();
				}
			}
			guiTools$itemDisplay4 : {
				if (!(true))
					break guiTools$itemDisplay4;
				net.minecraft.world.item.ItemStack guiTools$displayStack4 = menu.getMenuState(3, "5", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$displayStack4 == null || guiTools$displayStack4.isEmpty())
					break guiTools$itemDisplay4;
				boolean guiTools$displayMasked4 = !(false);
				guiGraphics.pose().pushPose();
				try {
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + -92), (1.0F - 1.0f) * (this.topPos + -11), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					if (guiTools$displayMasked4) {
						com.mojang.blaze3d.systems.RenderSystem.setShaderColor(0.8f, 0.0f, 0.0f, 0.5f);
						try {
							guiGraphics.renderFakeItem(guiTools$displayStack4, this.leftPos + -92, this.topPos + -11);
						} finally {
							com.mojang.blaze3d.systems.RenderSystem.setShaderColor(1, 1, 1, 1);
						}
					} else {
						guiGraphics.renderFakeItem(guiTools$displayStack4, this.leftPos + -92, this.topPos + -11);
					}
				} finally {
					guiGraphics.pose().popPose();
				}
			}
			guiTools$itemDisplay5 : {
				if (!(true))
					break guiTools$itemDisplay5;
				net.minecraft.world.item.ItemStack guiTools$displayStack5 = menu.getMenuState(3, "6", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$displayStack5 == null || guiTools$displayStack5.isEmpty())
					break guiTools$itemDisplay5;
				boolean guiTools$displayMasked5 = !(false);
				guiGraphics.pose().pushPose();
				try {
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + -66), (1.0F - 1.0f) * (this.topPos + -11), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					if (guiTools$displayMasked5) {
						com.mojang.blaze3d.systems.RenderSystem.setShaderColor(0.8f, 0.0f, 0.0f, 0.5f);
						try {
							guiGraphics.renderFakeItem(guiTools$displayStack5, this.leftPos + -66, this.topPos + -11);
						} finally {
							com.mojang.blaze3d.systems.RenderSystem.setShaderColor(1, 1, 1, 1);
						}
					} else {
						guiGraphics.renderFakeItem(guiTools$displayStack5, this.leftPos + -66, this.topPos + -11);
					}
				} finally {
					guiGraphics.pose().popPose();
				}
			}
			guiTools$itemDisplay6 : {
				if (!(true))
					break guiTools$itemDisplay6;
				net.minecraft.world.item.ItemStack guiTools$displayStack6 = menu.getMenuState(3, "7", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$displayStack6 == null || guiTools$displayStack6.isEmpty())
					break guiTools$itemDisplay6;
				boolean guiTools$displayMasked6 = !(false);
				guiGraphics.pose().pushPose();
				try {
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + -118), (1.0F - 1.0f) * (this.topPos + 16), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					if (guiTools$displayMasked6) {
						com.mojang.blaze3d.systems.RenderSystem.setShaderColor(0.8f, 0.0f, 0.0f, 0.5f);
						try {
							guiGraphics.renderFakeItem(guiTools$displayStack6, this.leftPos + -118, this.topPos + 16);
						} finally {
							com.mojang.blaze3d.systems.RenderSystem.setShaderColor(1, 1, 1, 1);
						}
					} else {
						guiGraphics.renderFakeItem(guiTools$displayStack6, this.leftPos + -118, this.topPos + 16);
					}
				} finally {
					guiGraphics.pose().popPose();
				}
			}
			guiTools$itemDisplay7 : {
				if (!(true))
					break guiTools$itemDisplay7;
				net.minecraft.world.item.ItemStack guiTools$displayStack7 = menu.getMenuState(3, "8", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$displayStack7 == null || guiTools$displayStack7.isEmpty())
					break guiTools$itemDisplay7;
				boolean guiTools$displayMasked7 = !(false);
				guiGraphics.pose().pushPose();
				try {
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + -92), (1.0F - 1.0f) * (this.topPos + 16), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					if (guiTools$displayMasked7) {
						com.mojang.blaze3d.systems.RenderSystem.setShaderColor(0.8f, 0.0f, 0.0f, 0.5f);
						try {
							guiGraphics.renderFakeItem(guiTools$displayStack7, this.leftPos + -92, this.topPos + 16);
						} finally {
							com.mojang.blaze3d.systems.RenderSystem.setShaderColor(1, 1, 1, 1);
						}
					} else {
						guiGraphics.renderFakeItem(guiTools$displayStack7, this.leftPos + -92, this.topPos + 16);
					}
				} finally {
					guiGraphics.pose().popPose();
				}
			}
			guiTools$itemDisplay8 : {
				if (!(true))
					break guiTools$itemDisplay8;
				net.minecraft.world.item.ItemStack guiTools$displayStack8 = menu.getMenuState(3, "9", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$displayStack8 == null || guiTools$displayStack8.isEmpty())
					break guiTools$itemDisplay8;
				boolean guiTools$displayMasked8 = !(false);
				guiGraphics.pose().pushPose();
				try {
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + -66), (1.0F - 1.0f) * (this.topPos + 16), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					if (guiTools$displayMasked8) {
						com.mojang.blaze3d.systems.RenderSystem.setShaderColor(0.8f, 0.0f, 0.0f, 0.5f);
						try {
							guiGraphics.renderFakeItem(guiTools$displayStack8, this.leftPos + -66, this.topPos + 16);
						} finally {
							com.mojang.blaze3d.systems.RenderSystem.setShaderColor(1, 1, 1, 1);
						}
					} else {
						guiGraphics.renderFakeItem(guiTools$displayStack8, this.leftPos + -66, this.topPos + 16);
					}
				} finally {
					guiGraphics.pose().popPose();
				}
			}
			if (red_bookmark.visible) {
				net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_red.png");
				net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
				net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
				boolean guiTools$mouseOverButton = mouseX >= red_bookmark.getX() && mouseY >= red_bookmark.getY() && mouseX < red_bookmark.getX() + 35 && mouseY < red_bookmark.getY() + 26;
				boolean guiTools$mousePressed = guiTools$mouseOverButton
						&& org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
				net.minecraft.resources.ResourceLocation buttonTexture = guiTools$mousePressed ? guiTools$pressedTexture : guiTools$mouseOverButton ? guiTools$hoveredTexture : guiTools$normalTexture;
				guiTools$alphaBlit(guiGraphics, buttonTexture, red_bookmark.getX(), red_bookmark.getY(), 0, 0, 35, 26, 35, 26);
			}
			guiTools$advancedImage0 : {
				if (yellow_bookmark.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 47;
					int guiTools$visibleHeight = 26;
					yellow_bookmark.setX(this.leftPos + 140 + guiTools$xOffset);
					yellow_bookmark.setY(this.topPos + -72 + guiTools$yOffset);
					yellow_bookmark.setWidth(guiTools$visibleWidth);
					yellow_bookmark.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_yellow.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= yellow_bookmark.getX() && mouseY >= yellow_bookmark.getY() && mouseX < yellow_bookmark.getX() + yellow_bookmark.getWidth() && mouseY < yellow_bookmark.getY() + yellow_bookmark.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$advancedNineSlice(guiGraphics, guiTools$drawTexture, this.leftPos + 140 + guiTools$xOffset, this.topPos + -72 + guiTools$yOffset, guiTools$visibleWidth, guiTools$visibleHeight, 35, 26, 7, 28, 8, 17);
					}
				}
			}
			if (green_bookmark.visible) {
				net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_green.png");
				net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
				net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
				boolean guiTools$mouseOverButton = mouseX >= green_bookmark.getX() && mouseY >= green_bookmark.getY() && mouseX < green_bookmark.getX() + 35 && mouseY < green_bookmark.getY() + 26;
				boolean guiTools$mousePressed = guiTools$mouseOverButton
						&& org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
				net.minecraft.resources.ResourceLocation buttonTexture = guiTools$mousePressed ? guiTools$pressedTexture : guiTools$mouseOverButton ? guiTools$hoveredTexture : guiTools$normalTexture;
				guiTools$alphaBlit(guiGraphics, buttonTexture, green_bookmark.getX(), green_bookmark.getY(), 0, 0, 35, 26, 35, 26);
			}
			if (gray_bookmark.visible) {
				net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_gray.png");
				net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
				net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
				boolean guiTools$mouseOverButton = mouseX >= gray_bookmark.getX() && mouseY >= gray_bookmark.getY() && mouseX < gray_bookmark.getX() + 35 && mouseY < gray_bookmark.getY() + 26;
				boolean guiTools$mousePressed = guiTools$mouseOverButton
						&& org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
				net.minecraft.resources.ResourceLocation buttonTexture = guiTools$mousePressed ? guiTools$pressedTexture : guiTools$mouseOverButton ? guiTools$hoveredTexture : guiTools$normalTexture;
				guiTools$alphaBlit(guiGraphics, buttonTexture, gray_bookmark.getX(), gray_bookmark.getY(), 0, 0, 35, 26, 35, 26);
			}
			if (blue_bookmark.visible) {
				net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_blue.png");
				net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
				net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
				boolean guiTools$mouseOverButton = mouseX >= blue_bookmark.getX() && mouseY >= blue_bookmark.getY() && mouseX < blue_bookmark.getX() + 35 && mouseY < blue_bookmark.getY() + 26;
				boolean guiTools$mousePressed = guiTools$mouseOverButton
						&& org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
				net.minecraft.resources.ResourceLocation buttonTexture = guiTools$mousePressed ? guiTools$pressedTexture : guiTools$mouseOverButton ? guiTools$hoveredTexture : guiTools$normalTexture;
				guiTools$alphaBlit(guiGraphics, buttonTexture, blue_bookmark.getX(), blue_bookmark.getY(), 0, 0, 35, 26, 35, 26);
			}
			if (true) {
				int guiTools$xOffset = 0;
				int guiTools$yOffset = 0;
				int guiTools$visibleWidth = 18;
				int guiTools$visibleHeight = 18;
				net.minecraft.resources.ResourceLocation guiTools$image = guiTools$dynamicTexture("", net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/base_icon.png"));
				if (guiTools$image != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0)
					guiTools$alphaBlit(guiGraphics, guiTools$image, this.leftPos + 148 + guiTools$xOffset, this.topPos + -97 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 18, 18);
			}
			if (true) {
				int guiTools$xOffset = 0;
				int guiTools$yOffset = 0;
				int guiTools$visibleWidth = 18;
				int guiTools$visibleHeight = 18;
				net.minecraft.resources.ResourceLocation guiTools$image = guiTools$dynamicTexture("", net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/food_icon.png"));
				if (guiTools$image != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0)
					guiTools$alphaBlit(guiGraphics, guiTools$image, this.leftPos + 159 + guiTools$xOffset, this.topPos + -68 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 18, 18);
			}
			if (true) {
				int guiTools$xOffset = 0;
				int guiTools$yOffset = 0;
				int guiTools$visibleWidth = 18;
				int guiTools$visibleHeight = 18;
				net.minecraft.resources.ResourceLocation guiTools$image = guiTools$dynamicTexture("", net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/clients_icon.png"));
				if (guiTools$image != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0)
					guiTools$alphaBlit(guiGraphics, guiTools$image, this.leftPos + 149 + guiTools$xOffset, this.topPos + -39 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 18, 18);
			}
			if (true) {
				int guiTools$xOffset = 0;
				int guiTools$yOffset = 0;
				int guiTools$visibleWidth = 18;
				int guiTools$visibleHeight = 18;
				net.minecraft.resources.ResourceLocation guiTools$image = guiTools$dynamicTexture("", net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/appliences_icon.png"));
				if (guiTools$image != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0)
					guiTools$alphaBlit(guiGraphics, guiTools$image, this.leftPos + 149 + guiTools$xOffset, this.topPos + -10 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 18, 18);
			}
			if (true) {
				int guiTools$xOffset = 0;
				int guiTools$yOffset = 0;
				int guiTools$visibleWidth = 18;
				int guiTools$visibleHeight = 18;
				net.minecraft.resources.ResourceLocation guiTools$image = guiTools$dynamicTexture("", net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/stats_icon.png"));
				if (guiTools$image != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0)
					guiTools$alphaBlit(guiGraphics, guiTools$image, this.leftPos + 149 + guiTools$xOffset, this.topPos + 19 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 18, 18);
			}
			if (red_bookmark_copy.visible) {
				net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_purple.png");
				net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
				net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
				boolean guiTools$mouseOverButton = mouseX >= red_bookmark_copy.getX() && mouseY >= red_bookmark_copy.getY() && mouseX < red_bookmark_copy.getX() + 35 && mouseY < red_bookmark_copy.getY() + 26;
				boolean guiTools$mousePressed = guiTools$mouseOverButton
						&& org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
				net.minecraft.resources.ResourceLocation buttonTexture = guiTools$mousePressed ? guiTools$pressedTexture : guiTools$mouseOverButton ? guiTools$hoveredTexture : guiTools$normalTexture;
				guiTools$alphaBlit(guiGraphics, buttonTexture, red_bookmark_copy.getX(), red_bookmark_copy.getY(), 0, 0, 35, 26, 35, 26);
			}
			if (true) {
				int guiTools$xOffset = 0;
				int guiTools$yOffset = 0;
				int guiTools$visibleWidth = 15;
				int guiTools$visibleHeight = 15;
				net.minecraft.resources.ResourceLocation guiTools$image = guiTools$dynamicTexture("", net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/last_page_icon.png"));
				if (guiTools$image != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0)
					guiTools$alphaBlit(guiGraphics, guiTools$image, this.leftPos + -177 + guiTools$xOffset, this.topPos + -96 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 15, 15);
			}
			if (true) {
				int guiTools$xOffset = 0;
				int guiTools$yOffset = 0;
				int guiTools$visibleWidth = 26;
				int guiTools$visibleHeight = 26;
				net.minecraft.resources.ResourceLocation guiTools$image = guiTools$dynamicTexture("", net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png"));
				if (guiTools$image != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0)
					guiTools$alphaBlit(guiGraphics, guiTools$image, this.leftPos + -141 + guiTools$xOffset, this.topPos + -99 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 26, 26);
			}
			if (true) {
				int guiTools$xOffset = 0;
				int guiTools$yOffset = 0;
				int guiTools$visibleWidth = 80;
				int guiTools$visibleHeight = 80;
				net.minecraft.resources.ResourceLocation guiTools$image = guiTools$dynamicTexture("", net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/crafting_icon.png"));
				if (guiTools$image != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0)
					guiTools$alphaBlit(guiGraphics, guiTools$image, this.leftPos + -124 + guiTools$xOffset, this.topPos + -43 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 80, 80);
			}
			guiTools$advancedImage1 : {
				if (button_small_arrow_right.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 12;
					int guiTools$visibleHeight = 12;
					button_small_arrow_right.setX(this.leftPos + -37 + guiTools$xOffset);
					button_small_arrow_right.setY(this.topPos + -43 + guiTools$yOffset);
					button_small_arrow_right.setWidth(guiTools$visibleWidth);
					button_small_arrow_right.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/small_arrow_right.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= button_small_arrow_right.getX() && mouseY >= button_small_arrow_right.getY() && mouseX < button_small_arrow_right.getX() + button_small_arrow_right.getWidth()
							&& mouseY < button_small_arrow_right.getY() + button_small_arrow_right.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + -37 + guiTools$xOffset, this.topPos + -43 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 12, 12);
					}
				}
			}
			guiTools$advancedImage2 : {
				if (button_small_arrow_left.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 12;
					int guiTools$visibleHeight = 12;
					button_small_arrow_left.setX(this.leftPos + -142 + guiTools$xOffset);
					button_small_arrow_left.setY(this.topPos + -43 + guiTools$yOffset);
					button_small_arrow_left.setWidth(guiTools$visibleWidth);
					button_small_arrow_left.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/small_arrow_left.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= button_small_arrow_left.getX() && mouseY >= button_small_arrow_left.getY() && mouseX < button_small_arrow_left.getX() + button_small_arrow_left.getWidth()
							&& mouseY < button_small_arrow_left.getY() + button_small_arrow_left.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + -142 + guiTools$xOffset, this.topPos + -43 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 12, 12);
					}
				}
			}
			guiTools$itemDisplay9 : {
				if (!(true))
					break guiTools$itemDisplay9;
				net.minecraft.world.item.ItemStack guiTools$displayStack9 = menu.getMenuState(3, "0", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$displayStack9 == null || guiTools$displayStack9.isEmpty())
					break guiTools$itemDisplay9;
				boolean guiTools$displayMasked9 = false;
				guiGraphics.pose().pushPose();
				try {
					guiGraphics.pose().translate((1.0F - 1.5f) * (this.leftPos + -140), (1.0F - 1.5f) * (this.topPos + -98), 0.0F);
					guiGraphics.pose().scale(1.5f, 1.5f, 1.0F);
					guiGraphics.renderFakeItem(guiTools$displayStack9, this.leftPos + -140, this.topPos + -98);
				} finally {
					guiGraphics.pose().popPose();
				}
			}
			guiTools$advancedImage3 : {
				if (button_bookmark_magenta_chefsdiarychangedependen.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 21;
					int guiTools$visibleHeight = 21;
					button_bookmark_magenta_chefsdiarychangedependen.setX(this.leftPos + 12 + guiTools$xOffset);
					button_bookmark_magenta_chefsdiarychangedependen.setY(this.topPos + 86 + guiTools$yOffset);
					button_bookmark_magenta_chefsdiarychangedependen.setWidth(guiTools$visibleWidth);
					button_bookmark_magenta_chefsdiarychangedependen.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_magenta.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= button_bookmark_magenta_chefsdiarychangedependen.getX() && mouseY >= button_bookmark_magenta_chefsdiarychangedependen.getY()
							&& mouseX < button_bookmark_magenta_chefsdiarychangedependen.getX() + button_bookmark_magenta_chefsdiarychangedependen.getWidth()
							&& mouseY < button_bookmark_magenta_chefsdiarychangedependen.getY() + button_bookmark_magenta_chefsdiarychangedependen.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + 12 + guiTools$xOffset, this.topPos + 86 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 21, 21);
					}
				}
			}
			guiTools$advancedImage4 : {
				if (button_bookmark_orange_chefsdiarychangedependen.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 21;
					int guiTools$visibleHeight = 21;
					button_bookmark_orange_chefsdiarychangedependen.setX(this.leftPos + 35 + guiTools$xOffset);
					button_bookmark_orange_chefsdiarychangedependen.setY(this.topPos + 86 + guiTools$yOffset);
					button_bookmark_orange_chefsdiarychangedependen.setWidth(guiTools$visibleWidth);
					button_bookmark_orange_chefsdiarychangedependen.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_orange.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= button_bookmark_orange_chefsdiarychangedependen.getX() && mouseY >= button_bookmark_orange_chefsdiarychangedependen.getY()
							&& mouseX < button_bookmark_orange_chefsdiarychangedependen.getX() + button_bookmark_orange_chefsdiarychangedependen.getWidth()
							&& mouseY < button_bookmark_orange_chefsdiarychangedependen.getY() + button_bookmark_orange_chefsdiarychangedependen.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + 35 + guiTools$xOffset, this.topPos + 86 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 21, 21);
					}
				}
			}
			guiTools$advancedImage5 : {
				if (button_bookmark_blood_chefsdiarychangedependen.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 21;
					int guiTools$visibleHeight = 21;
					button_bookmark_blood_chefsdiarychangedependen.setX(this.leftPos + 58 + guiTools$xOffset);
					button_bookmark_blood_chefsdiarychangedependen.setY(this.topPos + 86 + guiTools$yOffset);
					button_bookmark_blood_chefsdiarychangedependen.setWidth(guiTools$visibleWidth);
					button_bookmark_blood_chefsdiarychangedependen.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_blood.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= button_bookmark_blood_chefsdiarychangedependen.getX() && mouseY >= button_bookmark_blood_chefsdiarychangedependen.getY()
							&& mouseX < button_bookmark_blood_chefsdiarychangedependen.getX() + button_bookmark_blood_chefsdiarychangedependen.getWidth()
							&& mouseY < button_bookmark_blood_chefsdiarychangedependen.getY() + button_bookmark_blood_chefsdiarychangedependen.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + 58 + guiTools$xOffset, this.topPos + 86 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 21, 21);
					}
				}
			}
			guiTools$advancedImage6 : {
				if (button_bookmark_white_chefsdiarychangedependen.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 21;
					int guiTools$visibleHeight = 21;
					button_bookmark_white_chefsdiarychangedependen.setX(this.leftPos + 81 + guiTools$xOffset);
					button_bookmark_white_chefsdiarychangedependen.setY(this.topPos + 86 + guiTools$yOffset);
					button_bookmark_white_chefsdiarychangedependen.setWidth(guiTools$visibleWidth);
					button_bookmark_white_chefsdiarychangedependen.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_white.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= button_bookmark_white_chefsdiarychangedependen.getX() && mouseY >= button_bookmark_white_chefsdiarychangedependen.getY()
							&& mouseX < button_bookmark_white_chefsdiarychangedependen.getX() + button_bookmark_white_chefsdiarychangedependen.getWidth()
							&& mouseY < button_bookmark_white_chefsdiarychangedependen.getY() + button_bookmark_white_chefsdiarychangedependen.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + 81 + guiTools$xOffset, this.topPos + 86 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 21, 21);
					}
				}
			}
			guiTools$advancedImage7 : {
				if (net.mcreator.omnichef.procedures.ShowUnselectedDiaryDependentFilterProcedure.execute(entity, 0.0)) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 13;
					int guiTools$visibleHeight = 13;
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/filter_all.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + 16 + guiTools$xOffset, this.topPos + 88 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 13, 13);
					}
				}
			}
			guiTools$advancedImage8 : {
				if (net.mcreator.omnichef.procedures.ShowUnselectedDiaryDependentFilterProcedure.execute(entity, 1.0)) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 13;
					int guiTools$visibleHeight = 13;
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/filter_unlockable.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + 39 + guiTools$xOffset, this.topPos + 88 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 13, 13);
					}
				}
			}
			guiTools$advancedImage9 : {
				if (net.mcreator.omnichef.procedures.ShowUnselectedDiaryDependentFilterProcedure.execute(entity, 2.0)) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 13;
					int guiTools$visibleHeight = 13;
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/filter_locked.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + 62 + guiTools$xOffset, this.topPos + 88 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 13, 13);
					}
				}
			}
			guiTools$advancedImage10 : {
				if (net.mcreator.omnichef.procedures.ShowUnselectedDiaryDependentFilterProcedure.execute(entity, 3.0)) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 13;
					int guiTools$visibleHeight = 13;
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/filter_unlocked.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + 85 + guiTools$xOffset, this.topPos + 88 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 13, 13);
					}
				}
			}
			guiTools$itemDisplay10 : {
				if (!(true))
					break guiTools$itemDisplay10;
				net.minecraft.world.item.ItemStack guiTools$displayStack10 = menu.getMenuState(3, "10", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$displayStack10 == null || guiTools$displayStack10.isEmpty())
					break guiTools$itemDisplay10;
				boolean guiTools$displayMasked10 = false;
				guiGraphics.pose().pushPose();
				try {
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + 13), (1.0F - 1.0f) * (this.topPos + -72), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					guiGraphics.renderFakeItem(guiTools$displayStack10, this.leftPos + 13, this.topPos + -72);
				} finally {
					guiGraphics.pose().popPose();
				}
			}
			guiTools$itemDisplay11 : {
				if (!(true))
					break guiTools$itemDisplay11;
				net.minecraft.world.item.ItemStack guiTools$displayStack11 = menu.getMenuState(3, "11", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$displayStack11 == null || guiTools$displayStack11.isEmpty())
					break guiTools$itemDisplay11;
				boolean guiTools$displayMasked11 = false;
				guiGraphics.pose().pushPose();
				try {
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + 13), (1.0F - 1.0f) * (this.topPos + -46), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					guiGraphics.renderFakeItem(guiTools$displayStack11, this.leftPos + 13, this.topPos + -46);
				} finally {
					guiGraphics.pose().popPose();
				}
			}
			guiTools$itemDisplay12 : {
				if (!(true))
					break guiTools$itemDisplay12;
				net.minecraft.world.item.ItemStack guiTools$displayStack12 = menu.getMenuState(3, "12", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$displayStack12 == null || guiTools$displayStack12.isEmpty())
					break guiTools$itemDisplay12;
				boolean guiTools$displayMasked12 = false;
				guiGraphics.pose().pushPose();
				try {
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + 13), (1.0F - 1.0f) * (this.topPos + -20), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					guiGraphics.renderFakeItem(guiTools$displayStack12, this.leftPos + 13, this.topPos + -20);
				} finally {
					guiGraphics.pose().popPose();
				}
			}
			guiTools$itemDisplay13 : {
				if (!(true))
					break guiTools$itemDisplay13;
				net.minecraft.world.item.ItemStack guiTools$displayStack13 = menu.getMenuState(3, "13", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$displayStack13 == null || guiTools$displayStack13.isEmpty())
					break guiTools$itemDisplay13;
				boolean guiTools$displayMasked13 = false;
				guiGraphics.pose().pushPose();
				try {
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + 13), (1.0F - 1.0f) * (this.topPos + 5), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					guiGraphics.renderFakeItem(guiTools$displayStack13, this.leftPos + 13, this.topPos + 5);
				} finally {
					guiGraphics.pose().popPose();
				}
			}
			guiTools$itemDisplay14 : {
				if (!(true))
					break guiTools$itemDisplay14;
				net.minecraft.world.item.ItemStack guiTools$displayStack14 = menu.getMenuState(3, "14", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$displayStack14 == null || guiTools$displayStack14.isEmpty())
					break guiTools$itemDisplay14;
				boolean guiTools$displayMasked14 = false;
				guiGraphics.pose().pushPose();
				try {
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + 13), (1.0F - 1.0f) * (this.topPos + 31), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					guiGraphics.renderFakeItem(guiTools$displayStack14, this.leftPos + 13, this.topPos + 31);
				} finally {
					guiGraphics.pose().popPose();
				}
			}
			guiTools$itemDisplay15 : {
				if (!(true))
					break guiTools$itemDisplay15;
				net.minecraft.world.item.ItemStack guiTools$displayStack15 = menu.getMenuState(3, "15", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$displayStack15 == null || guiTools$displayStack15.isEmpty())
					break guiTools$itemDisplay15;
				boolean guiTools$displayMasked15 = false;
				guiGraphics.pose().pushPose();
				try {
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + -118), (1.0F - 1.0f) * (this.topPos + -38), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					guiGraphics.renderFakeItem(guiTools$displayStack15, this.leftPos + -118, this.topPos + -38);
				} finally {
					guiGraphics.pose().popPose();
				}
			}
			guiTools$itemDisplay16 : {
				if (!(true))
					break guiTools$itemDisplay16;
				net.minecraft.world.item.ItemStack guiTools$displayStack16 = menu.getMenuState(3, "16", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$displayStack16 == null || guiTools$displayStack16.isEmpty())
					break guiTools$itemDisplay16;
				boolean guiTools$displayMasked16 = false;
				guiGraphics.pose().pushPose();
				try {
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + -92), (1.0F - 1.0f) * (this.topPos + -38), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					guiGraphics.renderFakeItem(guiTools$displayStack16, this.leftPos + -92, this.topPos + -38);
				} finally {
					guiGraphics.pose().popPose();
				}
			}
			guiTools$itemDisplay17 : {
				if (!(true))
					break guiTools$itemDisplay17;
				net.minecraft.world.item.ItemStack guiTools$displayStack17 = menu.getMenuState(3, "17", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$displayStack17 == null || guiTools$displayStack17.isEmpty())
					break guiTools$itemDisplay17;
				boolean guiTools$displayMasked17 = false;
				guiGraphics.pose().pushPose();
				try {
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + -66), (1.0F - 1.0f) * (this.topPos + -38), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					guiGraphics.renderFakeItem(guiTools$displayStack17, this.leftPos + -66, this.topPos + -38);
				} finally {
					guiGraphics.pose().popPose();
				}
			}
			guiTools$itemDisplay18 : {
				if (!(true))
					break guiTools$itemDisplay18;
				net.minecraft.world.item.ItemStack guiTools$displayStack18 = menu.getMenuState(3, "18", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$displayStack18 == null || guiTools$displayStack18.isEmpty())
					break guiTools$itemDisplay18;
				boolean guiTools$displayMasked18 = false;
				guiGraphics.pose().pushPose();
				try {
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + -118), (1.0F - 1.0f) * (this.topPos + -12), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					guiGraphics.renderFakeItem(guiTools$displayStack18, this.leftPos + -118, this.topPos + -12);
				} finally {
					guiGraphics.pose().popPose();
				}
			}
			guiTools$itemDisplay19 : {
				if (!(true))
					break guiTools$itemDisplay19;
				net.minecraft.world.item.ItemStack guiTools$displayStack19 = menu.getMenuState(3, "19", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$displayStack19 == null || guiTools$displayStack19.isEmpty())
					break guiTools$itemDisplay19;
				boolean guiTools$displayMasked19 = false;
				guiGraphics.pose().pushPose();
				try {
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + -92), (1.0F - 1.0f) * (this.topPos + -12), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					guiGraphics.renderFakeItem(guiTools$displayStack19, this.leftPos + -92, this.topPos + -12);
				} finally {
					guiGraphics.pose().popPose();
				}
			}
			guiTools$itemDisplay20 : {
				if (!(true))
					break guiTools$itemDisplay20;
				net.minecraft.world.item.ItemStack guiTools$displayStack20 = menu.getMenuState(3, "20", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$displayStack20 == null || guiTools$displayStack20.isEmpty())
					break guiTools$itemDisplay20;
				boolean guiTools$displayMasked20 = false;
				guiGraphics.pose().pushPose();
				try {
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + -66), (1.0F - 1.0f) * (this.topPos + -12), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					guiGraphics.renderFakeItem(guiTools$displayStack20, this.leftPos + -66, this.topPos + -12);
				} finally {
					guiGraphics.pose().popPose();
				}
			}
			guiTools$itemDisplay21 : {
				if (!(true))
					break guiTools$itemDisplay21;
				net.minecraft.world.item.ItemStack guiTools$displayStack21 = menu.getMenuState(3, "21", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$displayStack21 == null || guiTools$displayStack21.isEmpty())
					break guiTools$itemDisplay21;
				boolean guiTools$displayMasked21 = false;
				guiGraphics.pose().pushPose();
				try {
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + -118), (1.0F - 1.0f) * (this.topPos + 15), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					guiGraphics.renderFakeItem(guiTools$displayStack21, this.leftPos + -118, this.topPos + 15);
				} finally {
					guiGraphics.pose().popPose();
				}
			}
			guiTools$itemDisplay22 : {
				if (!(true))
					break guiTools$itemDisplay22;
				net.minecraft.world.item.ItemStack guiTools$displayStack22 = menu.getMenuState(3, "22", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$displayStack22 == null || guiTools$displayStack22.isEmpty())
					break guiTools$itemDisplay22;
				boolean guiTools$displayMasked22 = false;
				guiGraphics.pose().pushPose();
				try {
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + -92), (1.0F - 1.0f) * (this.topPos + 15), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					guiGraphics.renderFakeItem(guiTools$displayStack22, this.leftPos + -92, this.topPos + 15);
				} finally {
					guiGraphics.pose().popPose();
				}
			}
			guiTools$itemDisplay23 : {
				if (!(true))
					break guiTools$itemDisplay23;
				net.minecraft.world.item.ItemStack guiTools$displayStack23 = menu.getMenuState(3, "23", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$displayStack23 == null || guiTools$displayStack23.isEmpty())
					break guiTools$itemDisplay23;
				boolean guiTools$displayMasked23 = false;
				guiGraphics.pose().pushPose();
				try {
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + -66), (1.0F - 1.0f) * (this.topPos + 15), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					guiGraphics.renderFakeItem(guiTools$displayStack23, this.leftPos + -66, this.topPos + 15);
				} finally {
					guiGraphics.pose().popPose();
				}
			}
			guiTools$advancedImage11 : {
				if (button_next_page_icon_chefsdiarychangedependen.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 15;
					int guiTools$visibleHeight = 15;
					button_next_page_icon_chefsdiarychangedependen.setX(this.leftPos + 108 + guiTools$xOffset);
					button_next_page_icon_chefsdiarychangedependen.setY(this.topPos + 57 + guiTools$yOffset);
					button_next_page_icon_chefsdiarychangedependen.setWidth(guiTools$visibleWidth);
					button_next_page_icon_chefsdiarychangedependen.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/next_page_icon.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= button_next_page_icon_chefsdiarychangedependen.getX() && mouseY >= button_next_page_icon_chefsdiarychangedependen.getY()
							&& mouseX < button_next_page_icon_chefsdiarychangedependen.getX() + button_next_page_icon_chefsdiarychangedependen.getWidth()
							&& mouseY < button_next_page_icon_chefsdiarychangedependen.getY() + button_next_page_icon_chefsdiarychangedependen.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + 108 + guiTools$xOffset, this.topPos + 57 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 15, 15);
					}
				}
			}
			guiTools$advancedImage12 : {
				if (button_next_page_icon_chefsdiarychangedependen_copy.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 15;
					int guiTools$visibleHeight = 15;
					button_next_page_icon_chefsdiarychangedependen_copy.setX(this.leftPos + 7 + guiTools$xOffset);
					button_next_page_icon_chefsdiarychangedependen_copy.setY(this.topPos + 57 + guiTools$yOffset);
					button_next_page_icon_chefsdiarychangedependen_copy.setWidth(guiTools$visibleWidth);
					button_next_page_icon_chefsdiarychangedependen_copy.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/last_page_icon.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= button_next_page_icon_chefsdiarychangedependen_copy.getX() && mouseY >= button_next_page_icon_chefsdiarychangedependen_copy.getY()
							&& mouseX < button_next_page_icon_chefsdiarychangedependen_copy.getX() + button_next_page_icon_chefsdiarychangedependen_copy.getWidth()
							&& mouseY < button_next_page_icon_chefsdiarychangedependen_copy.getY() + button_next_page_icon_chefsdiarychangedependen_copy.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + 7 + guiTools$xOffset, this.topPos + 57 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 15, 15);
					}
				}
			}
			guiTools$itemDisplay24 : {
				if (!(true))
					break guiTools$itemDisplay24;
				net.minecraft.world.item.ItemStack guiTools$displayStack24 = menu.getMenuState(3, "24", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$displayStack24 == null || guiTools$displayStack24.isEmpty())
					break guiTools$itemDisplay24;
				boolean guiTools$displayMasked24 = !(false);
				guiGraphics.pose().pushPose();
				try {
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + 13), (1.0F - 1.0f) * (this.topPos + -72), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					if (guiTools$displayMasked24) {
						com.mojang.blaze3d.systems.RenderSystem.setShaderColor(0.4f, 0.4f, 0.4f, 0.5f);
						try {
							guiGraphics.renderFakeItem(guiTools$displayStack24, this.leftPos + 13, this.topPos + -72);
						} finally {
							com.mojang.blaze3d.systems.RenderSystem.setShaderColor(1, 1, 1, 1);
						}
					} else {
						guiGraphics.renderFakeItem(guiTools$displayStack24, this.leftPos + 13, this.topPos + -72);
					}
				} finally {
					guiGraphics.pose().popPose();
				}
			}
			guiTools$itemDisplay25 : {
				if (!(true))
					break guiTools$itemDisplay25;
				net.minecraft.world.item.ItemStack guiTools$displayStack25 = menu.getMenuState(3, "25", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$displayStack25 == null || guiTools$displayStack25.isEmpty())
					break guiTools$itemDisplay25;
				boolean guiTools$displayMasked25 = !(false);
				guiGraphics.pose().pushPose();
				try {
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + 13), (1.0F - 1.0f) * (this.topPos + -46), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					if (guiTools$displayMasked25) {
						com.mojang.blaze3d.systems.RenderSystem.setShaderColor(0.4f, 0.4f, 0.4f, 0.5f);
						try {
							guiGraphics.renderFakeItem(guiTools$displayStack25, this.leftPos + 13, this.topPos + -46);
						} finally {
							com.mojang.blaze3d.systems.RenderSystem.setShaderColor(1, 1, 1, 1);
						}
					} else {
						guiGraphics.renderFakeItem(guiTools$displayStack25, this.leftPos + 13, this.topPos + -46);
					}
				} finally {
					guiGraphics.pose().popPose();
				}
			}
			guiTools$itemDisplay26 : {
				if (!(true))
					break guiTools$itemDisplay26;
				net.minecraft.world.item.ItemStack guiTools$displayStack26 = menu.getMenuState(3, "26", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$displayStack26 == null || guiTools$displayStack26.isEmpty())
					break guiTools$itemDisplay26;
				boolean guiTools$displayMasked26 = !(false);
				guiGraphics.pose().pushPose();
				try {
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + 13), (1.0F - 1.0f) * (this.topPos + -20), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					if (guiTools$displayMasked26) {
						com.mojang.blaze3d.systems.RenderSystem.setShaderColor(0.4f, 0.4f, 0.4f, 0.5f);
						try {
							guiGraphics.renderFakeItem(guiTools$displayStack26, this.leftPos + 13, this.topPos + -20);
						} finally {
							com.mojang.blaze3d.systems.RenderSystem.setShaderColor(1, 1, 1, 1);
						}
					} else {
						guiGraphics.renderFakeItem(guiTools$displayStack26, this.leftPos + 13, this.topPos + -20);
					}
				} finally {
					guiGraphics.pose().popPose();
				}
			}
			guiTools$itemDisplay27 : {
				if (!(true))
					break guiTools$itemDisplay27;
				net.minecraft.world.item.ItemStack guiTools$displayStack27 = menu.getMenuState(3, "27", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$displayStack27 == null || guiTools$displayStack27.isEmpty())
					break guiTools$itemDisplay27;
				boolean guiTools$displayMasked27 = !(false);
				guiGraphics.pose().pushPose();
				try {
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + 13), (1.0F - 1.0f) * (this.topPos + 5), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					if (guiTools$displayMasked27) {
						com.mojang.blaze3d.systems.RenderSystem.setShaderColor(0.4f, 0.4f, 0.4f, 0.5f);
						try {
							guiGraphics.renderFakeItem(guiTools$displayStack27, this.leftPos + 13, this.topPos + 5);
						} finally {
							com.mojang.blaze3d.systems.RenderSystem.setShaderColor(1, 1, 1, 1);
						}
					} else {
						guiGraphics.renderFakeItem(guiTools$displayStack27, this.leftPos + 13, this.topPos + 5);
					}
				} finally {
					guiGraphics.pose().popPose();
				}
			}
			guiTools$itemDisplay28 : {
				if (!(true))
					break guiTools$itemDisplay28;
				net.minecraft.world.item.ItemStack guiTools$displayStack28 = menu.getMenuState(3, "28", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$displayStack28 == null || guiTools$displayStack28.isEmpty())
					break guiTools$itemDisplay28;
				boolean guiTools$displayMasked28 = !(false);
				guiGraphics.pose().pushPose();
				try {
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + 13), (1.0F - 1.0f) * (this.topPos + 31), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					if (guiTools$displayMasked28) {
						com.mojang.blaze3d.systems.RenderSystem.setShaderColor(0.4f, 0.4f, 0.4f, 0.5f);
						try {
							guiGraphics.renderFakeItem(guiTools$displayStack28, this.leftPos + 13, this.topPos + 31);
						} finally {
							com.mojang.blaze3d.systems.RenderSystem.setShaderColor(1, 1, 1, 1);
						}
					} else {
						guiGraphics.renderFakeItem(guiTools$displayStack28, this.leftPos + 13, this.topPos + 31);
					}
				} finally {
					guiGraphics.pose().popPose();
				}
			}
			guiTools$advancedImage13 : {
				if (button_itemslot_icon.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 18;
					int guiTools$visibleHeight = 18;
					button_itemslot_icon.setX(this.leftPos + -119 + guiTools$xOffset);
					button_itemslot_icon.setY(this.topPos + -38 + guiTools$yOffset);
					button_itemslot_icon.setWidth(guiTools$visibleWidth);
					button_itemslot_icon.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= button_itemslot_icon.getX() && mouseY >= button_itemslot_icon.getY() && mouseX < button_itemslot_icon.getX() + button_itemslot_icon.getWidth()
							&& mouseY < button_itemslot_icon.getY() + button_itemslot_icon.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + -119 + guiTools$xOffset, this.topPos + -38 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 18, 18);
					}
				}
			}
			guiTools$advancedImage14 : {
				if (button_itemslot_icon_2.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 18;
					int guiTools$visibleHeight = 18;
					button_itemslot_icon_2.setX(this.leftPos + -93 + guiTools$xOffset);
					button_itemslot_icon_2.setY(this.topPos + -38 + guiTools$yOffset);
					button_itemslot_icon_2.setWidth(guiTools$visibleWidth);
					button_itemslot_icon_2.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= button_itemslot_icon_2.getX() && mouseY >= button_itemslot_icon_2.getY() && mouseX < button_itemslot_icon_2.getX() + button_itemslot_icon_2.getWidth()
							&& mouseY < button_itemslot_icon_2.getY() + button_itemslot_icon_2.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + -93 + guiTools$xOffset, this.topPos + -38 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 18, 18);
					}
				}
			}
			guiTools$advancedImage15 : {
				if (button_itemslot_icon_3.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 18;
					int guiTools$visibleHeight = 18;
					button_itemslot_icon_3.setX(this.leftPos + -67 + guiTools$xOffset);
					button_itemslot_icon_3.setY(this.topPos + -38 + guiTools$yOffset);
					button_itemslot_icon_3.setWidth(guiTools$visibleWidth);
					button_itemslot_icon_3.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= button_itemslot_icon_3.getX() && mouseY >= button_itemslot_icon_3.getY() && mouseX < button_itemslot_icon_3.getX() + button_itemslot_icon_3.getWidth()
							&& mouseY < button_itemslot_icon_3.getY() + button_itemslot_icon_3.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + -67 + guiTools$xOffset, this.topPos + -38 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 18, 18);
					}
				}
			}
			guiTools$advancedImage16 : {
				if (button_itemslot_icon_4.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 18;
					int guiTools$visibleHeight = 18;
					button_itemslot_icon_4.setX(this.leftPos + -119 + guiTools$xOffset);
					button_itemslot_icon_4.setY(this.topPos + -12 + guiTools$yOffset);
					button_itemslot_icon_4.setWidth(guiTools$visibleWidth);
					button_itemslot_icon_4.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= button_itemslot_icon_4.getX() && mouseY >= button_itemslot_icon_4.getY() && mouseX < button_itemslot_icon_4.getX() + button_itemslot_icon_4.getWidth()
							&& mouseY < button_itemslot_icon_4.getY() + button_itemslot_icon_4.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + -119 + guiTools$xOffset, this.topPos + -12 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 18, 18);
					}
				}
			}
			guiTools$advancedImage17 : {
				if (button_itemslot_icon_5.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 18;
					int guiTools$visibleHeight = 18;
					button_itemslot_icon_5.setX(this.leftPos + -93 + guiTools$xOffset);
					button_itemslot_icon_5.setY(this.topPos + -12 + guiTools$yOffset);
					button_itemslot_icon_5.setWidth(guiTools$visibleWidth);
					button_itemslot_icon_5.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= button_itemslot_icon_5.getX() && mouseY >= button_itemslot_icon_5.getY() && mouseX < button_itemslot_icon_5.getX() + button_itemslot_icon_5.getWidth()
							&& mouseY < button_itemslot_icon_5.getY() + button_itemslot_icon_5.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + -93 + guiTools$xOffset, this.topPos + -12 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 18, 18);
					}
				}
			}
			guiTools$advancedImage18 : {
				if (button_itemslot_icon_6.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 18;
					int guiTools$visibleHeight = 18;
					button_itemslot_icon_6.setX(this.leftPos + -67 + guiTools$xOffset);
					button_itemslot_icon_6.setY(this.topPos + -12 + guiTools$yOffset);
					button_itemslot_icon_6.setWidth(guiTools$visibleWidth);
					button_itemslot_icon_6.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= button_itemslot_icon_6.getX() && mouseY >= button_itemslot_icon_6.getY() && mouseX < button_itemslot_icon_6.getX() + button_itemslot_icon_6.getWidth()
							&& mouseY < button_itemslot_icon_6.getY() + button_itemslot_icon_6.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + -67 + guiTools$xOffset, this.topPos + -12 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 18, 18);
					}
				}
			}
			guiTools$advancedImage19 : {
				if (button_itemslot_icon_7.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 18;
					int guiTools$visibleHeight = 18;
					button_itemslot_icon_7.setX(this.leftPos + -119 + guiTools$xOffset);
					button_itemslot_icon_7.setY(this.topPos + 15 + guiTools$yOffset);
					button_itemslot_icon_7.setWidth(guiTools$visibleWidth);
					button_itemslot_icon_7.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= button_itemslot_icon_7.getX() && mouseY >= button_itemslot_icon_7.getY() && mouseX < button_itemslot_icon_7.getX() + button_itemslot_icon_7.getWidth()
							&& mouseY < button_itemslot_icon_7.getY() + button_itemslot_icon_7.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + -119 + guiTools$xOffset, this.topPos + 15 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 18, 18);
					}
				}
			}
			guiTools$advancedImage20 : {
				if (button_itemslot_icon_8.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 18;
					int guiTools$visibleHeight = 18;
					button_itemslot_icon_8.setX(this.leftPos + -93 + guiTools$xOffset);
					button_itemslot_icon_8.setY(this.topPos + 15 + guiTools$yOffset);
					button_itemslot_icon_8.setWidth(guiTools$visibleWidth);
					button_itemslot_icon_8.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= button_itemslot_icon_8.getX() && mouseY >= button_itemslot_icon_8.getY() && mouseX < button_itemslot_icon_8.getX() + button_itemslot_icon_8.getWidth()
							&& mouseY < button_itemslot_icon_8.getY() + button_itemslot_icon_8.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + -93 + guiTools$xOffset, this.topPos + 15 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 18, 18);
					}
				}
			}
			guiTools$advancedImage21 : {
				if (button_itemslot_icon_9.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 18;
					int guiTools$visibleHeight = 18;
					button_itemslot_icon_9.setX(this.leftPos + -67 + guiTools$xOffset);
					button_itemslot_icon_9.setY(this.topPos + 15 + guiTools$yOffset);
					button_itemslot_icon_9.setWidth(guiTools$visibleWidth);
					button_itemslot_icon_9.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= button_itemslot_icon_9.getX() && mouseY >= button_itemslot_icon_9.getY() && mouseX < button_itemslot_icon_9.getX() + button_itemslot_icon_9.getWidth()
							&& mouseY < button_itemslot_icon_9.getY() + button_itemslot_icon_9.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + -67 + guiTools$xOffset, this.topPos + 15 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 18, 18);
					}
				}
			}
			guiTools$advancedImage22 : {
				if (button_itemslot_icon_10.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 18;
					int guiTools$visibleHeight = 18;
					button_itemslot_icon_10.setX(this.leftPos + 12 + guiTools$xOffset);
					button_itemslot_icon_10.setY(this.topPos + -73 + guiTools$yOffset);
					button_itemslot_icon_10.setWidth(guiTools$visibleWidth);
					button_itemslot_icon_10.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= button_itemslot_icon_10.getX() && mouseY >= button_itemslot_icon_10.getY() && mouseX < button_itemslot_icon_10.getX() + button_itemslot_icon_10.getWidth()
							&& mouseY < button_itemslot_icon_10.getY() + button_itemslot_icon_10.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + 12 + guiTools$xOffset, this.topPos + -73 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 18, 18);
					}
				}
			}
			guiTools$advancedImage23 : {
				if (button_itemslot_icon_11.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 18;
					int guiTools$visibleHeight = 18;
					button_itemslot_icon_11.setX(this.leftPos + 12 + guiTools$xOffset);
					button_itemslot_icon_11.setY(this.topPos + -47 + guiTools$yOffset);
					button_itemslot_icon_11.setWidth(guiTools$visibleWidth);
					button_itemslot_icon_11.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= button_itemslot_icon_11.getX() && mouseY >= button_itemslot_icon_11.getY() && mouseX < button_itemslot_icon_11.getX() + button_itemslot_icon_11.getWidth()
							&& mouseY < button_itemslot_icon_11.getY() + button_itemslot_icon_11.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + 12 + guiTools$xOffset, this.topPos + -47 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 18, 18);
					}
				}
			}
			guiTools$advancedImage24 : {
				if (button_itemslot_icon_12.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 18;
					int guiTools$visibleHeight = 18;
					button_itemslot_icon_12.setX(this.leftPos + 12 + guiTools$xOffset);
					button_itemslot_icon_12.setY(this.topPos + -21 + guiTools$yOffset);
					button_itemslot_icon_12.setWidth(guiTools$visibleWidth);
					button_itemslot_icon_12.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= button_itemslot_icon_12.getX() && mouseY >= button_itemslot_icon_12.getY() && mouseX < button_itemslot_icon_12.getX() + button_itemslot_icon_12.getWidth()
							&& mouseY < button_itemslot_icon_12.getY() + button_itemslot_icon_12.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + 12 + guiTools$xOffset, this.topPos + -21 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 18, 18);
					}
				}
			}
			guiTools$advancedImage25 : {
				if (button_itemslot_icon_13.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 18;
					int guiTools$visibleHeight = 18;
					button_itemslot_icon_13.setX(this.leftPos + 12 + guiTools$xOffset);
					button_itemslot_icon_13.setY(this.topPos + 4 + guiTools$yOffset);
					button_itemslot_icon_13.setWidth(guiTools$visibleWidth);
					button_itemslot_icon_13.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= button_itemslot_icon_13.getX() && mouseY >= button_itemslot_icon_13.getY() && mouseX < button_itemslot_icon_13.getX() + button_itemslot_icon_13.getWidth()
							&& mouseY < button_itemslot_icon_13.getY() + button_itemslot_icon_13.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + 12 + guiTools$xOffset, this.topPos + 4 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 18, 18);
					}
				}
			}
			guiTools$advancedImage26 : {
				if (button_itemslot_icon_14.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 18;
					int guiTools$visibleHeight = 18;
					button_itemslot_icon_14.setX(this.leftPos + 12 + guiTools$xOffset);
					button_itemslot_icon_14.setY(this.topPos + 30 + guiTools$yOffset);
					button_itemslot_icon_14.setWidth(guiTools$visibleWidth);
					button_itemslot_icon_14.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= button_itemslot_icon_14.getX() && mouseY >= button_itemslot_icon_14.getY() && mouseX < button_itemslot_icon_14.getX() + button_itemslot_icon_14.getWidth()
							&& mouseY < button_itemslot_icon_14.getY() + button_itemslot_icon_14.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + 12 + guiTools$xOffset, this.topPos + 30 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 18, 18);
					}
				}
			}
			guiTools$advancedImage27 : {
				if (button_bookmark_magenta_chefsdiarychangedependen_2.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 21;
					int guiTools$visibleHeight = 29;
					button_bookmark_magenta_chefsdiarychangedependen_2.setX(this.leftPos + 12 + guiTools$xOffset);
					button_bookmark_magenta_chefsdiarychangedependen_2.setY(this.topPos + 86 + guiTools$yOffset);
					button_bookmark_magenta_chefsdiarychangedependen_2.setWidth(guiTools$visibleWidth);
					button_bookmark_magenta_chefsdiarychangedependen_2.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_magenta.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= button_bookmark_magenta_chefsdiarychangedependen_2.getX() && mouseY >= button_bookmark_magenta_chefsdiarychangedependen_2.getY()
							&& mouseX < button_bookmark_magenta_chefsdiarychangedependen_2.getX() + button_bookmark_magenta_chefsdiarychangedependen_2.getWidth()
							&& mouseY < button_bookmark_magenta_chefsdiarychangedependen_2.getY() + button_bookmark_magenta_chefsdiarychangedependen_2.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$advancedNineSlice(guiGraphics, guiTools$drawTexture, this.leftPos + 12 + guiTools$xOffset, this.topPos + 86 + guiTools$yOffset, guiTools$visibleWidth, guiTools$visibleHeight, 21, 21, 7, 14, 3, 15);
					}
				}
			}
			guiTools$advancedImage28 : {
				if (button_bookmark_orange_chefsdiarychangedependen_2.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 21;
					int guiTools$visibleHeight = 29;
					button_bookmark_orange_chefsdiarychangedependen_2.setX(this.leftPos + 35 + guiTools$xOffset);
					button_bookmark_orange_chefsdiarychangedependen_2.setY(this.topPos + 86 + guiTools$yOffset);
					button_bookmark_orange_chefsdiarychangedependen_2.setWidth(guiTools$visibleWidth);
					button_bookmark_orange_chefsdiarychangedependen_2.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_orange.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= button_bookmark_orange_chefsdiarychangedependen_2.getX() && mouseY >= button_bookmark_orange_chefsdiarychangedependen_2.getY()
							&& mouseX < button_bookmark_orange_chefsdiarychangedependen_2.getX() + button_bookmark_orange_chefsdiarychangedependen_2.getWidth()
							&& mouseY < button_bookmark_orange_chefsdiarychangedependen_2.getY() + button_bookmark_orange_chefsdiarychangedependen_2.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$advancedNineSlice(guiGraphics, guiTools$drawTexture, this.leftPos + 35 + guiTools$xOffset, this.topPos + 86 + guiTools$yOffset, guiTools$visibleWidth, guiTools$visibleHeight, 21, 21, 7, 14, 3, 15);
					}
				}
			}
			guiTools$advancedImage29 : {
				if (button_bookmark_blood_chefsdiarychangedependen_2.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 21;
					int guiTools$visibleHeight = 29;
					button_bookmark_blood_chefsdiarychangedependen_2.setX(this.leftPos + 58 + guiTools$xOffset);
					button_bookmark_blood_chefsdiarychangedependen_2.setY(this.topPos + 86 + guiTools$yOffset);
					button_bookmark_blood_chefsdiarychangedependen_2.setWidth(guiTools$visibleWidth);
					button_bookmark_blood_chefsdiarychangedependen_2.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_blood.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= button_bookmark_blood_chefsdiarychangedependen_2.getX() && mouseY >= button_bookmark_blood_chefsdiarychangedependen_2.getY()
							&& mouseX < button_bookmark_blood_chefsdiarychangedependen_2.getX() + button_bookmark_blood_chefsdiarychangedependen_2.getWidth()
							&& mouseY < button_bookmark_blood_chefsdiarychangedependen_2.getY() + button_bookmark_blood_chefsdiarychangedependen_2.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$advancedNineSlice(guiGraphics, guiTools$drawTexture, this.leftPos + 58 + guiTools$xOffset, this.topPos + 86 + guiTools$yOffset, guiTools$visibleWidth, guiTools$visibleHeight, 21, 21, 7, 14, 3, 15);
					}
				}
			}
			guiTools$advancedImage30 : {
				if (button_bookmark_white_chefsdiarychangedependen_2.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 21;
					int guiTools$visibleHeight = 29;
					button_bookmark_white_chefsdiarychangedependen_2.setX(this.leftPos + 81 + guiTools$xOffset);
					button_bookmark_white_chefsdiarychangedependen_2.setY(this.topPos + 86 + guiTools$yOffset);
					button_bookmark_white_chefsdiarychangedependen_2.setWidth(guiTools$visibleWidth);
					button_bookmark_white_chefsdiarychangedependen_2.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_white.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= button_bookmark_white_chefsdiarychangedependen_2.getX() && mouseY >= button_bookmark_white_chefsdiarychangedependen_2.getY()
							&& mouseX < button_bookmark_white_chefsdiarychangedependen_2.getX() + button_bookmark_white_chefsdiarychangedependen_2.getWidth()
							&& mouseY < button_bookmark_white_chefsdiarychangedependen_2.getY() + button_bookmark_white_chefsdiarychangedependen_2.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$advancedNineSlice(guiGraphics, guiTools$drawTexture, this.leftPos + 81 + guiTools$xOffset, this.topPos + 86 + guiTools$yOffset, guiTools$visibleWidth, guiTools$visibleHeight, 21, 21, 7, 14, 3, 15);
					}
				}
			}
			guiTools$advancedImage31 : {
				if (net.mcreator.omnichef.procedures.ShowSelectedDiaryDependentFilterProcedure.execute(entity, 0.0)) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 13;
					int guiTools$visibleHeight = 13;
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/filter_all.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + 16 + guiTools$xOffset, this.topPos + 94 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 13, 13);
					}
				}
			}
			guiTools$advancedImage32 : {
				if (net.mcreator.omnichef.procedures.ShowSelectedDiaryDependentFilterProcedure.execute(entity, 1.0)) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 13;
					int guiTools$visibleHeight = 13;
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/filter_unlockable.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + 39 + guiTools$xOffset, this.topPos + 94 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 13, 13);
					}
				}
			}
			guiTools$advancedImage33 : {
				if (net.mcreator.omnichef.procedures.ShowSelectedDiaryDependentFilterProcedure.execute(entity, 2.0)) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 13;
					int guiTools$visibleHeight = 13;
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/filter_locked.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + 62 + guiTools$xOffset, this.topPos + 94 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 13, 13);
					}
				}
			}
			guiTools$advancedImage34 : {
				if (net.mcreator.omnichef.procedures.ShowSelectedDiaryDependentFilterProcedure.execute(entity, 3.0)) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 13;
					int guiTools$visibleHeight = 13;
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/filter_unlocked.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + 85 + guiTools$xOffset, this.topPos + 94 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 13, 13);
					}
				}
			}
			guiTools$advancedImage35 : {
				if (button_small_arrow_right_2.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 12;
					int guiTools$visibleHeight = 12;
					button_small_arrow_right_2.setX(this.leftPos + -48 + guiTools$xOffset);
					button_small_arrow_right_2.setY(this.topPos + -100 + guiTools$yOffset);
					button_small_arrow_right_2.setWidth(guiTools$visibleWidth);
					button_small_arrow_right_2.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/small_arrow_right.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= button_small_arrow_right_2.getX() && mouseY >= button_small_arrow_right_2.getY() && mouseX < button_small_arrow_right_2.getX() + button_small_arrow_right_2.getWidth()
							&& mouseY < button_small_arrow_right_2.getY() + button_small_arrow_right_2.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + -48 + guiTools$xOffset, this.topPos + -100 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 12, 12);
					}
				}
			}
			guiTools$advancedImage36 : {
				if (button_small_arrow_left_2.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 12;
					int guiTools$visibleHeight = 12;
					button_small_arrow_left_2.setX(this.leftPos + -112 + guiTools$xOffset);
					button_small_arrow_left_2.setY(this.topPos + -100 + guiTools$yOffset);
					button_small_arrow_left_2.setWidth(guiTools$visibleWidth);
					button_small_arrow_left_2.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/small_arrow_left.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= button_small_arrow_left_2.getX() && mouseY >= button_small_arrow_left_2.getY() && mouseX < button_small_arrow_left_2.getX() + button_small_arrow_left_2.getWidth()
							&& mouseY < button_small_arrow_left_2.getY() + button_small_arrow_left_2.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + -112 + guiTools$xOffset, this.topPos + -100 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 12, 12);
					}
				}
			}
		}
		RenderSystem.disableBlend();
	}

	@Override
	public boolean keyPressed(int key, int b, int c) {
		if (key == 256) {
			this.minecraft.player.closeContainer();
			return true;
		}
		return super.keyPressed(key, b, c);
	}

	@Override
	protected void renderLabels(GuiGraphics guiGraphics, int mouseX, int mouseY) {
		if (true)
			this.guiTools$renderSizedTextLabel(guiGraphics, menu.getMenuState(0, "gui_tools:sized:sized_text_label_text_label_copy", "Tier and type"), -113, -78, 98,
					(0xFF000000 | (menu.getMenuState(2, "gui_tools:text_color:sized_text_label_text_label_copy", 3947580.0).intValue() & 0xFFFFFF)), false, 1.00F, 0);
		if (true)
			this.guiTools$renderSizedTextLabel(guiGraphics, menu.getMenuState(0, "gui_tools:sized:sized_text_label_text_label_copy_copy", "State"), -142, -67, 120,
					(0xFF000000 | (menu.getMenuState(2, "gui_tools:text_color:sized_text_label_text_label_copy_copy", 3947580.0).intValue() & 0xFFFFFF)), false, 1.00F, 0);
		if (true)
			this.guiTools$renderSizedTextLabel(guiGraphics, menu.getMenuState(0, "gui_tools:sized:sized_text_label_text_label_copy_copy_copy_copy_copy_2", "Unlocks 4 new recipes"), -142, 62, 120,
					(0xFF000000 | (menu.getMenuState(2, "gui_tools:text_color:sized_text_label_text_label_copy_copy_copy_copy_copy_2", 3947580.0).intValue() & 0xFFFFFF)), false, 1.00F, 0);
		if (true)
			this.guiTools$renderSizedTextLabel(guiGraphics, menu.getMenuState(0, "gui_tools:sized:sized_text_label_text_label_copy_copy_copy_copy", "Cooking ingredient only"), -142, 52, 120,
					(0xFF000000 | (menu.getMenuState(2, "gui_tools:text_color:sized_text_label_text_label_copy_copy_copy_copy", 3947580.0).intValue() & 0xFFFFFF)), false, 1.00F, 0);
		if (true)
			this.guiTools$renderSizedTextLabel(guiGraphics, menu.getMenuState(0, "gui_tools:sized:sized_text_label_text_label_copy_copy_copy_copy_copy", "Used in 27 dishes"), 7, -98, 120,
					(0xFF000000 | (menu.getMenuState(2, "gui_tools:text_color:sized_text_label_text_label_copy_copy_copy_copy_copy", 3947580.0).intValue() & 0xFFFFFF)), false, 1.00F, 0);
		if (true)
			this.guiTools$renderSizedTextLabel(guiGraphics, menu.getMenuState(0, "gui_tools:sized:sized_text_label_text_label_copy_copy_copy_copy_copy_copy", "Name of filter"), 7, -88, 120,
					(0xFF000000 | (menu.getMenuState(2, "gui_tools:text_color:sized_text_label_text_label_copy_copy_copy_copy_copy_copy", 3947580.0).intValue() & 0xFFFFFF)), false, 1.00F, 0);
		if (true)
			this.guiTools$renderSizedTextLabel(guiGraphics, menu.getMenuState(0, "gui_tools:sized:sized_text_label_page_1_1", "Page 1 / 1"), 32, 60, 68,
					(0xFF000000 | (menu.getMenuState(2, "gui_tools:text_color:sized_text_label_page_1_1", 3947580.0).intValue() & 0xFFFFFF)), false, 1.00F, 2);
		if (true)
			guiTools$renderAdvancedText(guiGraphics, this.font, menu.getMenuState(0, "gui_tools:sized:label_item_name", "Item name"), -113, -87, this.leftPos, this.topPos, 98, 10,
					(0xFF000000 | (menu.getMenuState(2, "gui_tools:text_color:label_item_name", 3947580.0).intValue() & 0xFFFFFF)), false, 1.0F, false, 2, 0, 0, "");
		if (true)
			guiTools$renderAdvancedText(guiGraphics, this.font, menu.getMenuState(0, "gui_tools:sized:sized_text_label_text_label_copy_2", "Recipe: 1 / 1"), -138, 40, this.leftPos, this.topPos, 103, 10,
					(0xFF000000 | (menu.getMenuState(2, "gui_tools:text_color:sized_text_label_text_label_copy_2", 3947580.0).intValue() & 0xFFFFFF)), false, 1.0F, false, 0, 2, 0, "");
		if (true)
			guiTools$renderAdvancedText(guiGraphics, this.font, menu.getMenuState(0, "gui_tools:sized:dependent_row_0", "Need 1 to Unlock"), 36, -66, this.leftPos, this.topPos, 95, 10,
					(0xFF000000 | (menu.getMenuState(2, "gui_tools:text_color:dependent_row_0", 3947580.0).intValue() & 0xFFFFFF)), false, 1.0F, false, 2, 0, 0, "");
		if (true)
			guiTools$renderAdvancedText(guiGraphics, this.font, menu.getMenuState(0, "gui_tools:sized:dependent_row_1", "Need 1 to Unlock"), 36, -41, this.leftPos, this.topPos, 95, 10,
					(0xFF000000 | (menu.getMenuState(2, "gui_tools:text_color:dependent_row_1", 3947580.0).intValue() & 0xFFFFFF)), false, 1.0F, false, 2, 0, 0, "");
		if (true)
			guiTools$renderAdvancedText(guiGraphics, this.font, menu.getMenuState(0, "gui_tools:sized:dependent_row_2", "Need 1 to Unlock"), 36, -15, this.leftPos, this.topPos, 95, 10,
					(0xFF000000 | (menu.getMenuState(2, "gui_tools:text_color:dependent_row_2", 3947580.0).intValue() & 0xFFFFFF)), false, 1.0F, false, 2, 0, 0, "");
		if (true)
			guiTools$renderAdvancedText(guiGraphics, this.font, menu.getMenuState(0, "gui_tools:sized:dependent_row_3", "Need 1 to Unlock"), 36, 10, this.leftPos, this.topPos, 95, 10,
					(0xFF000000 | (menu.getMenuState(2, "gui_tools:text_color:dependent_row_3", 3947580.0).intValue() & 0xFFFFFF)), false, 1.0F, false, 2, 0, 0, "");
		if (true)
			guiTools$renderAdvancedText(guiGraphics, this.font, menu.getMenuState(0, "gui_tools:sized:dependent_row_4", "Need 1 to Unlock"), 36, 35, this.leftPos, this.topPos, 95, 10,
					(0xFF000000 | (menu.getMenuState(2, "gui_tools:text_color:dependent_row_4", 3947580.0).intValue() & 0xFFFFFF)), false, 1.0F, false, 2, 0, 0, "");
		if (true)
			guiTools$renderAdvancedText(guiGraphics, this.font, menu.getMenuState(0, "gui_tools:sized:recipe_stations", "Requires: Furnace\n"), -141, -57, this.leftPos, this.topPos, 120, 10,
					(0xFF000000 | (menu.getMenuState(2, "gui_tools:text_color:recipe_stations", 3947580.0).intValue() & 0xFFFFFF)), false, 1.0F, false, 2, 0, 0, "");
		if (true)
			guiTools$renderAdvancedText(guiGraphics, this.font, menu.getMenuState(0, "gui_tools:sized:label_variant_page", "variant page"), -95, -99, this.leftPos, this.topPos, 43, 9,
					(0xFF000000 | (menu.getMenuState(2, "gui_tools:text_color:label_variant_page", 3947580.0).intValue() & 0xFFFFFF)), false, 1.0F, true, 2, 2, 0, "");
	}

	@Override
	public void init() {
		super.init();
		red_bookmark = new net.minecraft.client.gui.components.ImageButton(this.leftPos + 140, this.topPos + -101, 35, 26, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_red.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_red.png")), e -> {
					int x = ChefsDiaryItemDetailsGUIScreen.this.x;
					int y = ChefsDiaryItemDetailsGUIScreen.this.y;
					if (true) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage(0, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage.handleButtonAction(entity, 0, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
				// Rendered manually in the ordered GUI layer block.
			}
		};
		this.addRenderableWidget(red_bookmark);
		green_bookmark = new net.minecraft.client.gui.components.ImageButton(this.leftPos + 140, this.topPos + -43, 35, 26, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_green.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_green.png")), e -> {
					int x = ChefsDiaryItemDetailsGUIScreen.this.x;
					int y = ChefsDiaryItemDetailsGUIScreen.this.y;
					if (true) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage(2, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage.handleButtonAction(entity, 2, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
				// Rendered manually in the ordered GUI layer block.
			}
		};
		this.addRenderableWidget(green_bookmark);
		gray_bookmark = new net.minecraft.client.gui.components.ImageButton(this.leftPos + 140, this.topPos + -14, 35, 26, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_gray.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_gray.png")), e -> {
					int x = ChefsDiaryItemDetailsGUIScreen.this.x;
					int y = ChefsDiaryItemDetailsGUIScreen.this.y;
					if (true) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage(3, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage.handleButtonAction(entity, 3, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
				// Rendered manually in the ordered GUI layer block.
			}
		};
		this.addRenderableWidget(gray_bookmark);
		blue_bookmark = new net.minecraft.client.gui.components.ImageButton(this.leftPos + 140, this.topPos + 15, 35, 26, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_blue.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_blue.png")), e -> {
					int x = ChefsDiaryItemDetailsGUIScreen.this.x;
					int y = ChefsDiaryItemDetailsGUIScreen.this.y;
					if (true) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage(4, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage.handleButtonAction(entity, 4, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
				// Rendered manually in the ordered GUI layer block.
			}
		};
		this.addRenderableWidget(blue_bookmark);
		red_bookmark_copy = new net.minecraft.client.gui.components.ImageButton(this.leftPos + -189, this.topPos + -101, 35, 26, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_purple.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_purple.png")), e -> {
					int x = ChefsDiaryItemDetailsGUIScreen.this.x;
					int y = ChefsDiaryItemDetailsGUIScreen.this.y;
					if (true) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage(5, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage.handleButtonAction(entity, 5, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
				// Rendered manually in the ordered GUI layer block.
			}
		};
		this.addRenderableWidget(red_bookmark_copy);
		yellow_bookmark = new net.minecraft.client.gui.components.ImageButton(this.leftPos + 140, this.topPos + -72, 47, 26, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_yellow.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_yellow.png")), e -> {
					int x = ChefsDiaryItemDetailsGUIScreen.this.x;
					int y = ChefsDiaryItemDetailsGUIScreen.this.y;
					if (true) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage(1, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage.handleButtonAction(entity, 1, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(yellow_bookmark);
		button_small_arrow_right = new net.minecraft.client.gui.components.ImageButton(this.leftPos + -37, this.topPos + -43, 12, 12, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/small_arrow_right.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/small_arrow_right.png")), e -> {
					int x = ChefsDiaryItemDetailsGUIScreen.this.x;
					int y = ChefsDiaryItemDetailsGUIScreen.this.y;
					if (true) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage(6, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage.handleButtonAction(entity, 6, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(button_small_arrow_right);
		button_small_arrow_left = new net.minecraft.client.gui.components.ImageButton(this.leftPos + -142, this.topPos + -43, 12, 12, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/small_arrow_left.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/small_arrow_left.png")), e -> {
					int x = ChefsDiaryItemDetailsGUIScreen.this.x;
					int y = ChefsDiaryItemDetailsGUIScreen.this.y;
					if (true) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage(7, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage.handleButtonAction(entity, 7, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(button_small_arrow_left);
		button_bookmark_magenta_chefsdiarychangedependen = new net.minecraft.client.gui.components.ImageButton(this.leftPos + 12, this.topPos + 86, 21, 21, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_magenta.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_magenta.png")), e -> {
					int x = ChefsDiaryItemDetailsGUIScreen.this.x;
					int y = ChefsDiaryItemDetailsGUIScreen.this.y;
					if (net.mcreator.omnichef.procedures.ShowUnselectedDiaryDependentFilterProcedure.execute(entity, 0.0)) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage(8, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage.handleButtonAction(entity, 8, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(button_bookmark_magenta_chefsdiarychangedependen);
		button_bookmark_orange_chefsdiarychangedependen = new net.minecraft.client.gui.components.ImageButton(this.leftPos + 35, this.topPos + 86, 21, 21, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_orange.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_orange.png")), e -> {
					int x = ChefsDiaryItemDetailsGUIScreen.this.x;
					int y = ChefsDiaryItemDetailsGUIScreen.this.y;
					if (net.mcreator.omnichef.procedures.ShowUnselectedDiaryDependentFilterProcedure.execute(entity, 1.0)) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage(9, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage.handleButtonAction(entity, 9, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(button_bookmark_orange_chefsdiarychangedependen);
		button_bookmark_blood_chefsdiarychangedependen = new net.minecraft.client.gui.components.ImageButton(this.leftPos + 58, this.topPos + 86, 21, 21, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_blood.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_blood.png")), e -> {
					int x = ChefsDiaryItemDetailsGUIScreen.this.x;
					int y = ChefsDiaryItemDetailsGUIScreen.this.y;
					if (net.mcreator.omnichef.procedures.ShowUnselectedDiaryDependentFilterProcedure.execute(entity, 2.0)) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage(10, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage.handleButtonAction(entity, 10, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(button_bookmark_blood_chefsdiarychangedependen);
		button_bookmark_white_chefsdiarychangedependen = new net.minecraft.client.gui.components.ImageButton(this.leftPos + 81, this.topPos + 86, 21, 21, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_white.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_white.png")), e -> {
					int x = ChefsDiaryItemDetailsGUIScreen.this.x;
					int y = ChefsDiaryItemDetailsGUIScreen.this.y;
					if (net.mcreator.omnichef.procedures.ShowUnselectedDiaryDependentFilterProcedure.execute(entity, 3.0)) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage(11, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage.handleButtonAction(entity, 11, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(button_bookmark_white_chefsdiarychangedependen);
		button_next_page_icon_chefsdiarychangedependen = new net.minecraft.client.gui.components.ImageButton(this.leftPos + 108, this.topPos + 57, 15, 15, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/next_page_icon.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/next_page_icon.png")), e -> {
					int x = ChefsDiaryItemDetailsGUIScreen.this.x;
					int y = ChefsDiaryItemDetailsGUIScreen.this.y;
					if (true) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage(12, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage.handleButtonAction(entity, 12, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(button_next_page_icon_chefsdiarychangedependen);
		button_next_page_icon_chefsdiarychangedependen_copy = new net.minecraft.client.gui.components.ImageButton(this.leftPos + 7, this.topPos + 57, 15, 15, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/last_page_icon.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/last_page_icon.png")), e -> {
					int x = ChefsDiaryItemDetailsGUIScreen.this.x;
					int y = ChefsDiaryItemDetailsGUIScreen.this.y;
					if (true) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage(13, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage.handleButtonAction(entity, 13, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(button_next_page_icon_chefsdiarychangedependen_copy);
		button_itemslot_icon = new net.minecraft.client.gui.components.ImageButton(this.leftPos + -119, this.topPos + -38, 18, 18, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png")), e -> {
					int x = ChefsDiaryItemDetailsGUIScreen.this.x;
					int y = ChefsDiaryItemDetailsGUIScreen.this.y;
					if (true) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage(14, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage.handleButtonAction(entity, 14, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(button_itemslot_icon);
		button_itemslot_icon_2 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + -93, this.topPos + -38, 18, 18, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png")), e -> {
					int x = ChefsDiaryItemDetailsGUIScreen.this.x;
					int y = ChefsDiaryItemDetailsGUIScreen.this.y;
					if (true) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage(15, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage.handleButtonAction(entity, 15, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(button_itemslot_icon_2);
		button_itemslot_icon_3 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + -67, this.topPos + -38, 18, 18, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png")), e -> {
					int x = ChefsDiaryItemDetailsGUIScreen.this.x;
					int y = ChefsDiaryItemDetailsGUIScreen.this.y;
					if (true) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage(16, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage.handleButtonAction(entity, 16, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(button_itemslot_icon_3);
		button_itemslot_icon_4 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + -119, this.topPos + -12, 18, 18, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png")), e -> {
					int x = ChefsDiaryItemDetailsGUIScreen.this.x;
					int y = ChefsDiaryItemDetailsGUIScreen.this.y;
					if (true) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage(17, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage.handleButtonAction(entity, 17, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(button_itemslot_icon_4);
		button_itemslot_icon_5 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + -93, this.topPos + -12, 18, 18, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png")), e -> {
					int x = ChefsDiaryItemDetailsGUIScreen.this.x;
					int y = ChefsDiaryItemDetailsGUIScreen.this.y;
					if (true) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage(18, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage.handleButtonAction(entity, 18, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(button_itemslot_icon_5);
		button_itemslot_icon_6 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + -67, this.topPos + -12, 18, 18, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png")), e -> {
					int x = ChefsDiaryItemDetailsGUIScreen.this.x;
					int y = ChefsDiaryItemDetailsGUIScreen.this.y;
					if (true) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage(19, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage.handleButtonAction(entity, 19, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(button_itemslot_icon_6);
		button_itemslot_icon_7 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + -119, this.topPos + 15, 18, 18, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png")), e -> {
					int x = ChefsDiaryItemDetailsGUIScreen.this.x;
					int y = ChefsDiaryItemDetailsGUIScreen.this.y;
					if (true) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage(20, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage.handleButtonAction(entity, 20, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(button_itemslot_icon_7);
		button_itemslot_icon_8 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + -93, this.topPos + 15, 18, 18, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png")), e -> {
					int x = ChefsDiaryItemDetailsGUIScreen.this.x;
					int y = ChefsDiaryItemDetailsGUIScreen.this.y;
					if (true) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage(21, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage.handleButtonAction(entity, 21, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(button_itemslot_icon_8);
		button_itemslot_icon_9 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + -67, this.topPos + 15, 18, 18, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png")), e -> {
					int x = ChefsDiaryItemDetailsGUIScreen.this.x;
					int y = ChefsDiaryItemDetailsGUIScreen.this.y;
					if (true) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage(22, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage.handleButtonAction(entity, 22, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(button_itemslot_icon_9);
		button_itemslot_icon_10 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + 12, this.topPos + -73, 18, 18, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png")), e -> {
					int x = ChefsDiaryItemDetailsGUIScreen.this.x;
					int y = ChefsDiaryItemDetailsGUIScreen.this.y;
					if (true) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage(23, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage.handleButtonAction(entity, 23, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(button_itemslot_icon_10);
		button_itemslot_icon_11 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + 12, this.topPos + -47, 18, 18, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png")), e -> {
					int x = ChefsDiaryItemDetailsGUIScreen.this.x;
					int y = ChefsDiaryItemDetailsGUIScreen.this.y;
					if (true) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage(24, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage.handleButtonAction(entity, 24, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(button_itemslot_icon_11);
		button_itemslot_icon_12 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + 12, this.topPos + -21, 18, 18, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png")), e -> {
					int x = ChefsDiaryItemDetailsGUIScreen.this.x;
					int y = ChefsDiaryItemDetailsGUIScreen.this.y;
					if (true) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage(25, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage.handleButtonAction(entity, 25, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(button_itemslot_icon_12);
		button_itemslot_icon_13 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + 12, this.topPos + 4, 18, 18, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png")), e -> {
					int x = ChefsDiaryItemDetailsGUIScreen.this.x;
					int y = ChefsDiaryItemDetailsGUIScreen.this.y;
					if (true) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage(26, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage.handleButtonAction(entity, 26, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(button_itemslot_icon_13);
		button_itemslot_icon_14 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + 12, this.topPos + 30, 18, 18, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png")), e -> {
					int x = ChefsDiaryItemDetailsGUIScreen.this.x;
					int y = ChefsDiaryItemDetailsGUIScreen.this.y;
					if (true) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage(27, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage.handleButtonAction(entity, 27, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(button_itemslot_icon_14);
		button_bookmark_magenta_chefsdiarychangedependen_2 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + 12, this.topPos + 86, 21, 29, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_magenta.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_magenta.png")), e -> {
					int x = ChefsDiaryItemDetailsGUIScreen.this.x;
					int y = ChefsDiaryItemDetailsGUIScreen.this.y;
					if (net.mcreator.omnichef.procedures.ShowSelectedDiaryDependentFilterProcedure.execute(entity, 0.0)) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage(28, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage.handleButtonAction(entity, 28, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(button_bookmark_magenta_chefsdiarychangedependen_2);
		button_bookmark_orange_chefsdiarychangedependen_2 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + 35, this.topPos + 86, 21, 29, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_orange.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_orange.png")), e -> {
					int x = ChefsDiaryItemDetailsGUIScreen.this.x;
					int y = ChefsDiaryItemDetailsGUIScreen.this.y;
					if (net.mcreator.omnichef.procedures.ShowSelectedDiaryDependentFilterProcedure.execute(entity, 1.0)) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage(29, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage.handleButtonAction(entity, 29, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(button_bookmark_orange_chefsdiarychangedependen_2);
		button_bookmark_blood_chefsdiarychangedependen_2 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + 58, this.topPos + 86, 21, 29, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_blood.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_blood.png")), e -> {
					int x = ChefsDiaryItemDetailsGUIScreen.this.x;
					int y = ChefsDiaryItemDetailsGUIScreen.this.y;
					if (net.mcreator.omnichef.procedures.ShowSelectedDiaryDependentFilterProcedure.execute(entity, 2.0)) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage(30, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage.handleButtonAction(entity, 30, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(button_bookmark_blood_chefsdiarychangedependen_2);
		button_bookmark_white_chefsdiarychangedependen_2 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + 81, this.topPos + 86, 21, 29, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_white.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_white.png")), e -> {
					int x = ChefsDiaryItemDetailsGUIScreen.this.x;
					int y = ChefsDiaryItemDetailsGUIScreen.this.y;
					if (net.mcreator.omnichef.procedures.ShowSelectedDiaryDependentFilterProcedure.execute(entity, 3.0)) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage(31, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage.handleButtonAction(entity, 31, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(button_bookmark_white_chefsdiarychangedependen_2);
		button_small_arrow_right_2 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + -48, this.topPos + -100, 12, 12, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/small_arrow_right.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/small_arrow_right.png")), e -> {
					int x = ChefsDiaryItemDetailsGUIScreen.this.x;
					int y = ChefsDiaryItemDetailsGUIScreen.this.y;
					if (true) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage(32, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage.handleButtonAction(entity, 32, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(button_small_arrow_right_2);
		button_small_arrow_left_2 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + -112, this.topPos + -100, 12, 12, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/small_arrow_left.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/small_arrow_left.png")), e -> {
					int x = ChefsDiaryItemDetailsGUIScreen.this.x;
					int y = ChefsDiaryItemDetailsGUIScreen.this.y;
					if (true) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage(33, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryItemDetailsGUIButtonMessage.handleButtonAction(entity, 33, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(button_small_arrow_left_2);
	}

	private void guiTools$renderSizedTextLabel(GuiGraphics guiGraphics, String text, int x, int y, int boxWidth, int color, boolean shadow, float scale, int overflowMode) {
		if (text == null || scale <= 0.0F || boxWidth <= 0)
			return;
		int textWidth = Math.max(1, (int) Math.floor(boxWidth / scale));
		String displayed = overflowMode == 2 ? this.guiTools$ellipsizeSizedText(text, textWidth) : text;
		boolean clip = overflowMode != 0;
		if (clip)
			guiGraphics.enableScissor(this.leftPos + x, this.topPos + y, this.leftPos + x + boxWidth, this.topPos + y + Math.max(1, (int) Math.ceil(this.font.lineHeight * scale)));
		guiGraphics.pose().pushPose();
		try {
			guiGraphics.pose().translate(x, y, 0.0F);
			guiGraphics.pose().scale(scale, scale, 1.0F);
			guiGraphics.drawString(this.font, displayed, 0, 0, color, shadow);
		} finally {
			guiGraphics.pose().popPose();
			if (clip)
				guiGraphics.disableScissor();
		}
	}

	private boolean guiTools$isSizedTextTruncated(String text, int boxWidth, float scale) {
		return text != null && scale > 0.0F && this.font.width(text) > Math.max(1, (int) Math.floor(boxWidth / scale));
	}

	private String guiTools$ellipsizeSizedText(String value, int maxWidth) {
		if (this.font.width(value) <= maxWidth)
			return value;
		String ellipsis = "…";
		if (this.font.width(ellipsis) > maxWidth)
			return "";
		int low = 0, high = value.length();
		while (low < high) {
			int middle = (low + high + 1) >>> 1;
			if (this.font.width(value.substring(0, middle) + ellipsis) <= maxWidth)
				low = middle;
			else
				high = middle - 1;
		}
		return value.substring(0, low).stripTrailing() + ellipsis;
	}

	private record GuiToolsAdvancedTextLine(String text, boolean justify) {
	}

	private static java.util.List<GuiToolsAdvancedTextLine> guiTools$advancedTextLines(net.minecraft.client.gui.Font font, String text, int width, boolean wrap, String style) {
		java.util.List<GuiToolsAdvancedTextLine> lines = new java.util.ArrayList<>();
		String value = text == null ? "" : text.replace("\r", "");
		if (!wrap) {
			lines.add(new GuiToolsAdvancedTextLine(value.replace('\n', ' '), false));
			return lines;
		}
		for (String paragraph : value.split("\n", -1)) {
			String line = "";
			for (String word : paragraph.split("\\s+")) {
				String candidate = line.isEmpty() ? word : line + " " + word;
				if (!line.isEmpty() && font.width(style + candidate) > width) {
					lines.add(new GuiToolsAdvancedTextLine(line, true));
					line = word;
				} else
					line = candidate;
			}
			lines.add(new GuiToolsAdvancedTextLine(line, false));
		}
		return lines;
	}

	private static boolean guiTools$advancedTextTruncated(net.minecraft.client.gui.Font font, String text, int width, int height, float scale, boolean wrap, String style) {
		int w = Math.max(1, (int) (width / scale)), h = Math.max(1, (int) (height / scale));
		java.util.List<GuiToolsAdvancedTextLine> lines = guiTools$advancedTextLines(font, text, w, wrap, style);
		return (lines.size() - 1) * (font.lineHeight + 1) + font.lineHeight > h || lines.stream().anyMatch(line -> font.width(style + line.text()) > w);
	}

	private static String guiTools$advancedTextEllipsis(net.minecraft.client.gui.Font font, String line, int width, String style) {
		if (font.width(style + line) <= width)
			return line;
		if (font.width(style + "…") > width)
			return "";
		if (line.endsWith("…"))
			line = line.substring(0, line.length() - 1);
		while (!line.isEmpty() && font.width(style + line + "…") > width)
			line = line.substring(0, line.offsetByCodePoints(line.length(), -1));
		return line.stripTrailing() + "…";
	}

	private static void guiTools$renderAdvancedText(net.minecraft.client.gui.GuiGraphics graphics, net.minecraft.client.gui.Font font, String text, int x, int y, int left, int top, int boxWidth, int boxHeight, int color, boolean shadow, float scale,
			boolean wrap, int overflow, int alignment, int vertical, String style) {
		if (boxWidth <= 0 || boxHeight <= 0 || scale <= 0)
			return;
		int width = Math.max(1, (int) (boxWidth / scale)), height = Math.max(1, (int) (boxHeight / scale));
		int step = font.lineHeight + 1;
		java.util.List<GuiToolsAdvancedTextLine> lines = guiTools$advancedTextLines(font, text, width, wrap, style);
		int limit = Math.max(1, (height + 1) / step);
		boolean hidden = lines.size() > limit;
		if (overflow == 2) {
			if (hidden)
				lines = new java.util.ArrayList<>(lines.subList(0, limit));
			for (int i = 0; i < lines.size(); i++) {
				String line = lines.get(i).text();
				if (hidden && i == lines.size() - 1)
					line += "…";
				String fitted = guiTools$advancedTextEllipsis(font, line, width, style);
				lines.set(i, new GuiToolsAdvancedTextLine(fitted, lines.get(i).justify() && fitted.equals(line) && !(hidden && i == lines.size() - 1)));
			}
		}
		int free = Math.max(0, height - ((lines.size() - 1) * step + font.lineHeight));
		int currentY = vertical == 1 ? free / 2 : vertical == 2 ? free : 0;
		if (overflow != 0)
			graphics.enableScissor(left + x, top + y, left + x + boxWidth, top + y + boxHeight);
		graphics.pose().pushPose();
		try {
			graphics.pose().translate(x, y, 0F);
			graphics.pose().scale(scale, scale, 1F);
			for (GuiToolsAdvancedTextLine entry : lines) {
				String line = entry.text();
				int remaining = width - font.width(style + line);
				int currentX = alignment == 1 ? remaining : alignment == 2 ? remaining / 2 : 0;
				boolean justify = alignment == 3 && entry.justify() && remaining > 0 && line.contains(" ");
				String[] words = justify ? line.split(" ") : new String[]{line};
				int advance = 0;
				for (int i = 0; i < words.length; i++) {
					int px = currentX + advance + (justify ? (int) Math.round((double) remaining * i / (words.length - 1)) : 0);
					graphics.drawString(font, style + words[i], px, currentY, color, shadow);
					advance += font.width(style + words[i] + " ");
				}
				currentY += step;
			}
		} finally {
			graphics.pose().popPose();
			if (overflow != 0)
				graphics.disableScissor();
		}
	}

	private static final boolean guiTools$enhancedImageButton = true;
	private net.minecraft.client.gui.components.ImageButton red_bookmark;
	private net.minecraft.client.gui.components.ImageButton green_bookmark;
	private net.minecraft.client.gui.components.ImageButton gray_bookmark;
	private net.minecraft.client.gui.components.ImageButton blue_bookmark;
	private net.minecraft.client.gui.components.ImageButton red_bookmark_copy;

	private static net.minecraft.resources.ResourceLocation guiTools$buttonTexture(String value, net.minecraft.resources.ResourceLocation fallback) {
		if (value == null || value.isBlank())
			return fallback;
		try {
			String texture = value.trim().replace('\\', '/');
			if (texture.indexOf(':') >= 0)
				return net.minecraft.resources.ResourceLocation.parse(texture);
			while (texture.startsWith("/"))
				texture = texture.substring(1);
			if (texture.startsWith("textures/screens/"))
				texture = texture.substring("textures/screens/".length());
			if (!texture.endsWith(".png"))
				texture += ".png";
			return net.minecraft.resources.ResourceLocation.fromNamespaceAndPath("omnichef", "textures/screens/" + texture);
		} catch (RuntimeException ignored) {
			return fallback;
		}
	}

	private static net.minecraft.resources.ResourceLocation guiTools$dynamicTexture(String value, net.minecraft.resources.ResourceLocation fallback) {
		if (value == null || value.isBlank())
			return fallback;
		try {
			String texture = value.trim().replace('\\', '/');
			if (texture.indexOf(':') >= 0)
				return net.minecraft.resources.ResourceLocation.parse(texture);
			while (texture.startsWith("/"))
				texture = texture.substring(1);
			if (texture.startsWith("textures/screens/"))
				texture = texture.substring("textures/screens/".length());
			if (!texture.endsWith(".png"))
				texture += ".png";
			return net.minecraft.resources.ResourceLocation.fromNamespaceAndPath("omnichef", "textures/screens/" + texture);
		} catch (RuntimeException ignored) {
			return fallback;
		}
	}

	private static final boolean guiTools$advancedButtons = true;
	private net.minecraft.client.gui.components.ImageButton yellow_bookmark;
	private net.minecraft.client.gui.components.ImageButton button_small_arrow_right;
	private net.minecraft.client.gui.components.ImageButton button_small_arrow_left;
	private net.minecraft.client.gui.components.ImageButton button_bookmark_magenta_chefsdiarychangedependen;
	private net.minecraft.client.gui.components.ImageButton button_bookmark_orange_chefsdiarychangedependen;
	private net.minecraft.client.gui.components.ImageButton button_bookmark_blood_chefsdiarychangedependen;
	private net.minecraft.client.gui.components.ImageButton button_bookmark_white_chefsdiarychangedependen;
	private net.minecraft.client.gui.components.ImageButton button_next_page_icon_chefsdiarychangedependen;
	private net.minecraft.client.gui.components.ImageButton button_next_page_icon_chefsdiarychangedependen_copy;
	private net.minecraft.client.gui.components.ImageButton button_itemslot_icon;
	private net.minecraft.client.gui.components.ImageButton button_itemslot_icon_2;
	private net.minecraft.client.gui.components.ImageButton button_itemslot_icon_3;
	private net.minecraft.client.gui.components.ImageButton button_itemslot_icon_4;
	private net.minecraft.client.gui.components.ImageButton button_itemslot_icon_5;
	private net.minecraft.client.gui.components.ImageButton button_itemslot_icon_6;
	private net.minecraft.client.gui.components.ImageButton button_itemslot_icon_7;
	private net.minecraft.client.gui.components.ImageButton button_itemslot_icon_8;
	private net.minecraft.client.gui.components.ImageButton button_itemslot_icon_9;
	private net.minecraft.client.gui.components.ImageButton button_itemslot_icon_10;
	private net.minecraft.client.gui.components.ImageButton button_itemslot_icon_11;
	private net.minecraft.client.gui.components.ImageButton button_itemslot_icon_12;
	private net.minecraft.client.gui.components.ImageButton button_itemslot_icon_13;
	private net.minecraft.client.gui.components.ImageButton button_itemslot_icon_14;
	private net.minecraft.client.gui.components.ImageButton button_bookmark_magenta_chefsdiarychangedependen_2;
	private net.minecraft.client.gui.components.ImageButton button_bookmark_orange_chefsdiarychangedependen_2;
	private net.minecraft.client.gui.components.ImageButton button_bookmark_blood_chefsdiarychangedependen_2;
	private net.minecraft.client.gui.components.ImageButton button_bookmark_white_chefsdiarychangedependen_2;
	private net.minecraft.client.gui.components.ImageButton button_small_arrow_right_2;
	private net.minecraft.client.gui.components.ImageButton button_small_arrow_left_2;

	@Override
	protected void containerTick() {
		super.containerTick();
		this.button_bookmark_magenta_chefsdiarychangedependen.visible = net.mcreator.omnichef.procedures.ShowUnselectedDiaryDependentFilterProcedure.execute(entity, 0.0);
		this.button_bookmark_orange_chefsdiarychangedependen.visible = net.mcreator.omnichef.procedures.ShowUnselectedDiaryDependentFilterProcedure.execute(entity, 1.0);
		this.button_bookmark_blood_chefsdiarychangedependen.visible = net.mcreator.omnichef.procedures.ShowUnselectedDiaryDependentFilterProcedure.execute(entity, 2.0);
		this.button_bookmark_white_chefsdiarychangedependen.visible = net.mcreator.omnichef.procedures.ShowUnselectedDiaryDependentFilterProcedure.execute(entity, 3.0);
		this.button_bookmark_magenta_chefsdiarychangedependen_2.visible = net.mcreator.omnichef.procedures.ShowSelectedDiaryDependentFilterProcedure.execute(entity, 0.0);
		this.button_bookmark_orange_chefsdiarychangedependen_2.visible = net.mcreator.omnichef.procedures.ShowSelectedDiaryDependentFilterProcedure.execute(entity, 1.0);
		this.button_bookmark_blood_chefsdiarychangedependen_2.visible = net.mcreator.omnichef.procedures.ShowSelectedDiaryDependentFilterProcedure.execute(entity, 2.0);
		this.button_bookmark_white_chefsdiarychangedependen_2.visible = net.mcreator.omnichef.procedures.ShowSelectedDiaryDependentFilterProcedure.execute(entity, 3.0);
	}

	private static net.minecraft.resources.ResourceLocation guiTools$advancedTexture(String value, net.minecraft.resources.ResourceLocation fallback) {
		if (value == null || value.isBlank())
			return fallback;
		try {
			String texture = value.trim().replace('\\', '/');
			if (texture.indexOf(':') >= 0)
				return net.minecraft.resources.ResourceLocation.parse(texture);
			while (texture.startsWith("/"))
				texture = texture.substring(1);
			if (texture.startsWith("textures/screens/"))
				texture = texture.substring(17);
			if (!texture.endsWith(".png"))
				texture += ".png";
			return net.minecraft.resources.ResourceLocation.fromNamespaceAndPath("omnichef", "textures/screens/" + texture);
		} catch (RuntimeException ignored) {
			return fallback;
		}
	}

	private static void guiTools$advancedPatch(net.minecraft.client.gui.GuiGraphics graphics, net.minecraft.resources.ResourceLocation texture, int x, int y, int w, int h, int sx, int sy, int sw, int sh, int tw, int th) {
		if (texture == null || w <= 0 || h <= 0 || sw <= 0 || sh <= 0)
			return;
		boolean blend = org.lwjgl.opengl.GL11.glIsEnabled(org.lwjgl.opengl.GL11.GL_BLEND);
		com.mojang.blaze3d.systems.RenderSystem.enableBlend();
		com.mojang.blaze3d.systems.RenderSystem.defaultBlendFunc();
		graphics.pose().pushPose();
		try {
			graphics.pose().translate(x, y, 0.0F);
			graphics.pose().scale(w / (float) sw, h / (float) sh, 1.0F);
			graphics.blit(texture, 0, 0, sx, sy, sw, sh, tw, th);
		} finally {
			graphics.pose().popPose();
			if (!blend)
				com.mojang.blaze3d.systems.RenderSystem.disableBlend();
		}
	}

	private static void guiTools$advancedNineSlice(net.minecraft.client.gui.GuiGraphics graphics, net.minecraft.resources.ResourceLocation texture, int x, int y, int width, int height, int sourceWidth, int sourceHeight, int left, int right, int top,
			int bottom) {
		if (texture == null || width <= 0 || height <= 0)
			return;
		int borderWidth = Math.max(0, left) + Math.max(0, sourceWidth - right);
		int targetLeft = borderWidth == 0 ? 0 : width >= borderWidth ? left : Math.round(width * Math.max(0, left) / (float) borderWidth);
		int targetRight = width >= borderWidth ? Math.max(0, sourceWidth - right) : width - targetLeft;
		int borderHeight = Math.max(0, top) + Math.max(0, sourceHeight - bottom);
		int targetTop = borderHeight == 0 ? 0 : height >= borderHeight ? top : Math.round(height * Math.max(0, top) / (float) borderHeight);
		int targetBottom = height >= borderHeight ? Math.max(0, sourceHeight - bottom) : height - targetTop;
		int[] sx = {0, left, right, sourceWidth}, sy = {0, top, bottom, sourceHeight};
		int[] dx = {0, targetLeft, width - targetRight, width}, dy = {0, targetTop, height - targetBottom, height};
		for (int row = 0; row < 3; row++)
			for (int column = 0; column < 3; column++) {
				int w = dx[column + 1] - dx[column], h = dy[row + 1] - dy[row];
				if (w > 0 && h > 0)
					guiTools$advancedPatch(graphics, texture, x + dx[column], y + dy[row], w, h, sx[column], sy[row], sx[column + 1] - sx[column], sy[row + 1] - sy[row], sourceWidth, sourceHeight);
			}
	}

	private static void guiTools$alphaBlit(net.minecraft.client.gui.GuiGraphics graphics, net.minecraft.resources.ResourceLocation texture, int x, int y, float u, float v, int width, int height, int textureWidth, int textureHeight) {
		boolean wasBlending = org.lwjgl.opengl.GL11.glIsEnabled(org.lwjgl.opengl.GL11.GL_BLEND);
		com.mojang.blaze3d.systems.RenderSystem.enableBlend();
		com.mojang.blaze3d.systems.RenderSystem.defaultBlendFunc();
		try {
			graphics.blit(texture, x, y, u, v, width, height, textureWidth, textureHeight);
		} finally {
			if (!wasBlending)
				com.mojang.blaze3d.systems.RenderSystem.disableBlend();
		}
	}
}