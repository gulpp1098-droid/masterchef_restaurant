package net.mcreator.omnichef.client.gui;

import net.neoforged.neoforge.network.PacketDistributor;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.components.WidgetSprites;
import net.minecraft.client.gui.components.ImageButton;
import net.minecraft.client.gui.GuiGraphics;

import net.mcreator.omnichef.world.inventory.ChefsDiaryFoodTierGUIMenu;
import net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage;
import net.mcreator.omnichef.init.OmnichefModScreens;

import com.mojang.blaze3d.systems.RenderSystem;

public class ChefsDiaryFoodTierGUIScreen extends AbstractContainerScreen<ChefsDiaryFoodTierGUIMenu> implements OmnichefModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private ImageButton imagebutton_last_page_icon;
	private ImageButton imagebutton_next_page_icon;
	private static final ResourceLocation BACKGROUND = ResourceLocation.parse("omnichef:textures/screens/chefs_diary_food_tier_gui.png");
	private static final ResourceLocation IMAGE_0 = ResourceLocation.parse("omnichef:textures/screens/chefsdiary2.png");
	private static final ResourceLocation IMAGE_1 = ResourceLocation.parse("omnichef:textures/screens/exp_icon.png");
	private static final ResourceLocation IMAGE_2 = ResourceLocation.parse("omnichef:textures/screens/coin_icon.png");
	private static final ResourceLocation IMAGE_3 = ResourceLocation.parse("omnichef:textures/screens/exp_icon.png");
	private static final ResourceLocation IMAGE_4 = ResourceLocation.parse("omnichef:textures/screens/coin_icon.png");
	private static final ResourceLocation IMAGE_5 = ResourceLocation.parse("omnichef:textures/screens/exp_icon.png");
	private static final ResourceLocation IMAGE_6 = ResourceLocation.parse("omnichef:textures/screens/coin_icon.png");
	private static final ResourceLocation IMAGE_7 = ResourceLocation.parse("omnichef:textures/screens/exp_icon.png");
	private static final ResourceLocation IMAGE_8 = ResourceLocation.parse("omnichef:textures/screens/coin_icon.png");
	private static final ResourceLocation IMAGE_9 = ResourceLocation.parse("omnichef:textures/screens/exp_icon.png");
	private static final ResourceLocation IMAGE_10 = ResourceLocation.parse("omnichef:textures/screens/coin_icon.png");
	private static final ResourceLocation IMAGE_11 = ResourceLocation.parse("omnichef:textures/screens/exp_icon.png");
	private static final ResourceLocation IMAGE_12 = ResourceLocation.parse("omnichef:textures/screens/coin_icon.png");
	private static final ResourceLocation IMAGE_13 = ResourceLocation.parse("omnichef:textures/screens/exp_icon.png");
	private static final ResourceLocation IMAGE_14 = ResourceLocation.parse("omnichef:textures/screens/coin_icon.png");
	private static final ResourceLocation IMAGE_15 = ResourceLocation.parse("omnichef:textures/screens/exp_icon.png");
	private static final ResourceLocation IMAGE_16 = ResourceLocation.parse("omnichef:textures/screens/coin_icon.png");
	private static final ResourceLocation IMAGE_17 = ResourceLocation.parse("omnichef:textures/screens/exp_icon.png");
	private static final ResourceLocation IMAGE_18 = ResourceLocation.parse("omnichef:textures/screens/coin_icon.png");
	private static final ResourceLocation IMAGE_19 = ResourceLocation.parse("omnichef:textures/screens/exp_icon.png");
	private static final ResourceLocation IMAGE_20 = ResourceLocation.parse("omnichef:textures/screens/coin_icon.png");
	private static final ResourceLocation IMAGE_21 = ResourceLocation.parse("omnichef:textures/screens/exp_icon.png");
	private static final ResourceLocation IMAGE_22 = ResourceLocation.parse("omnichef:textures/screens/coin_icon.png");
	private static final ResourceLocation IMAGE_23 = ResourceLocation.parse("omnichef:textures/screens/exp_icon.png");
	private static final ResourceLocation IMAGE_24 = ResourceLocation.parse("omnichef:textures/screens/coin_icon.png");
	private static final ResourceLocation IMAGE_25 = ResourceLocation.parse("omnichef:textures/screens/exp_icon.png");
	private static final ResourceLocation IMAGE_26 = ResourceLocation.parse("omnichef:textures/screens/coin_icon.png");
	private static final ResourceLocation IMAGE_27 = ResourceLocation.parse("omnichef:textures/screens/exp_icon.png");
	private static final ResourceLocation IMAGE_28 = ResourceLocation.parse("omnichef:textures/screens/coin_icon.png");
	private static final ResourceLocation IMAGE_29 = ResourceLocation.parse("omnichef:textures/screens/exp_icon.png");
	private static final ResourceLocation IMAGE_30 = ResourceLocation.parse("omnichef:textures/screens/coin_icon.png");
	private static final ResourceLocation IMAGE_31 = ResourceLocation.parse("omnichef:textures/screens/exp_icon.png");
	private static final ResourceLocation IMAGE_32 = ResourceLocation.parse("omnichef:textures/screens/coin_icon.png");
	private static final ResourceLocation IMAGE_33 = ResourceLocation.parse("omnichef:textures/screens/exp_icon.png");
	private static final ResourceLocation IMAGE_34 = ResourceLocation.parse("omnichef:textures/screens/coin_icon.png");
	private static final ResourceLocation IMAGE_35 = ResourceLocation.parse("omnichef:textures/screens/exp_icon.png");
	private static final ResourceLocation IMAGE_36 = ResourceLocation.parse("omnichef:textures/screens/coin_icon.png");

	public ChefsDiaryFoodTierGUIScreen(ChefsDiaryFoodTierGUIMenu container, Inventory inventory, Component text) {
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
		if (elementType == 0 && name.equals("gui_tools:input:input_search") && elementState instanceof String guiTools$text && guiTools$input0 != null) {
			guiTools$input0.setValue(guiTools$text);
		}
		menuStateUpdateActive = false;
	}

	@Override
	public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
		super.render(guiGraphics, mouseX, mouseY, partialTicks);
		this.renderTooltip(guiGraphics, mouseX, mouseY);
		guiTools$itemDisplayTooltips : {
			guiTools$itemDisplayTooltip18 : {
				if (!(true))
					break guiTools$itemDisplayTooltip18;
				if (mouseX < this.leftPos + -129 || mouseX >= this.leftPos + -113 || mouseY < this.topPos + -80 || mouseY >= this.topPos + -64)
					break guiTools$itemDisplayTooltip18;
				boolean guiTools$displayMasked18 = false;
				if (guiTools$displayMasked18)
					break guiTools$itemDisplayTooltip18;
				net.minecraft.world.item.ItemStack guiTools$tooltipStack18 = menu.getMenuState(3, "19", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$tooltipStack18 == null || guiTools$tooltipStack18.isEmpty())
					break guiTools$itemDisplayTooltip18;
				guiGraphics.renderTooltip(font, guiTools$tooltipStack18, mouseX, mouseY);
			}
			guiTools$itemDisplayTooltip19 : {
				if (!(true))
					break guiTools$itemDisplayTooltip19;
				if (mouseX < this.leftPos + -87 || mouseX >= this.leftPos + -71 || mouseY < this.topPos + -80 || mouseY >= this.topPos + -64)
					break guiTools$itemDisplayTooltip19;
				boolean guiTools$displayMasked19 = false;
				if (guiTools$displayMasked19)
					break guiTools$itemDisplayTooltip19;
				net.minecraft.world.item.ItemStack guiTools$tooltipStack19 = menu.getMenuState(3, "20", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$tooltipStack19 == null || guiTools$tooltipStack19.isEmpty())
					break guiTools$itemDisplayTooltip19;
				guiGraphics.renderTooltip(font, guiTools$tooltipStack19, mouseX, mouseY);
			}
			guiTools$itemDisplayTooltip20 : {
				if (!(true))
					break guiTools$itemDisplayTooltip20;
				if (mouseX < this.leftPos + -45 || mouseX >= this.leftPos + -29 || mouseY < this.topPos + -80 || mouseY >= this.topPos + -64)
					break guiTools$itemDisplayTooltip20;
				boolean guiTools$displayMasked20 = false;
				if (guiTools$displayMasked20)
					break guiTools$itemDisplayTooltip20;
				net.minecraft.world.item.ItemStack guiTools$tooltipStack20 = menu.getMenuState(3, "21", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$tooltipStack20 == null || guiTools$tooltipStack20.isEmpty())
					break guiTools$itemDisplayTooltip20;
				guiGraphics.renderTooltip(font, guiTools$tooltipStack20, mouseX, mouseY);
			}
			guiTools$itemDisplayTooltip21 : {
				if (!(true))
					break guiTools$itemDisplayTooltip21;
				if (mouseX < this.leftPos + -129 || mouseX >= this.leftPos + -113 || mouseY < this.topPos + -35 || mouseY >= this.topPos + -19)
					break guiTools$itemDisplayTooltip21;
				boolean guiTools$displayMasked21 = false;
				if (guiTools$displayMasked21)
					break guiTools$itemDisplayTooltip21;
				net.minecraft.world.item.ItemStack guiTools$tooltipStack21 = menu.getMenuState(3, "22", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$tooltipStack21 == null || guiTools$tooltipStack21.isEmpty())
					break guiTools$itemDisplayTooltip21;
				guiGraphics.renderTooltip(font, guiTools$tooltipStack21, mouseX, mouseY);
			}
			guiTools$itemDisplayTooltip22 : {
				if (!(true))
					break guiTools$itemDisplayTooltip22;
				if (mouseX < this.leftPos + -87 || mouseX >= this.leftPos + -71 || mouseY < this.topPos + -35 || mouseY >= this.topPos + -19)
					break guiTools$itemDisplayTooltip22;
				boolean guiTools$displayMasked22 = false;
				if (guiTools$displayMasked22)
					break guiTools$itemDisplayTooltip22;
				net.minecraft.world.item.ItemStack guiTools$tooltipStack22 = menu.getMenuState(3, "23", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$tooltipStack22 == null || guiTools$tooltipStack22.isEmpty())
					break guiTools$itemDisplayTooltip22;
				guiGraphics.renderTooltip(font, guiTools$tooltipStack22, mouseX, mouseY);
			}
			guiTools$itemDisplayTooltip23 : {
				if (!(true))
					break guiTools$itemDisplayTooltip23;
				if (mouseX < this.leftPos + -45 || mouseX >= this.leftPos + -29 || mouseY < this.topPos + -35 || mouseY >= this.topPos + -19)
					break guiTools$itemDisplayTooltip23;
				boolean guiTools$displayMasked23 = false;
				if (guiTools$displayMasked23)
					break guiTools$itemDisplayTooltip23;
				net.minecraft.world.item.ItemStack guiTools$tooltipStack23 = menu.getMenuState(3, "24", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$tooltipStack23 == null || guiTools$tooltipStack23.isEmpty())
					break guiTools$itemDisplayTooltip23;
				guiGraphics.renderTooltip(font, guiTools$tooltipStack23, mouseX, mouseY);
			}
			guiTools$itemDisplayTooltip24 : {
				if (!(true))
					break guiTools$itemDisplayTooltip24;
				if (mouseX < this.leftPos + -129 || mouseX >= this.leftPos + -113 || mouseY < this.topPos + 10 || mouseY >= this.topPos + 26)
					break guiTools$itemDisplayTooltip24;
				boolean guiTools$displayMasked24 = false;
				if (guiTools$displayMasked24)
					break guiTools$itemDisplayTooltip24;
				net.minecraft.world.item.ItemStack guiTools$tooltipStack24 = menu.getMenuState(3, "25", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$tooltipStack24 == null || guiTools$tooltipStack24.isEmpty())
					break guiTools$itemDisplayTooltip24;
				guiGraphics.renderTooltip(font, guiTools$tooltipStack24, mouseX, mouseY);
			}
			guiTools$itemDisplayTooltip25 : {
				if (!(true))
					break guiTools$itemDisplayTooltip25;
				if (mouseX < this.leftPos + -87 || mouseX >= this.leftPos + -71 || mouseY < this.topPos + 10 || mouseY >= this.topPos + 26)
					break guiTools$itemDisplayTooltip25;
				boolean guiTools$displayMasked25 = false;
				if (guiTools$displayMasked25)
					break guiTools$itemDisplayTooltip25;
				net.minecraft.world.item.ItemStack guiTools$tooltipStack25 = menu.getMenuState(3, "26", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$tooltipStack25 == null || guiTools$tooltipStack25.isEmpty())
					break guiTools$itemDisplayTooltip25;
				guiGraphics.renderTooltip(font, guiTools$tooltipStack25, mouseX, mouseY);
			}
			guiTools$itemDisplayTooltip26 : {
				if (!(true))
					break guiTools$itemDisplayTooltip26;
				if (mouseX < this.leftPos + -45 || mouseX >= this.leftPos + -29 || mouseY < this.topPos + 10 || mouseY >= this.topPos + 26)
					break guiTools$itemDisplayTooltip26;
				boolean guiTools$displayMasked26 = false;
				if (guiTools$displayMasked26)
					break guiTools$itemDisplayTooltip26;
				net.minecraft.world.item.ItemStack guiTools$tooltipStack26 = menu.getMenuState(3, "27", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$tooltipStack26 == null || guiTools$tooltipStack26.isEmpty())
					break guiTools$itemDisplayTooltip26;
				guiGraphics.renderTooltip(font, guiTools$tooltipStack26, mouseX, mouseY);
			}
			guiTools$itemDisplayTooltip27 : {
				if (!(true))
					break guiTools$itemDisplayTooltip27;
				if (mouseX < this.leftPos + 16 || mouseX >= this.leftPos + 32 || mouseY < this.topPos + -80 || mouseY >= this.topPos + -64)
					break guiTools$itemDisplayTooltip27;
				boolean guiTools$displayMasked27 = false;
				if (guiTools$displayMasked27)
					break guiTools$itemDisplayTooltip27;
				net.minecraft.world.item.ItemStack guiTools$tooltipStack27 = menu.getMenuState(3, "28", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$tooltipStack27 == null || guiTools$tooltipStack27.isEmpty())
					break guiTools$itemDisplayTooltip27;
				guiGraphics.renderTooltip(font, guiTools$tooltipStack27, mouseX, mouseY);
			}
			guiTools$itemDisplayTooltip28 : {
				if (!(true))
					break guiTools$itemDisplayTooltip28;
				if (mouseX < this.leftPos + 57 || mouseX >= this.leftPos + 73 || mouseY < this.topPos + -80 || mouseY >= this.topPos + -64)
					break guiTools$itemDisplayTooltip28;
				boolean guiTools$displayMasked28 = false;
				if (guiTools$displayMasked28)
					break guiTools$itemDisplayTooltip28;
				net.minecraft.world.item.ItemStack guiTools$tooltipStack28 = menu.getMenuState(3, "29", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$tooltipStack28 == null || guiTools$tooltipStack28.isEmpty())
					break guiTools$itemDisplayTooltip28;
				guiGraphics.renderTooltip(font, guiTools$tooltipStack28, mouseX, mouseY);
			}
			guiTools$itemDisplayTooltip29 : {
				if (!(true))
					break guiTools$itemDisplayTooltip29;
				if (mouseX < this.leftPos + 98 || mouseX >= this.leftPos + 114 || mouseY < this.topPos + -80 || mouseY >= this.topPos + -64)
					break guiTools$itemDisplayTooltip29;
				boolean guiTools$displayMasked29 = false;
				if (guiTools$displayMasked29)
					break guiTools$itemDisplayTooltip29;
				net.minecraft.world.item.ItemStack guiTools$tooltipStack29 = menu.getMenuState(3, "30", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$tooltipStack29 == null || guiTools$tooltipStack29.isEmpty())
					break guiTools$itemDisplayTooltip29;
				guiGraphics.renderTooltip(font, guiTools$tooltipStack29, mouseX, mouseY);
			}
			guiTools$itemDisplayTooltip30 : {
				if (!(true))
					break guiTools$itemDisplayTooltip30;
				if (mouseX < this.leftPos + 16 || mouseX >= this.leftPos + 32 || mouseY < this.topPos + -35 || mouseY >= this.topPos + -19)
					break guiTools$itemDisplayTooltip30;
				boolean guiTools$displayMasked30 = false;
				if (guiTools$displayMasked30)
					break guiTools$itemDisplayTooltip30;
				net.minecraft.world.item.ItemStack guiTools$tooltipStack30 = menu.getMenuState(3, "31", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$tooltipStack30 == null || guiTools$tooltipStack30.isEmpty())
					break guiTools$itemDisplayTooltip30;
				guiGraphics.renderTooltip(font, guiTools$tooltipStack30, mouseX, mouseY);
			}
			guiTools$itemDisplayTooltip31 : {
				if (!(true))
					break guiTools$itemDisplayTooltip31;
				if (mouseX < this.leftPos + 57 || mouseX >= this.leftPos + 73 || mouseY < this.topPos + -35 || mouseY >= this.topPos + -19)
					break guiTools$itemDisplayTooltip31;
				boolean guiTools$displayMasked31 = false;
				if (guiTools$displayMasked31)
					break guiTools$itemDisplayTooltip31;
				net.minecraft.world.item.ItemStack guiTools$tooltipStack31 = menu.getMenuState(3, "32", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$tooltipStack31 == null || guiTools$tooltipStack31.isEmpty())
					break guiTools$itemDisplayTooltip31;
				guiGraphics.renderTooltip(font, guiTools$tooltipStack31, mouseX, mouseY);
			}
			guiTools$itemDisplayTooltip32 : {
				if (!(true))
					break guiTools$itemDisplayTooltip32;
				if (mouseX < this.leftPos + 98 || mouseX >= this.leftPos + 114 || mouseY < this.topPos + -35 || mouseY >= this.topPos + -19)
					break guiTools$itemDisplayTooltip32;
				boolean guiTools$displayMasked32 = false;
				if (guiTools$displayMasked32)
					break guiTools$itemDisplayTooltip32;
				net.minecraft.world.item.ItemStack guiTools$tooltipStack32 = menu.getMenuState(3, "33", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$tooltipStack32 == null || guiTools$tooltipStack32.isEmpty())
					break guiTools$itemDisplayTooltip32;
				guiGraphics.renderTooltip(font, guiTools$tooltipStack32, mouseX, mouseY);
			}
			guiTools$itemDisplayTooltip33 : {
				if (!(true))
					break guiTools$itemDisplayTooltip33;
				if (mouseX < this.leftPos + 16 || mouseX >= this.leftPos + 32 || mouseY < this.topPos + 10 || mouseY >= this.topPos + 26)
					break guiTools$itemDisplayTooltip33;
				boolean guiTools$displayMasked33 = false;
				if (guiTools$displayMasked33)
					break guiTools$itemDisplayTooltip33;
				net.minecraft.world.item.ItemStack guiTools$tooltipStack33 = menu.getMenuState(3, "34", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$tooltipStack33 == null || guiTools$tooltipStack33.isEmpty())
					break guiTools$itemDisplayTooltip33;
				guiGraphics.renderTooltip(font, guiTools$tooltipStack33, mouseX, mouseY);
			}
			guiTools$itemDisplayTooltip34 : {
				if (!(true))
					break guiTools$itemDisplayTooltip34;
				if (mouseX < this.leftPos + 57 || mouseX >= this.leftPos + 73 || mouseY < this.topPos + 10 || mouseY >= this.topPos + 26)
					break guiTools$itemDisplayTooltip34;
				boolean guiTools$displayMasked34 = false;
				if (guiTools$displayMasked34)
					break guiTools$itemDisplayTooltip34;
				net.minecraft.world.item.ItemStack guiTools$tooltipStack34 = menu.getMenuState(3, "35", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$tooltipStack34 == null || guiTools$tooltipStack34.isEmpty())
					break guiTools$itemDisplayTooltip34;
				guiGraphics.renderTooltip(font, guiTools$tooltipStack34, mouseX, mouseY);
			}
			guiTools$itemDisplayTooltip35 : {
				if (!(true))
					break guiTools$itemDisplayTooltip35;
				if (mouseX < this.leftPos + 98 || mouseX >= this.leftPos + 114 || mouseY < this.topPos + 10 || mouseY >= this.topPos + 26)
					break guiTools$itemDisplayTooltip35;
				boolean guiTools$displayMasked35 = false;
				if (guiTools$displayMasked35)
					break guiTools$itemDisplayTooltip35;
				net.minecraft.world.item.ItemStack guiTools$tooltipStack35 = menu.getMenuState(3, "36", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$tooltipStack35 == null || guiTools$tooltipStack35.isEmpty())
					break guiTools$itemDisplayTooltip35;
				guiGraphics.renderTooltip(font, guiTools$tooltipStack35, mouseX, mouseY);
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
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + -129), (1.0F - 1.0f) * (this.topPos + -80), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					if (guiTools$displayMasked0) {
						com.mojang.blaze3d.systems.RenderSystem.setShaderColor(0.0f, 0.0f, 0.0f, 1.0f);
						try {
							guiGraphics.renderFakeItem(guiTools$displayStack0, this.leftPos + -129, this.topPos + -80);
						} finally {
							com.mojang.blaze3d.systems.RenderSystem.setShaderColor(1, 1, 1, 1);
						}
					} else {
						guiGraphics.renderFakeItem(guiTools$displayStack0, this.leftPos + -129, this.topPos + -80);
					}
					if (!guiTools$displayMasked0)
						guiGraphics.renderItemDecorations(font, guiTools$displayStack0, this.leftPos + -129, this.topPos + -80);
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
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + -87), (1.0F - 1.0f) * (this.topPos + -80), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					if (guiTools$displayMasked1) {
						com.mojang.blaze3d.systems.RenderSystem.setShaderColor(0.0f, 0.0f, 0.0f, 1.0f);
						try {
							guiGraphics.renderFakeItem(guiTools$displayStack1, this.leftPos + -87, this.topPos + -80);
						} finally {
							com.mojang.blaze3d.systems.RenderSystem.setShaderColor(1, 1, 1, 1);
						}
					} else {
						guiGraphics.renderFakeItem(guiTools$displayStack1, this.leftPos + -87, this.topPos + -80);
					}
					if (!guiTools$displayMasked1)
						guiGraphics.renderItemDecorations(font, guiTools$displayStack1, this.leftPos + -87, this.topPos + -80);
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
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + -45), (1.0F - 1.0f) * (this.topPos + -80), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					if (guiTools$displayMasked2) {
						com.mojang.blaze3d.systems.RenderSystem.setShaderColor(0.0f, 0.0f, 0.0f, 1.0f);
						try {
							guiGraphics.renderFakeItem(guiTools$displayStack2, this.leftPos + -45, this.topPos + -80);
						} finally {
							com.mojang.blaze3d.systems.RenderSystem.setShaderColor(1, 1, 1, 1);
						}
					} else {
						guiGraphics.renderFakeItem(guiTools$displayStack2, this.leftPos + -45, this.topPos + -80);
					}
					if (!guiTools$displayMasked2)
						guiGraphics.renderItemDecorations(font, guiTools$displayStack2, this.leftPos + -45, this.topPos + -80);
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
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + -129), (1.0F - 1.0f) * (this.topPos + -35), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					if (guiTools$displayMasked3) {
						com.mojang.blaze3d.systems.RenderSystem.setShaderColor(0.0f, 0.0f, 0.0f, 1.0f);
						try {
							guiGraphics.renderFakeItem(guiTools$displayStack3, this.leftPos + -129, this.topPos + -35);
						} finally {
							com.mojang.blaze3d.systems.RenderSystem.setShaderColor(1, 1, 1, 1);
						}
					} else {
						guiGraphics.renderFakeItem(guiTools$displayStack3, this.leftPos + -129, this.topPos + -35);
					}
					if (!guiTools$displayMasked3)
						guiGraphics.renderItemDecorations(font, guiTools$displayStack3, this.leftPos + -129, this.topPos + -35);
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
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + -87), (1.0F - 1.0f) * (this.topPos + -35), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					if (guiTools$displayMasked4) {
						com.mojang.blaze3d.systems.RenderSystem.setShaderColor(0.0f, 0.0f, 0.0f, 1.0f);
						try {
							guiGraphics.renderFakeItem(guiTools$displayStack4, this.leftPos + -87, this.topPos + -35);
						} finally {
							com.mojang.blaze3d.systems.RenderSystem.setShaderColor(1, 1, 1, 1);
						}
					} else {
						guiGraphics.renderFakeItem(guiTools$displayStack4, this.leftPos + -87, this.topPos + -35);
					}
					if (!guiTools$displayMasked4)
						guiGraphics.renderItemDecorations(font, guiTools$displayStack4, this.leftPos + -87, this.topPos + -35);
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
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + -45), (1.0F - 1.0f) * (this.topPos + -35), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					if (guiTools$displayMasked5) {
						com.mojang.blaze3d.systems.RenderSystem.setShaderColor(0.0f, 0.0f, 0.0f, 1.0f);
						try {
							guiGraphics.renderFakeItem(guiTools$displayStack5, this.leftPos + -45, this.topPos + -35);
						} finally {
							com.mojang.blaze3d.systems.RenderSystem.setShaderColor(1, 1, 1, 1);
						}
					} else {
						guiGraphics.renderFakeItem(guiTools$displayStack5, this.leftPos + -45, this.topPos + -35);
					}
					if (!guiTools$displayMasked5)
						guiGraphics.renderItemDecorations(font, guiTools$displayStack5, this.leftPos + -45, this.topPos + -35);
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
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + -129), (1.0F - 1.0f) * (this.topPos + 10), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					if (guiTools$displayMasked6) {
						com.mojang.blaze3d.systems.RenderSystem.setShaderColor(0.0f, 0.0f, 0.0f, 1.0f);
						try {
							guiGraphics.renderFakeItem(guiTools$displayStack6, this.leftPos + -129, this.topPos + 10);
						} finally {
							com.mojang.blaze3d.systems.RenderSystem.setShaderColor(1, 1, 1, 1);
						}
					} else {
						guiGraphics.renderFakeItem(guiTools$displayStack6, this.leftPos + -129, this.topPos + 10);
					}
					if (!guiTools$displayMasked6)
						guiGraphics.renderItemDecorations(font, guiTools$displayStack6, this.leftPos + -129, this.topPos + 10);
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
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + -87), (1.0F - 1.0f) * (this.topPos + 10), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					if (guiTools$displayMasked7) {
						com.mojang.blaze3d.systems.RenderSystem.setShaderColor(0.0f, 0.0f, 0.0f, 1.0f);
						try {
							guiGraphics.renderFakeItem(guiTools$displayStack7, this.leftPos + -87, this.topPos + 10);
						} finally {
							com.mojang.blaze3d.systems.RenderSystem.setShaderColor(1, 1, 1, 1);
						}
					} else {
						guiGraphics.renderFakeItem(guiTools$displayStack7, this.leftPos + -87, this.topPos + 10);
					}
					if (!guiTools$displayMasked7)
						guiGraphics.renderItemDecorations(font, guiTools$displayStack7, this.leftPos + -87, this.topPos + 10);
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
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + -45), (1.0F - 1.0f) * (this.topPos + 10), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					if (guiTools$displayMasked8) {
						com.mojang.blaze3d.systems.RenderSystem.setShaderColor(0.0f, 0.0f, 0.0f, 1.0f);
						try {
							guiGraphics.renderFakeItem(guiTools$displayStack8, this.leftPos + -45, this.topPos + 10);
						} finally {
							com.mojang.blaze3d.systems.RenderSystem.setShaderColor(1, 1, 1, 1);
						}
					} else {
						guiGraphics.renderFakeItem(guiTools$displayStack8, this.leftPos + -45, this.topPos + 10);
					}
					if (!guiTools$displayMasked8)
						guiGraphics.renderItemDecorations(font, guiTools$displayStack8, this.leftPos + -45, this.topPos + 10);
				} finally {
					guiGraphics.pose().popPose();
				}
			}
			guiTools$itemDisplay9 : {
				if (!(true))
					break guiTools$itemDisplay9;
				net.minecraft.world.item.ItemStack guiTools$displayStack9 = menu.getMenuState(3, "10", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$displayStack9 == null || guiTools$displayStack9.isEmpty())
					break guiTools$itemDisplay9;
				boolean guiTools$displayMasked9 = !(false);
				guiGraphics.pose().pushPose();
				try {
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + 16), (1.0F - 1.0f) * (this.topPos + -80), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					if (guiTools$displayMasked9) {
						com.mojang.blaze3d.systems.RenderSystem.setShaderColor(0.0f, 0.0f, 0.0f, 1.0f);
						try {
							guiGraphics.renderFakeItem(guiTools$displayStack9, this.leftPos + 16, this.topPos + -80);
						} finally {
							com.mojang.blaze3d.systems.RenderSystem.setShaderColor(1, 1, 1, 1);
						}
					} else {
						guiGraphics.renderFakeItem(guiTools$displayStack9, this.leftPos + 16, this.topPos + -80);
					}
					if (!guiTools$displayMasked9)
						guiGraphics.renderItemDecorations(font, guiTools$displayStack9, this.leftPos + 16, this.topPos + -80);
				} finally {
					guiGraphics.pose().popPose();
				}
			}
			guiTools$itemDisplay10 : {
				if (!(true))
					break guiTools$itemDisplay10;
				net.minecraft.world.item.ItemStack guiTools$displayStack10 = menu.getMenuState(3, "11", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$displayStack10 == null || guiTools$displayStack10.isEmpty())
					break guiTools$itemDisplay10;
				boolean guiTools$displayMasked10 = !(false);
				guiGraphics.pose().pushPose();
				try {
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + 57), (1.0F - 1.0f) * (this.topPos + -80), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					if (guiTools$displayMasked10) {
						com.mojang.blaze3d.systems.RenderSystem.setShaderColor(0.0f, 0.0f, 0.0f, 1.0f);
						try {
							guiGraphics.renderFakeItem(guiTools$displayStack10, this.leftPos + 57, this.topPos + -80);
						} finally {
							com.mojang.blaze3d.systems.RenderSystem.setShaderColor(1, 1, 1, 1);
						}
					} else {
						guiGraphics.renderFakeItem(guiTools$displayStack10, this.leftPos + 57, this.topPos + -80);
					}
					if (!guiTools$displayMasked10)
						guiGraphics.renderItemDecorations(font, guiTools$displayStack10, this.leftPos + 57, this.topPos + -80);
				} finally {
					guiGraphics.pose().popPose();
				}
			}
			guiTools$itemDisplay11 : {
				if (!(true))
					break guiTools$itemDisplay11;
				net.minecraft.world.item.ItemStack guiTools$displayStack11 = menu.getMenuState(3, "12", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$displayStack11 == null || guiTools$displayStack11.isEmpty())
					break guiTools$itemDisplay11;
				boolean guiTools$displayMasked11 = !(false);
				guiGraphics.pose().pushPose();
				try {
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + 98), (1.0F - 1.0f) * (this.topPos + -80), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					if (guiTools$displayMasked11) {
						com.mojang.blaze3d.systems.RenderSystem.setShaderColor(0.0f, 0.0f, 0.0f, 1.0f);
						try {
							guiGraphics.renderFakeItem(guiTools$displayStack11, this.leftPos + 98, this.topPos + -80);
						} finally {
							com.mojang.blaze3d.systems.RenderSystem.setShaderColor(1, 1, 1, 1);
						}
					} else {
						guiGraphics.renderFakeItem(guiTools$displayStack11, this.leftPos + 98, this.topPos + -80);
					}
					if (!guiTools$displayMasked11)
						guiGraphics.renderItemDecorations(font, guiTools$displayStack11, this.leftPos + 98, this.topPos + -80);
				} finally {
					guiGraphics.pose().popPose();
				}
			}
			guiTools$itemDisplay12 : {
				if (!(true))
					break guiTools$itemDisplay12;
				net.minecraft.world.item.ItemStack guiTools$displayStack12 = menu.getMenuState(3, "13", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$displayStack12 == null || guiTools$displayStack12.isEmpty())
					break guiTools$itemDisplay12;
				boolean guiTools$displayMasked12 = !(false);
				guiGraphics.pose().pushPose();
				try {
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + 16), (1.0F - 1.0f) * (this.topPos + -35), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					if (guiTools$displayMasked12) {
						com.mojang.blaze3d.systems.RenderSystem.setShaderColor(0.0f, 0.0f, 0.0f, 1.0f);
						try {
							guiGraphics.renderFakeItem(guiTools$displayStack12, this.leftPos + 16, this.topPos + -35);
						} finally {
							com.mojang.blaze3d.systems.RenderSystem.setShaderColor(1, 1, 1, 1);
						}
					} else {
						guiGraphics.renderFakeItem(guiTools$displayStack12, this.leftPos + 16, this.topPos + -35);
					}
					if (!guiTools$displayMasked12)
						guiGraphics.renderItemDecorations(font, guiTools$displayStack12, this.leftPos + 16, this.topPos + -35);
				} finally {
					guiGraphics.pose().popPose();
				}
			}
			guiTools$itemDisplay13 : {
				if (!(true))
					break guiTools$itemDisplay13;
				net.minecraft.world.item.ItemStack guiTools$displayStack13 = menu.getMenuState(3, "14", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$displayStack13 == null || guiTools$displayStack13.isEmpty())
					break guiTools$itemDisplay13;
				boolean guiTools$displayMasked13 = !(false);
				guiGraphics.pose().pushPose();
				try {
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + 57), (1.0F - 1.0f) * (this.topPos + -35), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					if (guiTools$displayMasked13) {
						com.mojang.blaze3d.systems.RenderSystem.setShaderColor(0.0f, 0.0f, 0.0f, 1.0f);
						try {
							guiGraphics.renderFakeItem(guiTools$displayStack13, this.leftPos + 57, this.topPos + -35);
						} finally {
							com.mojang.blaze3d.systems.RenderSystem.setShaderColor(1, 1, 1, 1);
						}
					} else {
						guiGraphics.renderFakeItem(guiTools$displayStack13, this.leftPos + 57, this.topPos + -35);
					}
					if (!guiTools$displayMasked13)
						guiGraphics.renderItemDecorations(font, guiTools$displayStack13, this.leftPos + 57, this.topPos + -35);
				} finally {
					guiGraphics.pose().popPose();
				}
			}
			guiTools$itemDisplay14 : {
				if (!(true))
					break guiTools$itemDisplay14;
				net.minecraft.world.item.ItemStack guiTools$displayStack14 = menu.getMenuState(3, "15", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$displayStack14 == null || guiTools$displayStack14.isEmpty())
					break guiTools$itemDisplay14;
				boolean guiTools$displayMasked14 = !(false);
				guiGraphics.pose().pushPose();
				try {
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + 98), (1.0F - 1.0f) * (this.topPos + -35), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					if (guiTools$displayMasked14) {
						com.mojang.blaze3d.systems.RenderSystem.setShaderColor(0.0f, 0.0f, 0.0f, 1.0f);
						try {
							guiGraphics.renderFakeItem(guiTools$displayStack14, this.leftPos + 98, this.topPos + -35);
						} finally {
							com.mojang.blaze3d.systems.RenderSystem.setShaderColor(1, 1, 1, 1);
						}
					} else {
						guiGraphics.renderFakeItem(guiTools$displayStack14, this.leftPos + 98, this.topPos + -35);
					}
					if (!guiTools$displayMasked14)
						guiGraphics.renderItemDecorations(font, guiTools$displayStack14, this.leftPos + 98, this.topPos + -35);
				} finally {
					guiGraphics.pose().popPose();
				}
			}
			guiTools$itemDisplay15 : {
				if (!(true))
					break guiTools$itemDisplay15;
				net.minecraft.world.item.ItemStack guiTools$displayStack15 = menu.getMenuState(3, "16", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$displayStack15 == null || guiTools$displayStack15.isEmpty())
					break guiTools$itemDisplay15;
				boolean guiTools$displayMasked15 = !(false);
				guiGraphics.pose().pushPose();
				try {
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + 16), (1.0F - 1.0f) * (this.topPos + 10), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					if (guiTools$displayMasked15) {
						com.mojang.blaze3d.systems.RenderSystem.setShaderColor(0.0f, 0.0f, 0.0f, 1.0f);
						try {
							guiGraphics.renderFakeItem(guiTools$displayStack15, this.leftPos + 16, this.topPos + 10);
						} finally {
							com.mojang.blaze3d.systems.RenderSystem.setShaderColor(1, 1, 1, 1);
						}
					} else {
						guiGraphics.renderFakeItem(guiTools$displayStack15, this.leftPos + 16, this.topPos + 10);
					}
					if (!guiTools$displayMasked15)
						guiGraphics.renderItemDecorations(font, guiTools$displayStack15, this.leftPos + 16, this.topPos + 10);
				} finally {
					guiGraphics.pose().popPose();
				}
			}
			guiTools$itemDisplay16 : {
				if (!(true))
					break guiTools$itemDisplay16;
				net.minecraft.world.item.ItemStack guiTools$displayStack16 = menu.getMenuState(3, "17", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$displayStack16 == null || guiTools$displayStack16.isEmpty())
					break guiTools$itemDisplay16;
				boolean guiTools$displayMasked16 = !(false);
				guiGraphics.pose().pushPose();
				try {
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + 57), (1.0F - 1.0f) * (this.topPos + 10), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					if (guiTools$displayMasked16) {
						com.mojang.blaze3d.systems.RenderSystem.setShaderColor(0.0f, 0.0f, 0.0f, 1.0f);
						try {
							guiGraphics.renderFakeItem(guiTools$displayStack16, this.leftPos + 57, this.topPos + 10);
						} finally {
							com.mojang.blaze3d.systems.RenderSystem.setShaderColor(1, 1, 1, 1);
						}
					} else {
						guiGraphics.renderFakeItem(guiTools$displayStack16, this.leftPos + 57, this.topPos + 10);
					}
					if (!guiTools$displayMasked16)
						guiGraphics.renderItemDecorations(font, guiTools$displayStack16, this.leftPos + 57, this.topPos + 10);
				} finally {
					guiGraphics.pose().popPose();
				}
			}
			guiTools$itemDisplay17 : {
				if (!(true))
					break guiTools$itemDisplay17;
				net.minecraft.world.item.ItemStack guiTools$displayStack17 = menu.getMenuState(3, "18", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$displayStack17 == null || guiTools$displayStack17.isEmpty())
					break guiTools$itemDisplay17;
				boolean guiTools$displayMasked17 = !(false);
				guiGraphics.pose().pushPose();
				try {
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + 98), (1.0F - 1.0f) * (this.topPos + 10), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					if (guiTools$displayMasked17) {
						com.mojang.blaze3d.systems.RenderSystem.setShaderColor(0.0f, 0.0f, 0.0f, 1.0f);
						try {
							guiGraphics.renderFakeItem(guiTools$displayStack17, this.leftPos + 98, this.topPos + 10);
						} finally {
							com.mojang.blaze3d.systems.RenderSystem.setShaderColor(1, 1, 1, 1);
						}
					} else {
						guiGraphics.renderFakeItem(guiTools$displayStack17, this.leftPos + 98, this.topPos + 10);
					}
					if (!guiTools$displayMasked17)
						guiGraphics.renderItemDecorations(font, guiTools$displayStack17, this.leftPos + 98, this.topPos + 10);
				} finally {
					guiGraphics.pose().popPose();
				}
			}
			guiTools$itemDisplay18 : {
				if (!(true))
					break guiTools$itemDisplay18;
				net.minecraft.world.item.ItemStack guiTools$displayStack18 = menu.getMenuState(3, "19", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$displayStack18 == null || guiTools$displayStack18.isEmpty())
					break guiTools$itemDisplay18;
				boolean guiTools$displayMasked18 = false;
				guiGraphics.pose().pushPose();
				try {
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + -129), (1.0F - 1.0f) * (this.topPos + -80), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					guiGraphics.renderFakeItem(guiTools$displayStack18, this.leftPos + -129, this.topPos + -80);
				} finally {
					guiGraphics.pose().popPose();
				}
			}
			guiTools$itemDisplay19 : {
				if (!(true))
					break guiTools$itemDisplay19;
				net.minecraft.world.item.ItemStack guiTools$displayStack19 = menu.getMenuState(3, "20", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$displayStack19 == null || guiTools$displayStack19.isEmpty())
					break guiTools$itemDisplay19;
				boolean guiTools$displayMasked19 = false;
				guiGraphics.pose().pushPose();
				try {
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + -87), (1.0F - 1.0f) * (this.topPos + -80), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					guiGraphics.renderFakeItem(guiTools$displayStack19, this.leftPos + -87, this.topPos + -80);
				} finally {
					guiGraphics.pose().popPose();
				}
			}
			guiTools$itemDisplay20 : {
				if (!(true))
					break guiTools$itemDisplay20;
				net.minecraft.world.item.ItemStack guiTools$displayStack20 = menu.getMenuState(3, "21", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$displayStack20 == null || guiTools$displayStack20.isEmpty())
					break guiTools$itemDisplay20;
				boolean guiTools$displayMasked20 = false;
				guiGraphics.pose().pushPose();
				try {
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + -45), (1.0F - 1.0f) * (this.topPos + -80), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					guiGraphics.renderFakeItem(guiTools$displayStack20, this.leftPos + -45, this.topPos + -80);
				} finally {
					guiGraphics.pose().popPose();
				}
			}
			guiTools$itemDisplay21 : {
				if (!(true))
					break guiTools$itemDisplay21;
				net.minecraft.world.item.ItemStack guiTools$displayStack21 = menu.getMenuState(3, "22", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$displayStack21 == null || guiTools$displayStack21.isEmpty())
					break guiTools$itemDisplay21;
				boolean guiTools$displayMasked21 = false;
				guiGraphics.pose().pushPose();
				try {
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + -129), (1.0F - 1.0f) * (this.topPos + -35), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					guiGraphics.renderFakeItem(guiTools$displayStack21, this.leftPos + -129, this.topPos + -35);
				} finally {
					guiGraphics.pose().popPose();
				}
			}
			guiTools$itemDisplay22 : {
				if (!(true))
					break guiTools$itemDisplay22;
				net.minecraft.world.item.ItemStack guiTools$displayStack22 = menu.getMenuState(3, "23", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$displayStack22 == null || guiTools$displayStack22.isEmpty())
					break guiTools$itemDisplay22;
				boolean guiTools$displayMasked22 = false;
				guiGraphics.pose().pushPose();
				try {
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + -87), (1.0F - 1.0f) * (this.topPos + -35), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					guiGraphics.renderFakeItem(guiTools$displayStack22, this.leftPos + -87, this.topPos + -35);
				} finally {
					guiGraphics.pose().popPose();
				}
			}
			guiTools$itemDisplay23 : {
				if (!(true))
					break guiTools$itemDisplay23;
				net.minecraft.world.item.ItemStack guiTools$displayStack23 = menu.getMenuState(3, "24", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$displayStack23 == null || guiTools$displayStack23.isEmpty())
					break guiTools$itemDisplay23;
				boolean guiTools$displayMasked23 = false;
				guiGraphics.pose().pushPose();
				try {
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + -45), (1.0F - 1.0f) * (this.topPos + -35), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					guiGraphics.renderFakeItem(guiTools$displayStack23, this.leftPos + -45, this.topPos + -35);
				} finally {
					guiGraphics.pose().popPose();
				}
			}
			guiTools$itemDisplay24 : {
				if (!(true))
					break guiTools$itemDisplay24;
				net.minecraft.world.item.ItemStack guiTools$displayStack24 = menu.getMenuState(3, "25", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$displayStack24 == null || guiTools$displayStack24.isEmpty())
					break guiTools$itemDisplay24;
				boolean guiTools$displayMasked24 = false;
				guiGraphics.pose().pushPose();
				try {
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + -129), (1.0F - 1.0f) * (this.topPos + 10), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					guiGraphics.renderFakeItem(guiTools$displayStack24, this.leftPos + -129, this.topPos + 10);
				} finally {
					guiGraphics.pose().popPose();
				}
			}
			guiTools$itemDisplay25 : {
				if (!(true))
					break guiTools$itemDisplay25;
				net.minecraft.world.item.ItemStack guiTools$displayStack25 = menu.getMenuState(3, "26", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$displayStack25 == null || guiTools$displayStack25.isEmpty())
					break guiTools$itemDisplay25;
				boolean guiTools$displayMasked25 = false;
				guiGraphics.pose().pushPose();
				try {
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + -87), (1.0F - 1.0f) * (this.topPos + 10), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					guiGraphics.renderFakeItem(guiTools$displayStack25, this.leftPos + -87, this.topPos + 10);
				} finally {
					guiGraphics.pose().popPose();
				}
			}
			guiTools$itemDisplay26 : {
				if (!(true))
					break guiTools$itemDisplay26;
				net.minecraft.world.item.ItemStack guiTools$displayStack26 = menu.getMenuState(3, "27", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$displayStack26 == null || guiTools$displayStack26.isEmpty())
					break guiTools$itemDisplay26;
				boolean guiTools$displayMasked26 = false;
				guiGraphics.pose().pushPose();
				try {
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + -45), (1.0F - 1.0f) * (this.topPos + 10), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					guiGraphics.renderFakeItem(guiTools$displayStack26, this.leftPos + -45, this.topPos + 10);
				} finally {
					guiGraphics.pose().popPose();
				}
			}
			guiTools$itemDisplay27 : {
				if (!(true))
					break guiTools$itemDisplay27;
				net.minecraft.world.item.ItemStack guiTools$displayStack27 = menu.getMenuState(3, "28", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$displayStack27 == null || guiTools$displayStack27.isEmpty())
					break guiTools$itemDisplay27;
				boolean guiTools$displayMasked27 = false;
				guiGraphics.pose().pushPose();
				try {
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + 16), (1.0F - 1.0f) * (this.topPos + -80), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					guiGraphics.renderFakeItem(guiTools$displayStack27, this.leftPos + 16, this.topPos + -80);
				} finally {
					guiGraphics.pose().popPose();
				}
			}
			guiTools$itemDisplay28 : {
				if (!(true))
					break guiTools$itemDisplay28;
				net.minecraft.world.item.ItemStack guiTools$displayStack28 = menu.getMenuState(3, "29", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$displayStack28 == null || guiTools$displayStack28.isEmpty())
					break guiTools$itemDisplay28;
				boolean guiTools$displayMasked28 = false;
				guiGraphics.pose().pushPose();
				try {
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + 57), (1.0F - 1.0f) * (this.topPos + -80), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					guiGraphics.renderFakeItem(guiTools$displayStack28, this.leftPos + 57, this.topPos + -80);
				} finally {
					guiGraphics.pose().popPose();
				}
			}
			guiTools$itemDisplay29 : {
				if (!(true))
					break guiTools$itemDisplay29;
				net.minecraft.world.item.ItemStack guiTools$displayStack29 = menu.getMenuState(3, "30", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$displayStack29 == null || guiTools$displayStack29.isEmpty())
					break guiTools$itemDisplay29;
				boolean guiTools$displayMasked29 = false;
				guiGraphics.pose().pushPose();
				try {
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + 98), (1.0F - 1.0f) * (this.topPos + -80), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					guiGraphics.renderFakeItem(guiTools$displayStack29, this.leftPos + 98, this.topPos + -80);
				} finally {
					guiGraphics.pose().popPose();
				}
			}
			guiTools$itemDisplay30 : {
				if (!(true))
					break guiTools$itemDisplay30;
				net.minecraft.world.item.ItemStack guiTools$displayStack30 = menu.getMenuState(3, "31", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$displayStack30 == null || guiTools$displayStack30.isEmpty())
					break guiTools$itemDisplay30;
				boolean guiTools$displayMasked30 = false;
				guiGraphics.pose().pushPose();
				try {
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + 16), (1.0F - 1.0f) * (this.topPos + -35), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					guiGraphics.renderFakeItem(guiTools$displayStack30, this.leftPos + 16, this.topPos + -35);
				} finally {
					guiGraphics.pose().popPose();
				}
			}
			guiTools$itemDisplay31 : {
				if (!(true))
					break guiTools$itemDisplay31;
				net.minecraft.world.item.ItemStack guiTools$displayStack31 = menu.getMenuState(3, "32", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$displayStack31 == null || guiTools$displayStack31.isEmpty())
					break guiTools$itemDisplay31;
				boolean guiTools$displayMasked31 = false;
				guiGraphics.pose().pushPose();
				try {
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + 57), (1.0F - 1.0f) * (this.topPos + -35), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					guiGraphics.renderFakeItem(guiTools$displayStack31, this.leftPos + 57, this.topPos + -35);
				} finally {
					guiGraphics.pose().popPose();
				}
			}
			guiTools$itemDisplay32 : {
				if (!(true))
					break guiTools$itemDisplay32;
				net.minecraft.world.item.ItemStack guiTools$displayStack32 = menu.getMenuState(3, "33", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$displayStack32 == null || guiTools$displayStack32.isEmpty())
					break guiTools$itemDisplay32;
				boolean guiTools$displayMasked32 = false;
				guiGraphics.pose().pushPose();
				try {
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + 98), (1.0F - 1.0f) * (this.topPos + -35), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					guiGraphics.renderFakeItem(guiTools$displayStack32, this.leftPos + 98, this.topPos + -35);
				} finally {
					guiGraphics.pose().popPose();
				}
			}
			guiTools$itemDisplay33 : {
				if (!(true))
					break guiTools$itemDisplay33;
				net.minecraft.world.item.ItemStack guiTools$displayStack33 = menu.getMenuState(3, "34", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$displayStack33 == null || guiTools$displayStack33.isEmpty())
					break guiTools$itemDisplay33;
				boolean guiTools$displayMasked33 = false;
				guiGraphics.pose().pushPose();
				try {
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + 16), (1.0F - 1.0f) * (this.topPos + 10), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					guiGraphics.renderFakeItem(guiTools$displayStack33, this.leftPos + 16, this.topPos + 10);
				} finally {
					guiGraphics.pose().popPose();
				}
			}
			guiTools$itemDisplay34 : {
				if (!(true))
					break guiTools$itemDisplay34;
				net.minecraft.world.item.ItemStack guiTools$displayStack34 = menu.getMenuState(3, "35", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$displayStack34 == null || guiTools$displayStack34.isEmpty())
					break guiTools$itemDisplay34;
				boolean guiTools$displayMasked34 = false;
				guiGraphics.pose().pushPose();
				try {
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + 57), (1.0F - 1.0f) * (this.topPos + 10), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					guiGraphics.renderFakeItem(guiTools$displayStack34, this.leftPos + 57, this.topPos + 10);
				} finally {
					guiGraphics.pose().popPose();
				}
			}
			guiTools$itemDisplay35 : {
				if (!(true))
					break guiTools$itemDisplay35;
				net.minecraft.world.item.ItemStack guiTools$displayStack35 = menu.getMenuState(3, "36", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$displayStack35 == null || guiTools$displayStack35.isEmpty())
					break guiTools$itemDisplay35;
				boolean guiTools$displayMasked35 = false;
				guiGraphics.pose().pushPose();
				try {
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + 98), (1.0F - 1.0f) * (this.topPos + 10), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					guiGraphics.renderFakeItem(guiTools$displayStack35, this.leftPos + 98, this.topPos + 10);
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
			guiTools$alphaBlit(guiGraphics, IMAGE_1, this.leftPos + -138, this.topPos + -49, 0, 0, 10, 10, 10, 10);
			guiTools$alphaBlit(guiGraphics, IMAGE_2, this.leftPos + -138, this.topPos + -60, 0, 0, 10, 10, 10, 10);
			guiTools$alphaBlit(guiGraphics, IMAGE_3, this.leftPos + -96, this.topPos + -49, 0, 0, 10, 10, 10, 10);
			guiTools$alphaBlit(guiGraphics, IMAGE_4, this.leftPos + -96, this.topPos + -60, 0, 0, 10, 10, 10, 10);
			guiTools$alphaBlit(guiGraphics, IMAGE_5, this.leftPos + -54, this.topPos + -49, 0, 0, 10, 10, 10, 10);
			guiTools$alphaBlit(guiGraphics, IMAGE_6, this.leftPos + -54, this.topPos + -60, 0, 0, 10, 10, 10, 10);
			guiTools$alphaBlit(guiGraphics, IMAGE_7, this.leftPos + -138, this.topPos + -4, 0, 0, 10, 10, 10, 10);
			guiTools$alphaBlit(guiGraphics, IMAGE_8, this.leftPos + -138, this.topPos + -15, 0, 0, 10, 10, 10, 10);
			guiTools$alphaBlit(guiGraphics, IMAGE_9, this.leftPos + -138, this.topPos + 41, 0, 0, 10, 10, 10, 10);
			guiTools$alphaBlit(guiGraphics, IMAGE_10, this.leftPos + -138, this.topPos + 30, 0, 0, 10, 10, 10, 10);
			guiTools$alphaBlit(guiGraphics, IMAGE_11, this.leftPos + -96, this.topPos + -4, 0, 0, 10, 10, 10, 10);
			guiTools$alphaBlit(guiGraphics, IMAGE_12, this.leftPos + -96, this.topPos + -15, 0, 0, 10, 10, 10, 10);
			guiTools$alphaBlit(guiGraphics, IMAGE_13, this.leftPos + -54, this.topPos + -4, 0, 0, 10, 10, 10, 10);
			guiTools$alphaBlit(guiGraphics, IMAGE_14, this.leftPos + -54, this.topPos + -15, 0, 0, 10, 10, 10, 10);
			guiTools$alphaBlit(guiGraphics, IMAGE_15, this.leftPos + -96, this.topPos + 41, 0, 0, 10, 10, 10, 10);
			guiTools$alphaBlit(guiGraphics, IMAGE_16, this.leftPos + -96, this.topPos + 30, 0, 0, 10, 10, 10, 10);
			guiTools$alphaBlit(guiGraphics, IMAGE_17, this.leftPos + -54, this.topPos + 41, 0, 0, 10, 10, 10, 10);
			guiTools$alphaBlit(guiGraphics, IMAGE_18, this.leftPos + -54, this.topPos + 30, 0, 0, 10, 10, 10, 10);
			guiTools$alphaBlit(guiGraphics, IMAGE_19, this.leftPos + 7, this.topPos + -49, 0, 0, 10, 10, 10, 10);
			guiTools$alphaBlit(guiGraphics, IMAGE_20, this.leftPos + 7, this.topPos + -60, 0, 0, 10, 10, 10, 10);
			guiTools$alphaBlit(guiGraphics, IMAGE_21, this.leftPos + 48, this.topPos + -49, 0, 0, 10, 10, 10, 10);
			guiTools$alphaBlit(guiGraphics, IMAGE_22, this.leftPos + 48, this.topPos + -60, 0, 0, 10, 10, 10, 10);
			guiTools$alphaBlit(guiGraphics, IMAGE_23, this.leftPos + 89, this.topPos + -49, 0, 0, 10, 10, 10, 10);
			guiTools$alphaBlit(guiGraphics, IMAGE_24, this.leftPos + 89, this.topPos + -60, 0, 0, 10, 10, 10, 10);
			guiTools$alphaBlit(guiGraphics, IMAGE_25, this.leftPos + 7, this.topPos + -4, 0, 0, 10, 10, 10, 10);
			guiTools$alphaBlit(guiGraphics, IMAGE_26, this.leftPos + 7, this.topPos + -15, 0, 0, 10, 10, 10, 10);
			guiTools$alphaBlit(guiGraphics, IMAGE_27, this.leftPos + 48, this.topPos + -4, 0, 0, 10, 10, 10, 10);
			guiTools$alphaBlit(guiGraphics, IMAGE_28, this.leftPos + 48, this.topPos + -15, 0, 0, 10, 10, 10, 10);
			guiTools$alphaBlit(guiGraphics, IMAGE_29, this.leftPos + 89, this.topPos + -4, 0, 0, 10, 10, 10, 10);
			guiTools$alphaBlit(guiGraphics, IMAGE_30, this.leftPos + 89, this.topPos + -15, 0, 0, 10, 10, 10, 10);
			guiTools$alphaBlit(guiGraphics, IMAGE_31, this.leftPos + 7, this.topPos + 41, 0, 0, 10, 10, 10, 10);
			guiTools$alphaBlit(guiGraphics, IMAGE_32, this.leftPos + 7, this.topPos + 30, 0, 0, 10, 10, 10, 10);
			guiTools$alphaBlit(guiGraphics, IMAGE_33, this.leftPos + 48, this.topPos + 41, 0, 0, 10, 10, 10, 10);
			guiTools$alphaBlit(guiGraphics, IMAGE_34, this.leftPos + 48, this.topPos + 30, 0, 0, 10, 10, 10, 10);
			guiTools$alphaBlit(guiGraphics, IMAGE_35, this.leftPos + 89, this.topPos + 41, 0, 0, 10, 10, 10, 10);
			guiTools$alphaBlit(guiGraphics, IMAGE_36, this.leftPos + 89, this.topPos + 30, 0, 0, 10, 10, 10, 10);
			guiTools$advancedImage1 : {
				if (button_itemslot_icon1.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 18;
					int guiTools$visibleHeight = 18;
					button_itemslot_icon1.setX(this.leftPos + -130 + guiTools$xOffset);
					button_itemslot_icon1.setY(this.topPos + -81 + guiTools$yOffset);
					button_itemslot_icon1.setWidth(guiTools$visibleWidth);
					button_itemslot_icon1.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= button_itemslot_icon1.getX() && mouseY >= button_itemslot_icon1.getY() && mouseX < button_itemslot_icon1.getX() + button_itemslot_icon1.getWidth()
							&& mouseY < button_itemslot_icon1.getY() + button_itemslot_icon1.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + -130 + guiTools$xOffset, this.topPos + -81 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 18, 18);
					}
				}
			}
			guiTools$advancedImage2 : {
				if (button_itemslot_icon2.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 18;
					int guiTools$visibleHeight = 18;
					button_itemslot_icon2.setX(this.leftPos + -88 + guiTools$xOffset);
					button_itemslot_icon2.setY(this.topPos + -81 + guiTools$yOffset);
					button_itemslot_icon2.setWidth(guiTools$visibleWidth);
					button_itemslot_icon2.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= button_itemslot_icon2.getX() && mouseY >= button_itemslot_icon2.getY() && mouseX < button_itemslot_icon2.getX() + button_itemslot_icon2.getWidth()
							&& mouseY < button_itemslot_icon2.getY() + button_itemslot_icon2.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + -88 + guiTools$xOffset, this.topPos + -81 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 18, 18);
					}
				}
			}
			guiTools$advancedImage3 : {
				if (button_itemslot_icon3.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 18;
					int guiTools$visibleHeight = 18;
					button_itemslot_icon3.setX(this.leftPos + -46 + guiTools$xOffset);
					button_itemslot_icon3.setY(this.topPos + -81 + guiTools$yOffset);
					button_itemslot_icon3.setWidth(guiTools$visibleWidth);
					button_itemslot_icon3.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= button_itemslot_icon3.getX() && mouseY >= button_itemslot_icon3.getY() && mouseX < button_itemslot_icon3.getX() + button_itemslot_icon3.getWidth()
							&& mouseY < button_itemslot_icon3.getY() + button_itemslot_icon3.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + -46 + guiTools$xOffset, this.topPos + -81 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 18, 18);
					}
				}
			}
			guiTools$advancedImage4 : {
				if (button_itemslot_icon4.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 18;
					int guiTools$visibleHeight = 18;
					button_itemslot_icon4.setX(this.leftPos + -130 + guiTools$xOffset);
					button_itemslot_icon4.setY(this.topPos + -36 + guiTools$yOffset);
					button_itemslot_icon4.setWidth(guiTools$visibleWidth);
					button_itemslot_icon4.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= button_itemslot_icon4.getX() && mouseY >= button_itemslot_icon4.getY() && mouseX < button_itemslot_icon4.getX() + button_itemslot_icon4.getWidth()
							&& mouseY < button_itemslot_icon4.getY() + button_itemslot_icon4.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + -130 + guiTools$xOffset, this.topPos + -36 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 18, 18);
					}
				}
			}
			guiTools$advancedImage5 : {
				if (button_itemslot_icon5.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 18;
					int guiTools$visibleHeight = 18;
					button_itemslot_icon5.setX(this.leftPos + -88 + guiTools$xOffset);
					button_itemslot_icon5.setY(this.topPos + -36 + guiTools$yOffset);
					button_itemslot_icon5.setWidth(guiTools$visibleWidth);
					button_itemslot_icon5.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= button_itemslot_icon5.getX() && mouseY >= button_itemslot_icon5.getY() && mouseX < button_itemslot_icon5.getX() + button_itemslot_icon5.getWidth()
							&& mouseY < button_itemslot_icon5.getY() + button_itemslot_icon5.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + -88 + guiTools$xOffset, this.topPos + -36 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 18, 18);
					}
				}
			}
			guiTools$advancedImage6 : {
				if (button_itemslot_icon6.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 18;
					int guiTools$visibleHeight = 18;
					button_itemslot_icon6.setX(this.leftPos + -46 + guiTools$xOffset);
					button_itemslot_icon6.setY(this.topPos + -36 + guiTools$yOffset);
					button_itemslot_icon6.setWidth(guiTools$visibleWidth);
					button_itemslot_icon6.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= button_itemslot_icon6.getX() && mouseY >= button_itemslot_icon6.getY() && mouseX < button_itemslot_icon6.getX() + button_itemslot_icon6.getWidth()
							&& mouseY < button_itemslot_icon6.getY() + button_itemslot_icon6.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + -46 + guiTools$xOffset, this.topPos + -36 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 18, 18);
					}
				}
			}
			guiTools$advancedImage7 : {
				if (button_itemslot_icon7.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 18;
					int guiTools$visibleHeight = 18;
					button_itemslot_icon7.setX(this.leftPos + -130 + guiTools$xOffset);
					button_itemslot_icon7.setY(this.topPos + 9 + guiTools$yOffset);
					button_itemslot_icon7.setWidth(guiTools$visibleWidth);
					button_itemslot_icon7.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= button_itemslot_icon7.getX() && mouseY >= button_itemslot_icon7.getY() && mouseX < button_itemslot_icon7.getX() + button_itemslot_icon7.getWidth()
							&& mouseY < button_itemslot_icon7.getY() + button_itemslot_icon7.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + -130 + guiTools$xOffset, this.topPos + 9 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 18, 18);
					}
				}
			}
			guiTools$advancedImage8 : {
				if (button_itemslot_icon8.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 18;
					int guiTools$visibleHeight = 18;
					button_itemslot_icon8.setX(this.leftPos + -88 + guiTools$xOffset);
					button_itemslot_icon8.setY(this.topPos + 9 + guiTools$yOffset);
					button_itemslot_icon8.setWidth(guiTools$visibleWidth);
					button_itemslot_icon8.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= button_itemslot_icon8.getX() && mouseY >= button_itemslot_icon8.getY() && mouseX < button_itemslot_icon8.getX() + button_itemslot_icon8.getWidth()
							&& mouseY < button_itemslot_icon8.getY() + button_itemslot_icon8.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + -88 + guiTools$xOffset, this.topPos + 9 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 18, 18);
					}
				}
			}
			guiTools$advancedImage9 : {
				if (button_itemslot_icon9.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 18;
					int guiTools$visibleHeight = 18;
					button_itemslot_icon9.setX(this.leftPos + -46 + guiTools$xOffset);
					button_itemslot_icon9.setY(this.topPos + 9 + guiTools$yOffset);
					button_itemslot_icon9.setWidth(guiTools$visibleWidth);
					button_itemslot_icon9.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= button_itemslot_icon9.getX() && mouseY >= button_itemslot_icon9.getY() && mouseX < button_itemslot_icon9.getX() + button_itemslot_icon9.getWidth()
							&& mouseY < button_itemslot_icon9.getY() + button_itemslot_icon9.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + -46 + guiTools$xOffset, this.topPos + 9 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 18, 18);
					}
				}
			}
			guiTools$advancedImage10 : {
				if (button_itemslot_icon10.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 18;
					int guiTools$visibleHeight = 18;
					button_itemslot_icon10.setX(this.leftPos + 15 + guiTools$xOffset);
					button_itemslot_icon10.setY(this.topPos + -81 + guiTools$yOffset);
					button_itemslot_icon10.setWidth(guiTools$visibleWidth);
					button_itemslot_icon10.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= button_itemslot_icon10.getX() && mouseY >= button_itemslot_icon10.getY() && mouseX < button_itemslot_icon10.getX() + button_itemslot_icon10.getWidth()
							&& mouseY < button_itemslot_icon10.getY() + button_itemslot_icon10.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + 15 + guiTools$xOffset, this.topPos + -81 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 18, 18);
					}
				}
			}
			guiTools$advancedImage11 : {
				if (button_itemslot_icon11.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 18;
					int guiTools$visibleHeight = 18;
					button_itemslot_icon11.setX(this.leftPos + 56 + guiTools$xOffset);
					button_itemslot_icon11.setY(this.topPos + -81 + guiTools$yOffset);
					button_itemslot_icon11.setWidth(guiTools$visibleWidth);
					button_itemslot_icon11.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= button_itemslot_icon11.getX() && mouseY >= button_itemslot_icon11.getY() && mouseX < button_itemslot_icon11.getX() + button_itemslot_icon11.getWidth()
							&& mouseY < button_itemslot_icon11.getY() + button_itemslot_icon11.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + 56 + guiTools$xOffset, this.topPos + -81 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 18, 18);
					}
				}
			}
			guiTools$advancedImage12 : {
				if (button_itemslot_icon12.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 18;
					int guiTools$visibleHeight = 18;
					button_itemslot_icon12.setX(this.leftPos + 97 + guiTools$xOffset);
					button_itemslot_icon12.setY(this.topPos + -81 + guiTools$yOffset);
					button_itemslot_icon12.setWidth(guiTools$visibleWidth);
					button_itemslot_icon12.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= button_itemslot_icon12.getX() && mouseY >= button_itemslot_icon12.getY() && mouseX < button_itemslot_icon12.getX() + button_itemslot_icon12.getWidth()
							&& mouseY < button_itemslot_icon12.getY() + button_itemslot_icon12.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + 97 + guiTools$xOffset, this.topPos + -81 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 18, 18);
					}
				}
			}
			guiTools$advancedImage13 : {
				if (button_itemslot_icon13.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 18;
					int guiTools$visibleHeight = 18;
					button_itemslot_icon13.setX(this.leftPos + 15 + guiTools$xOffset);
					button_itemslot_icon13.setY(this.topPos + -36 + guiTools$yOffset);
					button_itemslot_icon13.setWidth(guiTools$visibleWidth);
					button_itemslot_icon13.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= button_itemslot_icon13.getX() && mouseY >= button_itemslot_icon13.getY() && mouseX < button_itemslot_icon13.getX() + button_itemslot_icon13.getWidth()
							&& mouseY < button_itemslot_icon13.getY() + button_itemslot_icon13.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + 15 + guiTools$xOffset, this.topPos + -36 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 18, 18);
					}
				}
			}
			guiTools$advancedImage14 : {
				if (button_itemslot_icon14.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 18;
					int guiTools$visibleHeight = 18;
					button_itemslot_icon14.setX(this.leftPos + 56 + guiTools$xOffset);
					button_itemslot_icon14.setY(this.topPos + -36 + guiTools$yOffset);
					button_itemslot_icon14.setWidth(guiTools$visibleWidth);
					button_itemslot_icon14.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= button_itemslot_icon14.getX() && mouseY >= button_itemslot_icon14.getY() && mouseX < button_itemslot_icon14.getX() + button_itemslot_icon14.getWidth()
							&& mouseY < button_itemslot_icon14.getY() + button_itemslot_icon14.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + 56 + guiTools$xOffset, this.topPos + -36 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 18, 18);
					}
				}
			}
			guiTools$advancedImage15 : {
				if (button_itemslot_icon15.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 18;
					int guiTools$visibleHeight = 18;
					button_itemslot_icon15.setX(this.leftPos + 97 + guiTools$xOffset);
					button_itemslot_icon15.setY(this.topPos + -36 + guiTools$yOffset);
					button_itemslot_icon15.setWidth(guiTools$visibleWidth);
					button_itemslot_icon15.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= button_itemslot_icon15.getX() && mouseY >= button_itemslot_icon15.getY() && mouseX < button_itemslot_icon15.getX() + button_itemslot_icon15.getWidth()
							&& mouseY < button_itemslot_icon15.getY() + button_itemslot_icon15.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + 97 + guiTools$xOffset, this.topPos + -36 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 18, 18);
					}
				}
			}
			guiTools$advancedImage16 : {
				if (button_itemslot_icon16.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 18;
					int guiTools$visibleHeight = 18;
					button_itemslot_icon16.setX(this.leftPos + 15 + guiTools$xOffset);
					button_itemslot_icon16.setY(this.topPos + 9 + guiTools$yOffset);
					button_itemslot_icon16.setWidth(guiTools$visibleWidth);
					button_itemslot_icon16.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= button_itemslot_icon16.getX() && mouseY >= button_itemslot_icon16.getY() && mouseX < button_itemslot_icon16.getX() + button_itemslot_icon16.getWidth()
							&& mouseY < button_itemslot_icon16.getY() + button_itemslot_icon16.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + 15 + guiTools$xOffset, this.topPos + 9 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 18, 18);
					}
				}
			}
			guiTools$advancedImage17 : {
				if (button_itemslot_icon17.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 18;
					int guiTools$visibleHeight = 18;
					button_itemslot_icon17.setX(this.leftPos + 56 + guiTools$xOffset);
					button_itemslot_icon17.setY(this.topPos + 9 + guiTools$yOffset);
					button_itemslot_icon17.setWidth(guiTools$visibleWidth);
					button_itemslot_icon17.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= button_itemslot_icon17.getX() && mouseY >= button_itemslot_icon17.getY() && mouseX < button_itemslot_icon17.getX() + button_itemslot_icon17.getWidth()
							&& mouseY < button_itemslot_icon17.getY() + button_itemslot_icon17.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + 56 + guiTools$xOffset, this.topPos + 9 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 18, 18);
					}
				}
			}
			guiTools$advancedImage18 : {
				if (button_itemslot_icon18.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 18;
					int guiTools$visibleHeight = 18;
					button_itemslot_icon18.setX(this.leftPos + 97 + guiTools$xOffset);
					button_itemslot_icon18.setY(this.topPos + 9 + guiTools$yOffset);
					button_itemslot_icon18.setWidth(guiTools$visibleWidth);
					button_itemslot_icon18.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= button_itemslot_icon18.getX() && mouseY >= button_itemslot_icon18.getY() && mouseX < button_itemslot_icon18.getX() + button_itemslot_icon18.getWidth()
							&& mouseY < button_itemslot_icon18.getY() + button_itemslot_icon18.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + 97 + guiTools$xOffset, this.topPos + 9 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 18, 18);
					}
				}
			}
			guiTools$advancedImage19 : {
				if (button_bookmark_magenta_chefsdiarychangefoodfilt_2.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 21;
					int guiTools$visibleHeight = 21;
					button_bookmark_magenta_chefsdiarychangefoodfilt_2.setX(this.leftPos + 12 + guiTools$xOffset);
					button_bookmark_magenta_chefsdiarychangefoodfilt_2.setY(this.topPos + 86 + guiTools$yOffset);
					button_bookmark_magenta_chefsdiarychangefoodfilt_2.setWidth(guiTools$visibleWidth);
					button_bookmark_magenta_chefsdiarychangefoodfilt_2.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_magenta.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= button_bookmark_magenta_chefsdiarychangefoodfilt_2.getX() && mouseY >= button_bookmark_magenta_chefsdiarychangefoodfilt_2.getY()
							&& mouseX < button_bookmark_magenta_chefsdiarychangefoodfilt_2.getX() + button_bookmark_magenta_chefsdiarychangefoodfilt_2.getWidth()
							&& mouseY < button_bookmark_magenta_chefsdiarychangefoodfilt_2.getY() + button_bookmark_magenta_chefsdiarychangefoodfilt_2.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + 12 + guiTools$xOffset, this.topPos + 86 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 21, 21);
					}
				}
			}
			guiTools$advancedImage20 : {
				if (button_bookmark_orange_chefsdiarychangefoodfilt_2.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 21;
					int guiTools$visibleHeight = 21;
					button_bookmark_orange_chefsdiarychangefoodfilt_2.setX(this.leftPos + 35 + guiTools$xOffset);
					button_bookmark_orange_chefsdiarychangefoodfilt_2.setY(this.topPos + 86 + guiTools$yOffset);
					button_bookmark_orange_chefsdiarychangefoodfilt_2.setWidth(guiTools$visibleWidth);
					button_bookmark_orange_chefsdiarychangefoodfilt_2.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_orange.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= button_bookmark_orange_chefsdiarychangefoodfilt_2.getX() && mouseY >= button_bookmark_orange_chefsdiarychangefoodfilt_2.getY()
							&& mouseX < button_bookmark_orange_chefsdiarychangefoodfilt_2.getX() + button_bookmark_orange_chefsdiarychangefoodfilt_2.getWidth()
							&& mouseY < button_bookmark_orange_chefsdiarychangefoodfilt_2.getY() + button_bookmark_orange_chefsdiarychangefoodfilt_2.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + 35 + guiTools$xOffset, this.topPos + 86 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 21, 21);
					}
				}
			}
			guiTools$advancedImage21 : {
				if (button_bookmark_blood_chefsdiarychangefoodfilt_2.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 21;
					int guiTools$visibleHeight = 21;
					button_bookmark_blood_chefsdiarychangefoodfilt_2.setX(this.leftPos + 58 + guiTools$xOffset);
					button_bookmark_blood_chefsdiarychangefoodfilt_2.setY(this.topPos + 86 + guiTools$yOffset);
					button_bookmark_blood_chefsdiarychangefoodfilt_2.setWidth(guiTools$visibleWidth);
					button_bookmark_blood_chefsdiarychangefoodfilt_2.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_blood.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= button_bookmark_blood_chefsdiarychangefoodfilt_2.getX() && mouseY >= button_bookmark_blood_chefsdiarychangefoodfilt_2.getY()
							&& mouseX < button_bookmark_blood_chefsdiarychangefoodfilt_2.getX() + button_bookmark_blood_chefsdiarychangefoodfilt_2.getWidth()
							&& mouseY < button_bookmark_blood_chefsdiarychangefoodfilt_2.getY() + button_bookmark_blood_chefsdiarychangefoodfilt_2.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + 58 + guiTools$xOffset, this.topPos + 86 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 21, 21);
					}
				}
			}
			guiTools$advancedImage22 : {
				if (button_bookmark_white_chefsdiarychangefoodfilt_2.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 21;
					int guiTools$visibleHeight = 21;
					button_bookmark_white_chefsdiarychangefoodfilt_2.setX(this.leftPos + 81 + guiTools$xOffset);
					button_bookmark_white_chefsdiarychangefoodfilt_2.setY(this.topPos + 86 + guiTools$yOffset);
					button_bookmark_white_chefsdiarychangefoodfilt_2.setWidth(guiTools$visibleWidth);
					button_bookmark_white_chefsdiarychangefoodfilt_2.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_white.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= button_bookmark_white_chefsdiarychangefoodfilt_2.getX() && mouseY >= button_bookmark_white_chefsdiarychangefoodfilt_2.getY()
							&& mouseX < button_bookmark_white_chefsdiarychangefoodfilt_2.getX() + button_bookmark_white_chefsdiarychangefoodfilt_2.getWidth()
							&& mouseY < button_bookmark_white_chefsdiarychangefoodfilt_2.getY() + button_bookmark_white_chefsdiarychangefoodfilt_2.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + 81 + guiTools$xOffset, this.topPos + 86 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 21, 21);
					}
				}
			}
			guiTools$advancedImage23 : {
				if (net.mcreator.omnichef.procedures.ShowUnselectedDiaryFoodFilterProcedure.execute(entity, 0.0)) {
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
			guiTools$advancedImage24 : {
				if (net.mcreator.omnichef.procedures.ShowUnselectedDiaryFoodFilterProcedure.execute(entity, 1.0)) {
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
			guiTools$advancedImage25 : {
				if (net.mcreator.omnichef.procedures.ShowUnselectedDiaryFoodFilterProcedure.execute(entity, 2.0)) {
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
			guiTools$advancedImage26 : {
				if (net.mcreator.omnichef.procedures.ShowUnselectedDiaryFoodFilterProcedure.execute(entity, 3.0)) {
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
			guiTools$advancedImage27 : {
				if (image_bookmark_tier_0.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 13;
					int guiTools$visibleHeight = 11;
					image_bookmark_tier_0.setX(this.leftPos + -167 + guiTools$xOffset);
					image_bookmark_tier_0.setY(this.topPos + -40 + guiTools$yOffset);
					image_bookmark_tier_0.setWidth(guiTools$visibleWidth);
					image_bookmark_tier_0.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= image_bookmark_tier_0.getX() && mouseY >= image_bookmark_tier_0.getY() && mouseX < image_bookmark_tier_0.getX() + image_bookmark_tier_0.getWidth()
							&& mouseY < image_bookmark_tier_0.getY() + image_bookmark_tier_0.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + -167 + guiTools$xOffset, this.topPos + -40 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 13, 11);
					}
					String guiTools$buttonText = "0";
					if (!guiTools$buttonText.isEmpty()) {
						guiGraphics.pose().pushPose();
						try {
							guiGraphics.pose().translate(this.leftPos + -167 + guiTools$xOffset + guiTools$visibleWidth / 2.0, this.topPos + -40 + guiTools$yOffset + guiTools$visibleHeight / 2.0, 0);
							guiGraphics.pose().scale(1.0f, 1.0f, 1.0f);
							guiGraphics.drawString(net.minecraft.client.Minecraft.getInstance().font, guiTools$buttonText, -net.minecraft.client.Minecraft.getInstance().font.width(guiTools$buttonText) / 2,
									-net.minecraft.client.Minecraft.getInstance().font.lineHeight / 2, -1, false);
						} finally {
							guiGraphics.pose().popPose();
						}
					}
				}
			}
			guiTools$advancedImage28 : {
				if (image_bookmark_tier_1.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 13;
					int guiTools$visibleHeight = 11;
					image_bookmark_tier_1.setX(this.leftPos + -167 + guiTools$xOffset);
					image_bookmark_tier_1.setY(this.topPos + -29 + guiTools$yOffset);
					image_bookmark_tier_1.setWidth(guiTools$visibleWidth);
					image_bookmark_tier_1.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= image_bookmark_tier_1.getX() && mouseY >= image_bookmark_tier_1.getY() && mouseX < image_bookmark_tier_1.getX() + image_bookmark_tier_1.getWidth()
							&& mouseY < image_bookmark_tier_1.getY() + image_bookmark_tier_1.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + -167 + guiTools$xOffset, this.topPos + -29 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 13, 11);
					}
					String guiTools$buttonText = "1";
					if (!guiTools$buttonText.isEmpty()) {
						guiGraphics.pose().pushPose();
						try {
							guiGraphics.pose().translate(this.leftPos + -167 + guiTools$xOffset + guiTools$visibleWidth / 2.0, this.topPos + -29 + guiTools$yOffset + guiTools$visibleHeight / 2.0, 0);
							guiGraphics.pose().scale(1.0f, 1.0f, 1.0f);
							guiGraphics.drawString(net.minecraft.client.Minecraft.getInstance().font, guiTools$buttonText, -net.minecraft.client.Minecraft.getInstance().font.width(guiTools$buttonText) / 2,
									-net.minecraft.client.Minecraft.getInstance().font.lineHeight / 2, -1, false);
						} finally {
							guiGraphics.pose().popPose();
						}
					}
				}
			}
			guiTools$advancedImage29 : {
				if (image_bookmark_tier_2.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 13;
					int guiTools$visibleHeight = 11;
					image_bookmark_tier_2.setX(this.leftPos + -167 + guiTools$xOffset);
					image_bookmark_tier_2.setY(this.topPos + -18 + guiTools$yOffset);
					image_bookmark_tier_2.setWidth(guiTools$visibleWidth);
					image_bookmark_tier_2.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= image_bookmark_tier_2.getX() && mouseY >= image_bookmark_tier_2.getY() && mouseX < image_bookmark_tier_2.getX() + image_bookmark_tier_2.getWidth()
							&& mouseY < image_bookmark_tier_2.getY() + image_bookmark_tier_2.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + -167 + guiTools$xOffset, this.topPos + -18 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 13, 11);
					}
					String guiTools$buttonText = "2";
					if (!guiTools$buttonText.isEmpty()) {
						guiGraphics.pose().pushPose();
						try {
							guiGraphics.pose().translate(this.leftPos + -167 + guiTools$xOffset + guiTools$visibleWidth / 2.0, this.topPos + -18 + guiTools$yOffset + guiTools$visibleHeight / 2.0, 0);
							guiGraphics.pose().scale(1.0f, 1.0f, 1.0f);
							guiGraphics.drawString(net.minecraft.client.Minecraft.getInstance().font, guiTools$buttonText, -net.minecraft.client.Minecraft.getInstance().font.width(guiTools$buttonText) / 2,
									-net.minecraft.client.Minecraft.getInstance().font.lineHeight / 2, -1, false);
						} finally {
							guiGraphics.pose().popPose();
						}
					}
				}
			}
			guiTools$advancedImage30 : {
				if (image_bookmark_tier_3.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 13;
					int guiTools$visibleHeight = 11;
					image_bookmark_tier_3.setX(this.leftPos + -167 + guiTools$xOffset);
					image_bookmark_tier_3.setY(this.topPos + -7 + guiTools$yOffset);
					image_bookmark_tier_3.setWidth(guiTools$visibleWidth);
					image_bookmark_tier_3.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= image_bookmark_tier_3.getX() && mouseY >= image_bookmark_tier_3.getY() && mouseX < image_bookmark_tier_3.getX() + image_bookmark_tier_3.getWidth()
							&& mouseY < image_bookmark_tier_3.getY() + image_bookmark_tier_3.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + -167 + guiTools$xOffset, this.topPos + -7 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 13, 11);
					}
					String guiTools$buttonText = "3";
					if (!guiTools$buttonText.isEmpty()) {
						guiGraphics.pose().pushPose();
						try {
							guiGraphics.pose().translate(this.leftPos + -167 + guiTools$xOffset + guiTools$visibleWidth / 2.0, this.topPos + -7 + guiTools$yOffset + guiTools$visibleHeight / 2.0, 0);
							guiGraphics.pose().scale(1.0f, 1.0f, 1.0f);
							guiGraphics.drawString(net.minecraft.client.Minecraft.getInstance().font, guiTools$buttonText, -net.minecraft.client.Minecraft.getInstance().font.width(guiTools$buttonText) / 2,
									-net.minecraft.client.Minecraft.getInstance().font.lineHeight / 2, -1, false);
						} finally {
							guiGraphics.pose().popPose();
						}
					}
				}
			}
			guiTools$advancedImage31 : {
				if (image_bookmark_tier_4.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 13;
					int guiTools$visibleHeight = 11;
					image_bookmark_tier_4.setX(this.leftPos + -167 + guiTools$xOffset);
					image_bookmark_tier_4.setY(this.topPos + 4 + guiTools$yOffset);
					image_bookmark_tier_4.setWidth(guiTools$visibleWidth);
					image_bookmark_tier_4.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= image_bookmark_tier_4.getX() && mouseY >= image_bookmark_tier_4.getY() && mouseX < image_bookmark_tier_4.getX() + image_bookmark_tier_4.getWidth()
							&& mouseY < image_bookmark_tier_4.getY() + image_bookmark_tier_4.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + -167 + guiTools$xOffset, this.topPos + 4 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 13, 11);
					}
					String guiTools$buttonText = "4";
					if (!guiTools$buttonText.isEmpty()) {
						guiGraphics.pose().pushPose();
						try {
							guiGraphics.pose().translate(this.leftPos + -167 + guiTools$xOffset + guiTools$visibleWidth / 2.0, this.topPos + 4 + guiTools$yOffset + guiTools$visibleHeight / 2.0, 0);
							guiGraphics.pose().scale(1.0f, 1.0f, 1.0f);
							guiGraphics.drawString(net.minecraft.client.Minecraft.getInstance().font, guiTools$buttonText, -net.minecraft.client.Minecraft.getInstance().font.width(guiTools$buttonText) / 2,
									-net.minecraft.client.Minecraft.getInstance().font.lineHeight / 2, -1, false);
						} finally {
							guiGraphics.pose().popPose();
						}
					}
				}
			}
			guiTools$advancedImage32 : {
				if (image_bookmark_tier_5.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 13;
					int guiTools$visibleHeight = 11;
					image_bookmark_tier_5.setX(this.leftPos + -167 + guiTools$xOffset);
					image_bookmark_tier_5.setY(this.topPos + 15 + guiTools$yOffset);
					image_bookmark_tier_5.setWidth(guiTools$visibleWidth);
					image_bookmark_tier_5.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= image_bookmark_tier_5.getX() && mouseY >= image_bookmark_tier_5.getY() && mouseX < image_bookmark_tier_5.getX() + image_bookmark_tier_5.getWidth()
							&& mouseY < image_bookmark_tier_5.getY() + image_bookmark_tier_5.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + -167 + guiTools$xOffset, this.topPos + 15 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 13, 11);
					}
					String guiTools$buttonText = "5";
					if (!guiTools$buttonText.isEmpty()) {
						guiGraphics.pose().pushPose();
						try {
							guiGraphics.pose().translate(this.leftPos + -167 + guiTools$xOffset + guiTools$visibleWidth / 2.0, this.topPos + 15 + guiTools$yOffset + guiTools$visibleHeight / 2.0, 0);
							guiGraphics.pose().scale(1.0f, 1.0f, 1.0f);
							guiGraphics.drawString(net.minecraft.client.Minecraft.getInstance().font, guiTools$buttonText, -net.minecraft.client.Minecraft.getInstance().font.width(guiTools$buttonText) / 2,
									-net.minecraft.client.Minecraft.getInstance().font.lineHeight / 2, -1, false);
						} finally {
							guiGraphics.pose().popPose();
						}
					}
				}
			}
			guiTools$advancedImage33 : {
				if (image_bookmark_tier_6.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 13;
					int guiTools$visibleHeight = 11;
					image_bookmark_tier_6.setX(this.leftPos + -167 + guiTools$xOffset);
					image_bookmark_tier_6.setY(this.topPos + 26 + guiTools$yOffset);
					image_bookmark_tier_6.setWidth(guiTools$visibleWidth);
					image_bookmark_tier_6.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= image_bookmark_tier_6.getX() && mouseY >= image_bookmark_tier_6.getY() && mouseX < image_bookmark_tier_6.getX() + image_bookmark_tier_6.getWidth()
							&& mouseY < image_bookmark_tier_6.getY() + image_bookmark_tier_6.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + -167 + guiTools$xOffset, this.topPos + 26 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 13, 11);
					}
					String guiTools$buttonText = "6";
					if (!guiTools$buttonText.isEmpty()) {
						guiGraphics.pose().pushPose();
						try {
							guiGraphics.pose().translate(this.leftPos + -167 + guiTools$xOffset + guiTools$visibleWidth / 2.0, this.topPos + 26 + guiTools$yOffset + guiTools$visibleHeight / 2.0, 0);
							guiGraphics.pose().scale(1.0f, 1.0f, 1.0f);
							guiGraphics.drawString(net.minecraft.client.Minecraft.getInstance().font, guiTools$buttonText, -net.minecraft.client.Minecraft.getInstance().font.width(guiTools$buttonText) / 2,
									-net.minecraft.client.Minecraft.getInstance().font.lineHeight / 2, -1, false);
						} finally {
							guiGraphics.pose().popPose();
						}
					}
				}
			}
			guiTools$advancedImage34 : {
				if (image_bookmark_tier_7.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 13;
					int guiTools$visibleHeight = 11;
					image_bookmark_tier_7.setX(this.leftPos + -167 + guiTools$xOffset);
					image_bookmark_tier_7.setY(this.topPos + 37 + guiTools$yOffset);
					image_bookmark_tier_7.setWidth(guiTools$visibleWidth);
					image_bookmark_tier_7.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= image_bookmark_tier_7.getX() && mouseY >= image_bookmark_tier_7.getY() && mouseX < image_bookmark_tier_7.getX() + image_bookmark_tier_7.getWidth()
							&& mouseY < image_bookmark_tier_7.getY() + image_bookmark_tier_7.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + -167 + guiTools$xOffset, this.topPos + 37 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 13, 11);
					}
					String guiTools$buttonText = "7";
					if (!guiTools$buttonText.isEmpty()) {
						guiGraphics.pose().pushPose();
						try {
							guiGraphics.pose().translate(this.leftPos + -167 + guiTools$xOffset + guiTools$visibleWidth / 2.0, this.topPos + 37 + guiTools$yOffset + guiTools$visibleHeight / 2.0, 0);
							guiGraphics.pose().scale(1.0f, 1.0f, 1.0f);
							guiGraphics.drawString(net.minecraft.client.Minecraft.getInstance().font, guiTools$buttonText, -net.minecraft.client.Minecraft.getInstance().font.width(guiTools$buttonText) / 2,
									-net.minecraft.client.Minecraft.getInstance().font.lineHeight / 2, -1, false);
						} finally {
							guiGraphics.pose().popPose();
						}
					}
				}
			}
			guiTools$advancedImage35 : {
				if (image_bookmark_tier_8.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 13;
					int guiTools$visibleHeight = 11;
					image_bookmark_tier_8.setX(this.leftPos + -167 + guiTools$xOffset);
					image_bookmark_tier_8.setY(this.topPos + 48 + guiTools$yOffset);
					image_bookmark_tier_8.setWidth(guiTools$visibleWidth);
					image_bookmark_tier_8.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= image_bookmark_tier_8.getX() && mouseY >= image_bookmark_tier_8.getY() && mouseX < image_bookmark_tier_8.getX() + image_bookmark_tier_8.getWidth()
							&& mouseY < image_bookmark_tier_8.getY() + image_bookmark_tier_8.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + -167 + guiTools$xOffset, this.topPos + 48 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 13, 11);
					}
					String guiTools$buttonText = "8";
					if (!guiTools$buttonText.isEmpty()) {
						guiGraphics.pose().pushPose();
						try {
							guiGraphics.pose().translate(this.leftPos + -167 + guiTools$xOffset + guiTools$visibleWidth / 2.0, this.topPos + 48 + guiTools$yOffset + guiTools$visibleHeight / 2.0, 0);
							guiGraphics.pose().scale(1.0f, 1.0f, 1.0f);
							guiGraphics.drawString(net.minecraft.client.Minecraft.getInstance().font, guiTools$buttonText, -net.minecraft.client.Minecraft.getInstance().font.width(guiTools$buttonText) / 2,
									-net.minecraft.client.Minecraft.getInstance().font.lineHeight / 2, -1, false);
						} finally {
							guiGraphics.pose().popPose();
						}
					}
				}
			}
			guiTools$advancedImage36 : {
				if (image_bookmark_tier_9.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 13;
					int guiTools$visibleHeight = 11;
					image_bookmark_tier_9.setX(this.leftPos + -167 + guiTools$xOffset);
					image_bookmark_tier_9.setY(this.topPos + 59 + guiTools$yOffset);
					image_bookmark_tier_9.setWidth(guiTools$visibleWidth);
					image_bookmark_tier_9.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= image_bookmark_tier_9.getX() && mouseY >= image_bookmark_tier_9.getY() && mouseX < image_bookmark_tier_9.getX() + image_bookmark_tier_9.getWidth()
							&& mouseY < image_bookmark_tier_9.getY() + image_bookmark_tier_9.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + -167 + guiTools$xOffset, this.topPos + 59 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 13, 11);
					}
					String guiTools$buttonText = "9";
					if (!guiTools$buttonText.isEmpty()) {
						guiGraphics.pose().pushPose();
						try {
							guiGraphics.pose().translate(this.leftPos + -167 + guiTools$xOffset + guiTools$visibleWidth / 2.0, this.topPos + 59 + guiTools$yOffset + guiTools$visibleHeight / 2.0, 0);
							guiGraphics.pose().scale(1.0f, 1.0f, 1.0f);
							guiGraphics.drawString(net.minecraft.client.Minecraft.getInstance().font, guiTools$buttonText, -net.minecraft.client.Minecraft.getInstance().font.width(guiTools$buttonText) / 2,
									-net.minecraft.client.Minecraft.getInstance().font.lineHeight / 2, -1, false);
						} finally {
							guiGraphics.pose().popPose();
						}
					}
				}
			}
			guiTools$advancedImage37 : {
				if (button_bookmark_cyan_chefsdiaryswitchfoodgrou.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 35;
					int guiTools$visibleHeight = 26;
					button_bookmark_cyan_chefsdiaryswitchfoodgrou.setX(this.leftPos + -189 + guiTools$xOffset);
					button_bookmark_cyan_chefsdiaryswitchfoodgrou.setY(this.topPos + -101 + guiTools$yOffset);
					button_bookmark_cyan_chefsdiaryswitchfoodgrou.setWidth(guiTools$visibleWidth);
					button_bookmark_cyan_chefsdiaryswitchfoodgrou.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_cyan.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= button_bookmark_cyan_chefsdiaryswitchfoodgrou.getX() && mouseY >= button_bookmark_cyan_chefsdiaryswitchfoodgrou.getY()
							&& mouseX < button_bookmark_cyan_chefsdiaryswitchfoodgrou.getX() + button_bookmark_cyan_chefsdiaryswitchfoodgrou.getWidth()
							&& mouseY < button_bookmark_cyan_chefsdiaryswitchfoodgrou.getY() + button_bookmark_cyan_chefsdiaryswitchfoodgrou.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + -189 + guiTools$xOffset, this.topPos + -101 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 35, 26);
					}
				}
			}
			guiTools$advancedImage38 : {
				if (button_bookmark_cyan_chefsdiaryswitchfoodgrou_2.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 47;
					int guiTools$visibleHeight = 26;
					button_bookmark_cyan_chefsdiaryswitchfoodgrou_2.setX(this.leftPos + -201 + guiTools$xOffset);
					button_bookmark_cyan_chefsdiaryswitchfoodgrou_2.setY(this.topPos + -101 + guiTools$yOffset);
					button_bookmark_cyan_chefsdiaryswitchfoodgrou_2.setWidth(guiTools$visibleWidth);
					button_bookmark_cyan_chefsdiaryswitchfoodgrou_2.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_cyan.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= button_bookmark_cyan_chefsdiaryswitchfoodgrou_2.getX() && mouseY >= button_bookmark_cyan_chefsdiaryswitchfoodgrou_2.getY()
							&& mouseX < button_bookmark_cyan_chefsdiaryswitchfoodgrou_2.getX() + button_bookmark_cyan_chefsdiaryswitchfoodgrou_2.getWidth()
							&& mouseY < button_bookmark_cyan_chefsdiaryswitchfoodgrou_2.getY() + button_bookmark_cyan_chefsdiaryswitchfoodgrou_2.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$advancedNineSlice(guiGraphics, guiTools$drawTexture, this.leftPos + -201 + guiTools$xOffset, this.topPos + -101 + guiTools$yOffset, guiTools$visibleWidth, guiTools$visibleHeight, 35, 26, 7, 28, 3, 23);
					}
				}
			}
			guiTools$advancedImage39 : {
				if (button_bookmark_purple_chefsdiaryswitchfoodgrou.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 35;
					int guiTools$visibleHeight = 26;
					button_bookmark_purple_chefsdiaryswitchfoodgrou.setX(this.leftPos + -189 + guiTools$xOffset);
					button_bookmark_purple_chefsdiaryswitchfoodgrou.setY(this.topPos + -72 + guiTools$yOffset);
					button_bookmark_purple_chefsdiaryswitchfoodgrou.setWidth(guiTools$visibleWidth);
					button_bookmark_purple_chefsdiaryswitchfoodgrou.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_purple.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= button_bookmark_purple_chefsdiaryswitchfoodgrou.getX() && mouseY >= button_bookmark_purple_chefsdiaryswitchfoodgrou.getY()
							&& mouseX < button_bookmark_purple_chefsdiaryswitchfoodgrou.getX() + button_bookmark_purple_chefsdiaryswitchfoodgrou.getWidth()
							&& mouseY < button_bookmark_purple_chefsdiaryswitchfoodgrou.getY() + button_bookmark_purple_chefsdiaryswitchfoodgrou.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + -189 + guiTools$xOffset, this.topPos + -72 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 35, 26);
					}
				}
			}
			guiTools$advancedImage40 : {
				if (button_bookmark_purple_chefsdiaryswitchfoodgrou_2.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 47;
					int guiTools$visibleHeight = 26;
					button_bookmark_purple_chefsdiaryswitchfoodgrou_2.setX(this.leftPos + -201 + guiTools$xOffset);
					button_bookmark_purple_chefsdiaryswitchfoodgrou_2.setY(this.topPos + -72 + guiTools$yOffset);
					button_bookmark_purple_chefsdiaryswitchfoodgrou_2.setWidth(guiTools$visibleWidth);
					button_bookmark_purple_chefsdiaryswitchfoodgrou_2.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_purple.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= button_bookmark_purple_chefsdiaryswitchfoodgrou_2.getX() && mouseY >= button_bookmark_purple_chefsdiaryswitchfoodgrou_2.getY()
							&& mouseX < button_bookmark_purple_chefsdiaryswitchfoodgrou_2.getX() + button_bookmark_purple_chefsdiaryswitchfoodgrou_2.getWidth()
							&& mouseY < button_bookmark_purple_chefsdiaryswitchfoodgrou_2.getY() + button_bookmark_purple_chefsdiaryswitchfoodgrou_2.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$advancedNineSlice(guiGraphics, guiTools$drawTexture, this.leftPos + -201 + guiTools$xOffset, this.topPos + -72 + guiTools$yOffset, guiTools$visibleWidth, guiTools$visibleHeight, 35, 26, 7, 28, 3, 23);
					}
				}
			}
			guiTools$advancedImage41 : {
				if (net.mcreator.omnichef.procedures.ShowSelectedDiaryFoodGroupProcedure.execute(entity, "ingredients")) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 16;
					int guiTools$visibleHeight = 16;
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/flour.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + -188 + guiTools$xOffset, this.topPos + -96 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 16, 16);
					}
				}
			}
			guiTools$advancedImage42 : {
				if (net.mcreator.omnichef.procedures.ShowUnselectedDiaryFoodGroupProcedure.execute(entity, "ingredients")) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 16;
					int guiTools$visibleHeight = 16;
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/flour.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + -178 + guiTools$xOffset, this.topPos + -96 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 16, 16);
					}
				}
			}
			guiTools$advancedImage43 : {
				if (net.mcreator.omnichef.procedures.ShowSelectedDiaryFoodGroupProcedure.execute(entity, "foods")) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 16;
					int guiTools$visibleHeight = 16;
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/burger_deluxe.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + -188 + guiTools$xOffset, this.topPos + -67 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 16, 16);
					}
				}
			}
			guiTools$advancedImage44 : {
				if (net.mcreator.omnichef.procedures.ShowUnselectedDiaryFoodGroupProcedure.execute(entity, "foods")) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 16;
					int guiTools$visibleHeight = 16;
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/burger_deluxe.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$alphaBlit(guiGraphics, guiTools$drawTexture, this.leftPos + -178 + guiTools$xOffset, this.topPos + -67 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 16, 16);
					}
				}
			}
			guiTools$advancedImage45 : {
				if (image_bookmark_tier_0_2.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 19;
					int guiTools$visibleHeight = 11;
					image_bookmark_tier_0_2.setX(this.leftPos + -173 + guiTools$xOffset);
					image_bookmark_tier_0_2.setY(this.topPos + -40 + guiTools$yOffset);
					image_bookmark_tier_0_2.setWidth(guiTools$visibleWidth);
					image_bookmark_tier_0_2.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= image_bookmark_tier_0_2.getX() && mouseY >= image_bookmark_tier_0_2.getY() && mouseX < image_bookmark_tier_0_2.getX() + image_bookmark_tier_0_2.getWidth()
							&& mouseY < image_bookmark_tier_0_2.getY() + image_bookmark_tier_0_2.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$advancedNineSlice(guiGraphics, guiTools$drawTexture, this.leftPos + -173 + guiTools$xOffset, this.topPos + -40 + guiTools$yOffset, guiTools$visibleWidth, guiTools$visibleHeight, 13, 11, 2, 10, 1, 10);
					}
					String guiTools$buttonText = "0";
					if (!guiTools$buttonText.isEmpty()) {
						guiGraphics.pose().pushPose();
						try {
							guiGraphics.pose().translate(this.leftPos + -173 + guiTools$xOffset + guiTools$visibleWidth / 2.0, this.topPos + -40 + guiTools$yOffset + guiTools$visibleHeight / 2.0, 0);
							guiGraphics.pose().scale(1.0f, 1.0f, 1.0f);
							guiGraphics.drawString(net.minecraft.client.Minecraft.getInstance().font, guiTools$buttonText, -net.minecraft.client.Minecraft.getInstance().font.width(guiTools$buttonText) / 2,
									-net.minecraft.client.Minecraft.getInstance().font.lineHeight / 2, -1, false);
						} finally {
							guiGraphics.pose().popPose();
						}
					}
				}
			}
			guiTools$advancedImage46 : {
				if (image_bookmark_tier_1_2.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 19;
					int guiTools$visibleHeight = 11;
					image_bookmark_tier_1_2.setX(this.leftPos + -173 + guiTools$xOffset);
					image_bookmark_tier_1_2.setY(this.topPos + -29 + guiTools$yOffset);
					image_bookmark_tier_1_2.setWidth(guiTools$visibleWidth);
					image_bookmark_tier_1_2.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= image_bookmark_tier_1_2.getX() && mouseY >= image_bookmark_tier_1_2.getY() && mouseX < image_bookmark_tier_1_2.getX() + image_bookmark_tier_1_2.getWidth()
							&& mouseY < image_bookmark_tier_1_2.getY() + image_bookmark_tier_1_2.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$advancedNineSlice(guiGraphics, guiTools$drawTexture, this.leftPos + -173 + guiTools$xOffset, this.topPos + -29 + guiTools$yOffset, guiTools$visibleWidth, guiTools$visibleHeight, 13, 11, 4, 8, 3, 7);
					}
					String guiTools$buttonText = "1";
					if (!guiTools$buttonText.isEmpty()) {
						guiGraphics.pose().pushPose();
						try {
							guiGraphics.pose().translate(this.leftPos + -173 + guiTools$xOffset + guiTools$visibleWidth / 2.0, this.topPos + -29 + guiTools$yOffset + guiTools$visibleHeight / 2.0, 0);
							guiGraphics.pose().scale(1.0f, 1.0f, 1.0f);
							guiGraphics.drawString(net.minecraft.client.Minecraft.getInstance().font, guiTools$buttonText, -net.minecraft.client.Minecraft.getInstance().font.width(guiTools$buttonText) / 2,
									-net.minecraft.client.Minecraft.getInstance().font.lineHeight / 2, -1, false);
						} finally {
							guiGraphics.pose().popPose();
						}
					}
				}
			}
			guiTools$advancedImage47 : {
				if (image_bookmark_tier_2_2.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 19;
					int guiTools$visibleHeight = 11;
					image_bookmark_tier_2_2.setX(this.leftPos + -173 + guiTools$xOffset);
					image_bookmark_tier_2_2.setY(this.topPos + -18 + guiTools$yOffset);
					image_bookmark_tier_2_2.setWidth(guiTools$visibleWidth);
					image_bookmark_tier_2_2.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= image_bookmark_tier_2_2.getX() && mouseY >= image_bookmark_tier_2_2.getY() && mouseX < image_bookmark_tier_2_2.getX() + image_bookmark_tier_2_2.getWidth()
							&& mouseY < image_bookmark_tier_2_2.getY() + image_bookmark_tier_2_2.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$advancedNineSlice(guiGraphics, guiTools$drawTexture, this.leftPos + -173 + guiTools$xOffset, this.topPos + -18 + guiTools$yOffset, guiTools$visibleWidth, guiTools$visibleHeight, 13, 11, 4, 8, 3, 7);
					}
					String guiTools$buttonText = "2";
					if (!guiTools$buttonText.isEmpty()) {
						guiGraphics.pose().pushPose();
						try {
							guiGraphics.pose().translate(this.leftPos + -173 + guiTools$xOffset + guiTools$visibleWidth / 2.0, this.topPos + -18 + guiTools$yOffset + guiTools$visibleHeight / 2.0, 0);
							guiGraphics.pose().scale(1.0f, 1.0f, 1.0f);
							guiGraphics.drawString(net.minecraft.client.Minecraft.getInstance().font, guiTools$buttonText, -net.minecraft.client.Minecraft.getInstance().font.width(guiTools$buttonText) / 2,
									-net.minecraft.client.Minecraft.getInstance().font.lineHeight / 2, -1, false);
						} finally {
							guiGraphics.pose().popPose();
						}
					}
				}
			}
			guiTools$advancedImage48 : {
				if (image_bookmark_tier_3_2.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 19;
					int guiTools$visibleHeight = 11;
					image_bookmark_tier_3_2.setX(this.leftPos + -173 + guiTools$xOffset);
					image_bookmark_tier_3_2.setY(this.topPos + -7 + guiTools$yOffset);
					image_bookmark_tier_3_2.setWidth(guiTools$visibleWidth);
					image_bookmark_tier_3_2.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= image_bookmark_tier_3_2.getX() && mouseY >= image_bookmark_tier_3_2.getY() && mouseX < image_bookmark_tier_3_2.getX() + image_bookmark_tier_3_2.getWidth()
							&& mouseY < image_bookmark_tier_3_2.getY() + image_bookmark_tier_3_2.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$advancedNineSlice(guiGraphics, guiTools$drawTexture, this.leftPos + -173 + guiTools$xOffset, this.topPos + -7 + guiTools$yOffset, guiTools$visibleWidth, guiTools$visibleHeight, 13, 11, 4, 8, 3, 7);
					}
					String guiTools$buttonText = "3";
					if (!guiTools$buttonText.isEmpty()) {
						guiGraphics.pose().pushPose();
						try {
							guiGraphics.pose().translate(this.leftPos + -173 + guiTools$xOffset + guiTools$visibleWidth / 2.0, this.topPos + -7 + guiTools$yOffset + guiTools$visibleHeight / 2.0, 0);
							guiGraphics.pose().scale(1.0f, 1.0f, 1.0f);
							guiGraphics.drawString(net.minecraft.client.Minecraft.getInstance().font, guiTools$buttonText, -net.minecraft.client.Minecraft.getInstance().font.width(guiTools$buttonText) / 2,
									-net.minecraft.client.Minecraft.getInstance().font.lineHeight / 2, -1, false);
						} finally {
							guiGraphics.pose().popPose();
						}
					}
				}
			}
			guiTools$advancedImage49 : {
				if (image_bookmark_tier_4_2.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 19;
					int guiTools$visibleHeight = 11;
					image_bookmark_tier_4_2.setX(this.leftPos + -173 + guiTools$xOffset);
					image_bookmark_tier_4_2.setY(this.topPos + 4 + guiTools$yOffset);
					image_bookmark_tier_4_2.setWidth(guiTools$visibleWidth);
					image_bookmark_tier_4_2.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= image_bookmark_tier_4_2.getX() && mouseY >= image_bookmark_tier_4_2.getY() && mouseX < image_bookmark_tier_4_2.getX() + image_bookmark_tier_4_2.getWidth()
							&& mouseY < image_bookmark_tier_4_2.getY() + image_bookmark_tier_4_2.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$advancedNineSlice(guiGraphics, guiTools$drawTexture, this.leftPos + -173 + guiTools$xOffset, this.topPos + 4 + guiTools$yOffset, guiTools$visibleWidth, guiTools$visibleHeight, 13, 11, 4, 8, 3, 7);
					}
					String guiTools$buttonText = "4";
					if (!guiTools$buttonText.isEmpty()) {
						guiGraphics.pose().pushPose();
						try {
							guiGraphics.pose().translate(this.leftPos + -173 + guiTools$xOffset + guiTools$visibleWidth / 2.0, this.topPos + 4 + guiTools$yOffset + guiTools$visibleHeight / 2.0, 0);
							guiGraphics.pose().scale(1.0f, 1.0f, 1.0f);
							guiGraphics.drawString(net.minecraft.client.Minecraft.getInstance().font, guiTools$buttonText, -net.minecraft.client.Minecraft.getInstance().font.width(guiTools$buttonText) / 2,
									-net.minecraft.client.Minecraft.getInstance().font.lineHeight / 2, -1, false);
						} finally {
							guiGraphics.pose().popPose();
						}
					}
				}
			}
			guiTools$advancedImage50 : {
				if (image_bookmark_tier_5_2.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 19;
					int guiTools$visibleHeight = 11;
					image_bookmark_tier_5_2.setX(this.leftPos + -173 + guiTools$xOffset);
					image_bookmark_tier_5_2.setY(this.topPos + 15 + guiTools$yOffset);
					image_bookmark_tier_5_2.setWidth(guiTools$visibleWidth);
					image_bookmark_tier_5_2.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= image_bookmark_tier_5_2.getX() && mouseY >= image_bookmark_tier_5_2.getY() && mouseX < image_bookmark_tier_5_2.getX() + image_bookmark_tier_5_2.getWidth()
							&& mouseY < image_bookmark_tier_5_2.getY() + image_bookmark_tier_5_2.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$advancedNineSlice(guiGraphics, guiTools$drawTexture, this.leftPos + -173 + guiTools$xOffset, this.topPos + 15 + guiTools$yOffset, guiTools$visibleWidth, guiTools$visibleHeight, 13, 11, 4, 8, 3, 7);
					}
					String guiTools$buttonText = "5";
					if (!guiTools$buttonText.isEmpty()) {
						guiGraphics.pose().pushPose();
						try {
							guiGraphics.pose().translate(this.leftPos + -173 + guiTools$xOffset + guiTools$visibleWidth / 2.0, this.topPos + 15 + guiTools$yOffset + guiTools$visibleHeight / 2.0, 0);
							guiGraphics.pose().scale(1.0f, 1.0f, 1.0f);
							guiGraphics.drawString(net.minecraft.client.Minecraft.getInstance().font, guiTools$buttonText, -net.minecraft.client.Minecraft.getInstance().font.width(guiTools$buttonText) / 2,
									-net.minecraft.client.Minecraft.getInstance().font.lineHeight / 2, -1, false);
						} finally {
							guiGraphics.pose().popPose();
						}
					}
				}
			}
			guiTools$advancedImage51 : {
				if (image_bookmark_tier_6_2.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 19;
					int guiTools$visibleHeight = 11;
					image_bookmark_tier_6_2.setX(this.leftPos + -173 + guiTools$xOffset);
					image_bookmark_tier_6_2.setY(this.topPos + 26 + guiTools$yOffset);
					image_bookmark_tier_6_2.setWidth(guiTools$visibleWidth);
					image_bookmark_tier_6_2.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= image_bookmark_tier_6_2.getX() && mouseY >= image_bookmark_tier_6_2.getY() && mouseX < image_bookmark_tier_6_2.getX() + image_bookmark_tier_6_2.getWidth()
							&& mouseY < image_bookmark_tier_6_2.getY() + image_bookmark_tier_6_2.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$advancedNineSlice(guiGraphics, guiTools$drawTexture, this.leftPos + -173 + guiTools$xOffset, this.topPos + 26 + guiTools$yOffset, guiTools$visibleWidth, guiTools$visibleHeight, 13, 11, 4, 8, 3, 7);
					}
					String guiTools$buttonText = "6";
					if (!guiTools$buttonText.isEmpty()) {
						guiGraphics.pose().pushPose();
						try {
							guiGraphics.pose().translate(this.leftPos + -173 + guiTools$xOffset + guiTools$visibleWidth / 2.0, this.topPos + 26 + guiTools$yOffset + guiTools$visibleHeight / 2.0, 0);
							guiGraphics.pose().scale(1.0f, 1.0f, 1.0f);
							guiGraphics.drawString(net.minecraft.client.Minecraft.getInstance().font, guiTools$buttonText, -net.minecraft.client.Minecraft.getInstance().font.width(guiTools$buttonText) / 2,
									-net.minecraft.client.Minecraft.getInstance().font.lineHeight / 2, -1, false);
						} finally {
							guiGraphics.pose().popPose();
						}
					}
				}
			}
			guiTools$advancedImage52 : {
				if (image_bookmark_tier_7_2.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 19;
					int guiTools$visibleHeight = 11;
					image_bookmark_tier_7_2.setX(this.leftPos + -173 + guiTools$xOffset);
					image_bookmark_tier_7_2.setY(this.topPos + 37 + guiTools$yOffset);
					image_bookmark_tier_7_2.setWidth(guiTools$visibleWidth);
					image_bookmark_tier_7_2.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= image_bookmark_tier_7_2.getX() && mouseY >= image_bookmark_tier_7_2.getY() && mouseX < image_bookmark_tier_7_2.getX() + image_bookmark_tier_7_2.getWidth()
							&& mouseY < image_bookmark_tier_7_2.getY() + image_bookmark_tier_7_2.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$advancedNineSlice(guiGraphics, guiTools$drawTexture, this.leftPos + -173 + guiTools$xOffset, this.topPos + 37 + guiTools$yOffset, guiTools$visibleWidth, guiTools$visibleHeight, 13, 11, 4, 8, 3, 7);
					}
					String guiTools$buttonText = "7";
					if (!guiTools$buttonText.isEmpty()) {
						guiGraphics.pose().pushPose();
						try {
							guiGraphics.pose().translate(this.leftPos + -173 + guiTools$xOffset + guiTools$visibleWidth / 2.0, this.topPos + 37 + guiTools$yOffset + guiTools$visibleHeight / 2.0, 0);
							guiGraphics.pose().scale(1.0f, 1.0f, 1.0f);
							guiGraphics.drawString(net.minecraft.client.Minecraft.getInstance().font, guiTools$buttonText, -net.minecraft.client.Minecraft.getInstance().font.width(guiTools$buttonText) / 2,
									-net.minecraft.client.Minecraft.getInstance().font.lineHeight / 2, -1, false);
						} finally {
							guiGraphics.pose().popPose();
						}
					}
				}
			}
			guiTools$advancedImage53 : {
				if (image_bookmark_tier_8_2.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 19;
					int guiTools$visibleHeight = 11;
					image_bookmark_tier_8_2.setX(this.leftPos + -173 + guiTools$xOffset);
					image_bookmark_tier_8_2.setY(this.topPos + 48 + guiTools$yOffset);
					image_bookmark_tier_8_2.setWidth(guiTools$visibleWidth);
					image_bookmark_tier_8_2.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= image_bookmark_tier_8_2.getX() && mouseY >= image_bookmark_tier_8_2.getY() && mouseX < image_bookmark_tier_8_2.getX() + image_bookmark_tier_8_2.getWidth()
							&& mouseY < image_bookmark_tier_8_2.getY() + image_bookmark_tier_8_2.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$advancedNineSlice(guiGraphics, guiTools$drawTexture, this.leftPos + -173 + guiTools$xOffset, this.topPos + 48 + guiTools$yOffset, guiTools$visibleWidth, guiTools$visibleHeight, 13, 11, 4, 8, 3, 7);
					}
					String guiTools$buttonText = "8";
					if (!guiTools$buttonText.isEmpty()) {
						guiGraphics.pose().pushPose();
						try {
							guiGraphics.pose().translate(this.leftPos + -173 + guiTools$xOffset + guiTools$visibleWidth / 2.0, this.topPos + 48 + guiTools$yOffset + guiTools$visibleHeight / 2.0, 0);
							guiGraphics.pose().scale(1.0f, 1.0f, 1.0f);
							guiGraphics.drawString(net.minecraft.client.Minecraft.getInstance().font, guiTools$buttonText, -net.minecraft.client.Minecraft.getInstance().font.width(guiTools$buttonText) / 2,
									-net.minecraft.client.Minecraft.getInstance().font.lineHeight / 2, -1, false);
						} finally {
							guiGraphics.pose().popPose();
						}
					}
				}
			}
			guiTools$advancedImage54 : {
				if (image_bookmark_tier_9_2.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 19;
					int guiTools$visibleHeight = 11;
					image_bookmark_tier_9_2.setX(this.leftPos + -173 + guiTools$xOffset);
					image_bookmark_tier_9_2.setY(this.topPos + 59 + guiTools$yOffset);
					image_bookmark_tier_9_2.setWidth(guiTools$visibleWidth);
					image_bookmark_tier_9_2.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= image_bookmark_tier_9_2.getX() && mouseY >= image_bookmark_tier_9_2.getY() && mouseX < image_bookmark_tier_9_2.getX() + image_bookmark_tier_9_2.getWidth()
							&& mouseY < image_bookmark_tier_9_2.getY() + image_bookmark_tier_9_2.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$advancedNineSlice(guiGraphics, guiTools$drawTexture, this.leftPos + -173 + guiTools$xOffset, this.topPos + 59 + guiTools$yOffset, guiTools$visibleWidth, guiTools$visibleHeight, 13, 11, 4, 8, 3, 7);
					}
					String guiTools$buttonText = "9";
					if (!guiTools$buttonText.isEmpty()) {
						guiGraphics.pose().pushPose();
						try {
							guiGraphics.pose().translate(this.leftPos + -173 + guiTools$xOffset + guiTools$visibleWidth / 2.0, this.topPos + 59 + guiTools$yOffset + guiTools$visibleHeight / 2.0, 0);
							guiGraphics.pose().scale(1.0f, 1.0f, 1.0f);
							guiGraphics.drawString(net.minecraft.client.Minecraft.getInstance().font, guiTools$buttonText, -net.minecraft.client.Minecraft.getInstance().font.width(guiTools$buttonText) / 2,
									-net.minecraft.client.Minecraft.getInstance().font.lineHeight / 2, -1, false);
						} finally {
							guiGraphics.pose().popPose();
						}
					}
				}
			}
			guiTools$advancedImage55 : {
				if (button_bookmark_magenta_chefsdiarychangefoodfilt.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 21;
					int guiTools$visibleHeight = 29;
					button_bookmark_magenta_chefsdiarychangefoodfilt.setX(this.leftPos + 12 + guiTools$xOffset);
					button_bookmark_magenta_chefsdiarychangefoodfilt.setY(this.topPos + 86 + guiTools$yOffset);
					button_bookmark_magenta_chefsdiarychangefoodfilt.setWidth(guiTools$visibleWidth);
					button_bookmark_magenta_chefsdiarychangefoodfilt.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_magenta.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= button_bookmark_magenta_chefsdiarychangefoodfilt.getX() && mouseY >= button_bookmark_magenta_chefsdiarychangefoodfilt.getY()
							&& mouseX < button_bookmark_magenta_chefsdiarychangefoodfilt.getX() + button_bookmark_magenta_chefsdiarychangefoodfilt.getWidth()
							&& mouseY < button_bookmark_magenta_chefsdiarychangefoodfilt.getY() + button_bookmark_magenta_chefsdiarychangefoodfilt.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$advancedNineSlice(guiGraphics, guiTools$drawTexture, this.leftPos + 12 + guiTools$xOffset, this.topPos + 86 + guiTools$yOffset, guiTools$visibleWidth, guiTools$visibleHeight, 21, 21, 3, 19, 3, 15);
					}
				}
			}
			guiTools$advancedImage56 : {
				if (button_bookmark_orange_chefsdiarychangefoodfilt.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 21;
					int guiTools$visibleHeight = 29;
					button_bookmark_orange_chefsdiarychangefoodfilt.setX(this.leftPos + 35 + guiTools$xOffset);
					button_bookmark_orange_chefsdiarychangefoodfilt.setY(this.topPos + 86 + guiTools$yOffset);
					button_bookmark_orange_chefsdiarychangefoodfilt.setWidth(guiTools$visibleWidth);
					button_bookmark_orange_chefsdiarychangefoodfilt.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_orange.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= button_bookmark_orange_chefsdiarychangefoodfilt.getX() && mouseY >= button_bookmark_orange_chefsdiarychangefoodfilt.getY()
							&& mouseX < button_bookmark_orange_chefsdiarychangefoodfilt.getX() + button_bookmark_orange_chefsdiarychangefoodfilt.getWidth()
							&& mouseY < button_bookmark_orange_chefsdiarychangefoodfilt.getY() + button_bookmark_orange_chefsdiarychangefoodfilt.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$advancedNineSlice(guiGraphics, guiTools$drawTexture, this.leftPos + 35 + guiTools$xOffset, this.topPos + 86 + guiTools$yOffset, guiTools$visibleWidth, guiTools$visibleHeight, 21, 21, 3, 19, 3, 15);
					}
				}
			}
			guiTools$advancedImage57 : {
				if (button_bookmark_blood_chefsdiarychangefoodfilt.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 21;
					int guiTools$visibleHeight = 29;
					button_bookmark_blood_chefsdiarychangefoodfilt.setX(this.leftPos + 58 + guiTools$xOffset);
					button_bookmark_blood_chefsdiarychangefoodfilt.setY(this.topPos + 86 + guiTools$yOffset);
					button_bookmark_blood_chefsdiarychangefoodfilt.setWidth(guiTools$visibleWidth);
					button_bookmark_blood_chefsdiarychangefoodfilt.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_blood.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= button_bookmark_blood_chefsdiarychangefoodfilt.getX() && mouseY >= button_bookmark_blood_chefsdiarychangefoodfilt.getY()
							&& mouseX < button_bookmark_blood_chefsdiarychangefoodfilt.getX() + button_bookmark_blood_chefsdiarychangefoodfilt.getWidth()
							&& mouseY < button_bookmark_blood_chefsdiarychangefoodfilt.getY() + button_bookmark_blood_chefsdiarychangefoodfilt.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$advancedNineSlice(guiGraphics, guiTools$drawTexture, this.leftPos + 58 + guiTools$xOffset, this.topPos + 86 + guiTools$yOffset, guiTools$visibleWidth, guiTools$visibleHeight, 21, 21, 7, 14, 3, 15);
					}
				}
			}
			guiTools$advancedImage58 : {
				if (button_bookmark_white_chefsdiarychangefoodfilt.visible) {
					int guiTools$xOffset = 0;
					int guiTools$yOffset = 0;
					int guiTools$visibleWidth = 21;
					int guiTools$visibleHeight = 29;
					button_bookmark_white_chefsdiarychangefoodfilt.setX(this.leftPos + 81 + guiTools$xOffset);
					button_bookmark_white_chefsdiarychangefoodfilt.setY(this.topPos + 86 + guiTools$yOffset);
					button_bookmark_white_chefsdiarychangefoodfilt.setWidth(guiTools$visibleWidth);
					button_bookmark_white_chefsdiarychangefoodfilt.setHeight(guiTools$visibleHeight);
					net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_white.png");
					net.minecraft.resources.ResourceLocation guiTools$drawTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
					net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
					boolean guiTools$over = mouseX >= button_bookmark_white_chefsdiarychangefoodfilt.getX() && mouseY >= button_bookmark_white_chefsdiarychangefoodfilt.getY()
							&& mouseX < button_bookmark_white_chefsdiarychangefoodfilt.getX() + button_bookmark_white_chefsdiarychangefoodfilt.getWidth()
							&& mouseY < button_bookmark_white_chefsdiarychangefoodfilt.getY() + button_bookmark_white_chefsdiarychangefoodfilt.getHeight();
					boolean guiTools$down = guiTools$over && org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
					guiTools$drawTexture = guiTools$down ? guiTools$pressedTexture : guiTools$over ? guiTools$hoveredTexture : guiTools$normalTexture;
					if (guiTools$drawTexture != null && guiTools$visibleWidth > 0 && guiTools$visibleHeight > 0) {
						guiTools$advancedNineSlice(guiGraphics, guiTools$drawTexture, this.leftPos + 81 + guiTools$xOffset, this.topPos + 86 + guiTools$yOffset, guiTools$visibleWidth, guiTools$visibleHeight, 21, 21, 7, 14, 3, 15);
					}
				}
			}
			guiTools$advancedImage59 : {
				if (net.mcreator.omnichef.procedures.ShowSelectedDiaryFoodFilterProcedure.execute(entity, 0.0)) {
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
			guiTools$advancedImage60 : {
				if (net.mcreator.omnichef.procedures.ShowSelectedDiaryFoodFilterProcedure.execute(entity, 1.0)) {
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
			guiTools$advancedImage61 : {
				if (net.mcreator.omnichef.procedures.ShowSelectedDiaryFoodFilterProcedure.execute(entity, 2.0)) {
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
			guiTools$advancedImage62 : {
				if (net.mcreator.omnichef.procedures.ShowSelectedDiaryFoodFilterProcedure.execute(entity, 3.0)) {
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
		}
		RenderSystem.disableBlend();
		guiTools$advancedNineSlice(guiGraphics, net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/button_icon.png"), this.leftPos + -164, this.topPos + 95, 120, 20, 165, 31, 2, 163, 2, 29);
	}

	@Override
	public boolean keyPressed(int key, int b, int c) {
		if (guiTools$input0 != null && guiTools$input0.isFocused() && key != 256)
			return guiTools$input0.keyPressed(key, b, c);
		if (key == 256) {
			this.minecraft.player.closeContainer();
			return true;
		}
		return super.keyPressed(key, b, c);
	}

	@Override
	protected void renderLabels(GuiGraphics guiGraphics, int mouseX, int mouseY) {
		guiGraphics.drawString(this.font, Component.translatable("gui.omnichef.chefs_diary_food_tier_gui.label_my_recipes"), -145, -98, -12829636, false);
		if (true)
			this.guiTools$renderSizedTextLabel(guiGraphics, menu.getMenuState(0, "gui_tools:sized:sized_text_label_text_label", java.util.Objects.toString(net.mcreator.omnichef.procedures.ChefsDiaryGroupNameTextProcedure.execute(entity), "")), -87,
					-98, 71, (0xFF000000 | (menu.getMenuState(2, "gui_tools:text_color:sized_text_label_text_label", 3947580.0).intValue() & 0xFFFFFF)), false, 1.00F, 0);
		this.guiTools$renderMultilineLabel(guiGraphics, menu.getMenuState(0, "gui_tools:multiline:t_101", "-\n-"), -125, -58, 26, 20, (0xFF000000 | (menu.getMenuState(2, "gui_tools:text_color:t_101", 3947580.0).intValue() & 0xFFFFFF)), false, 1.00F,
				0, 0);
		this.guiTools$renderMultilineLabel(guiGraphics, menu.getMenuState(0, "gui_tools:multiline:t_102", "-\n-"), -83, -58, 26, 20, (0xFF000000 | (menu.getMenuState(2, "gui_tools:text_color:t_102", 3947580.0).intValue() & 0xFFFFFF)), false, 1.00F,
				0, 0);
		this.guiTools$renderMultilineLabel(guiGraphics, menu.getMenuState(0, "gui_tools:multiline:t_103", "-\n-"), -41, -58, 26, 20, (0xFF000000 | (menu.getMenuState(2, "gui_tools:text_color:t_103", 3947580.0).intValue() & 0xFFFFFF)), false, 1.00F,
				0, 0);
		this.guiTools$renderMultilineLabel(guiGraphics, menu.getMenuState(0, "gui_tools:multiline:t_104", "-\n-"), -125, -13, 26, 20, (0xFF000000 | (menu.getMenuState(2, "gui_tools:text_color:t_104", 3947580.0).intValue() & 0xFFFFFF)), false, 1.00F,
				0, 0);
		this.guiTools$renderMultilineLabel(guiGraphics, menu.getMenuState(0, "gui_tools:multiline:t_105", "-\n-"), -83, -13, 26, 20, (0xFF000000 | (menu.getMenuState(2, "gui_tools:text_color:t_105", 3947580.0).intValue() & 0xFFFFFF)), false, 1.00F,
				0, 0);
		this.guiTools$renderMultilineLabel(guiGraphics, menu.getMenuState(0, "gui_tools:multiline:t_106", "-\n-"), -41, -13, 26, 20, (0xFF000000 | (menu.getMenuState(2, "gui_tools:text_color:t_106", 3947580.0).intValue() & 0xFFFFFF)), false, 1.00F,
				0, 0);
		this.guiTools$renderMultilineLabel(guiGraphics, menu.getMenuState(0, "gui_tools:multiline:t_107", "-\n-"), -125, 32, 26, 20, (0xFF000000 | (menu.getMenuState(2, "gui_tools:text_color:t_107", 3947580.0).intValue() & 0xFFFFFF)), false, 1.00F,
				0, 0);
		this.guiTools$renderMultilineLabel(guiGraphics, menu.getMenuState(0, "gui_tools:multiline:t_108", "-\n-"), -83, 32, 26, 20, (0xFF000000 | (menu.getMenuState(2, "gui_tools:text_color:t_108", 3947580.0).intValue() & 0xFFFFFF)), false, 1.00F, 0,
				0);
		this.guiTools$renderMultilineLabel(guiGraphics, menu.getMenuState(0, "gui_tools:multiline:t_109", "-\n-"), -41, 32, 26, 20, (0xFF000000 | (menu.getMenuState(2, "gui_tools:text_color:t_109", 3947580.0).intValue() & 0xFFFFFF)), false, 1.00F, 0,
				0);
		this.guiTools$renderMultilineLabel(guiGraphics, menu.getMenuState(0, "gui_tools:multiline:t_110", "-\n-"), 20, -58, 26, 20, (0xFF000000 | (menu.getMenuState(2, "gui_tools:text_color:t_110", 3947580.0).intValue() & 0xFFFFFF)), false, 1.00F, 0,
				0);
		this.guiTools$renderMultilineLabel(guiGraphics, menu.getMenuState(0, "gui_tools:multiline:t_111", "-\n-"), 61, -58, 26, 20, (0xFF000000 | (menu.getMenuState(2, "gui_tools:text_color:t_111", 3947580.0).intValue() & 0xFFFFFF)), false, 1.00F, 0,
				0);
		this.guiTools$renderMultilineLabel(guiGraphics, menu.getMenuState(0, "gui_tools:multiline:t_112", "-\n-"), 102, -58, 26, 20, (0xFF000000 | (menu.getMenuState(2, "gui_tools:text_color:t_112", 3947580.0).intValue() & 0xFFFFFF)), false, 1.00F,
				0, 0);
		this.guiTools$renderMultilineLabel(guiGraphics, menu.getMenuState(0, "gui_tools:multiline:t_113", "-\n-"), 20, -13, 26, 20, (0xFF000000 | (menu.getMenuState(2, "gui_tools:text_color:t_113", 3947580.0).intValue() & 0xFFFFFF)), false, 1.00F, 0,
				0);
		this.guiTools$renderMultilineLabel(guiGraphics, menu.getMenuState(0, "gui_tools:multiline:t_114", "-\n-"), 61, -13, 26, 20, (0xFF000000 | (menu.getMenuState(2, "gui_tools:text_color:t_114", 3947580.0).intValue() & 0xFFFFFF)), false, 1.00F, 0,
				0);
		this.guiTools$renderMultilineLabel(guiGraphics, menu.getMenuState(0, "gui_tools:multiline:t_115", "-\n-"), 102, -13, 26, 20, (0xFF000000 | (menu.getMenuState(2, "gui_tools:text_color:t_115", 3947580.0).intValue() & 0xFFFFFF)), false, 1.00F,
				0, 0);
		this.guiTools$renderMultilineLabel(guiGraphics, menu.getMenuState(0, "gui_tools:multiline:t_116", "-\n-"), 21, 32, 26, 20, (0xFF000000 | (menu.getMenuState(2, "gui_tools:text_color:t_116", 3947580.0).intValue() & 0xFFFFFF)), false, 1.00F, 0,
				0);
		this.guiTools$renderMultilineLabel(guiGraphics, menu.getMenuState(0, "gui_tools:multiline:t_117", "-\n-"), 61, 32, 26, 20, (0xFF000000 | (menu.getMenuState(2, "gui_tools:text_color:t_117", 3947580.0).intValue() & 0xFFFFFF)), false, 1.00F, 0,
				0);
		this.guiTools$renderMultilineLabel(guiGraphics, menu.getMenuState(0, "gui_tools:multiline:t_118", "-\n-"), 102, 32, 26, 20, (0xFF000000 | (menu.getMenuState(2, "gui_tools:text_color:t_118", 3947580.0).intValue() & 0xFFFFFF)), false, 1.00F, 0,
				0);
		if (true)
			guiTools$renderAdvancedText(guiGraphics, this.font, menu.getMenuState(0, "gui_tools:multiline:multiline_label_values_assume_one_perfectly_serv", "Rewards are estimated. Actual earnings depend on guest satisfaction."), -118, 57,
					this.leftPos, this.topPos, 100, 25, (0xFF000000 | (menu.getMenuState(2, "gui_tools:text_color:multiline_label_values_assume_one_perfectly_serv", 3947580.0).intValue() & 0xFFFFFF)), false, 0.75F, true, 0, 0, 0, "");
		if (true)
			guiTools$renderAdvancedText(guiGraphics, this.font, menu.getMenuState(0, "gui_tools:sized:food_filter", "Filter: All"), 7, 55, this.leftPos, this.topPos, 120, 11,
					(0xFF000000 | (menu.getMenuState(2, "gui_tools:text_color:food_filter", 3947580.0).intValue() & 0xFFFFFF)), false, 1.0F, true, 0, 0, 0, "");
		if (true)
			guiTools$renderAdvancedText(guiGraphics, this.font, menu.getMenuState(0, "gui_tools:sized:page", "Page 1 / 1"), 21, 65, this.leftPos, this.topPos, 79, 11,
					(0xFF000000 | (menu.getMenuState(2, "gui_tools:text_color:page", 3947580.0).intValue() & 0xFFFFFF)), false, 1.0F, true, 0, 2, 0, "");
		if (true)
			guiTools$renderAdvancedText(guiGraphics, this.font, menu.getMenuState(0, "gui_tools:sized:tier_progress", "Tier"), 4, -98, this.leftPos, this.topPos, 120, 9,
					(0xFF000000 | (menu.getMenuState(2, "gui_tools:text_color:tier_progress", 3947580.0).intValue() & 0xFFFFFF)), false, 1.0F, true, 0, 0, 0, "");
	}

	@Override
	public void init() {
		super.init();
		imagebutton_last_page_icon = new ImageButton(this.leftPos + -141, this.topPos + 57, 15, 15,
				new WidgetSprites(ResourceLocation.parse("omnichef:textures/screens/last_page_icon.png"), ResourceLocation.parse("omnichef:textures/screens/last_page_icon.png")), e -> {
					int x = ChefsDiaryFoodTierGUIScreen.this.x;
					int y = ChefsDiaryFoodTierGUIScreen.this.y;
					if (true) {
						PacketDistributor.sendToServer(new ChefsDiaryFoodTierGUIButtonMessage(0, x, y, z));
						ChefsDiaryFoodTierGUIButtonMessage.handleButtonAction(entity, 0, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiTools$alphaBlit(guiGraphics, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_last_page_icon);
		imagebutton_next_page_icon = new ImageButton(this.leftPos + 108, this.topPos + 57, 15, 15,
				new WidgetSprites(ResourceLocation.parse("omnichef:textures/screens/next_page_icon.png"), ResourceLocation.parse("omnichef:textures/screens/next_page_icon.png")), e -> {
					int x = ChefsDiaryFoodTierGUIScreen.this.x;
					int y = ChefsDiaryFoodTierGUIScreen.this.y;
					if (true) {
						PacketDistributor.sendToServer(new ChefsDiaryFoodTierGUIButtonMessage(1, x, y, z));
						ChefsDiaryFoodTierGUIButtonMessage.handleButtonAction(entity, 1, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiTools$alphaBlit(guiGraphics, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_next_page_icon);
		red_bookmark = new net.minecraft.client.gui.components.ImageButton(this.leftPos + 140, this.topPos + -101, 35, 26, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_red.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_red.png")), e -> {
					int x = ChefsDiaryFoodTierGUIScreen.this.x;
					int y = ChefsDiaryFoodTierGUIScreen.this.y;
					if (true) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage(2, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage.handleButtonAction(entity, 2, x, y, z);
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
					int x = ChefsDiaryFoodTierGUIScreen.this.x;
					int y = ChefsDiaryFoodTierGUIScreen.this.y;
					if (true) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage(4, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage.handleButtonAction(entity, 4, x, y, z);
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
					int x = ChefsDiaryFoodTierGUIScreen.this.x;
					int y = ChefsDiaryFoodTierGUIScreen.this.y;
					if (true) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage(5, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage.handleButtonAction(entity, 5, x, y, z);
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
					int x = ChefsDiaryFoodTierGUIScreen.this.x;
					int y = ChefsDiaryFoodTierGUIScreen.this.y;
					if (true) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage(6, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage.handleButtonAction(entity, 6, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
				// Rendered manually in the ordered GUI layer block.
			}
		};
		this.addRenderableWidget(blue_bookmark);
		yellow_bookmark = new net.minecraft.client.gui.components.ImageButton(this.leftPos + 140, this.topPos + -72, 47, 26, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_yellow.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_yellow.png")), e -> {
					int x = ChefsDiaryFoodTierGUIScreen.this.x;
					int y = ChefsDiaryFoodTierGUIScreen.this.y;
					if (true) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage(3, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage.handleButtonAction(entity, 3, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(yellow_bookmark);
		button_itemslot_icon1 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + -130, this.topPos + -81, 18, 18, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png")), e -> {
					int x = ChefsDiaryFoodTierGUIScreen.this.x;
					int y = ChefsDiaryFoodTierGUIScreen.this.y;
					if (true) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage(7, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage.handleButtonAction(entity, 7, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(button_itemslot_icon1);
		button_itemslot_icon2 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + -88, this.topPos + -81, 18, 18, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png")), e -> {
					int x = ChefsDiaryFoodTierGUIScreen.this.x;
					int y = ChefsDiaryFoodTierGUIScreen.this.y;
					if (true) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage(8, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage.handleButtonAction(entity, 8, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(button_itemslot_icon2);
		button_itemslot_icon3 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + -46, this.topPos + -81, 18, 18, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png")), e -> {
					int x = ChefsDiaryFoodTierGUIScreen.this.x;
					int y = ChefsDiaryFoodTierGUIScreen.this.y;
					if (true) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage(9, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage.handleButtonAction(entity, 9, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(button_itemslot_icon3);
		button_itemslot_icon4 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + -130, this.topPos + -36, 18, 18, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png")), e -> {
					int x = ChefsDiaryFoodTierGUIScreen.this.x;
					int y = ChefsDiaryFoodTierGUIScreen.this.y;
					if (true) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage(10, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage.handleButtonAction(entity, 10, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(button_itemslot_icon4);
		button_itemslot_icon5 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + -88, this.topPos + -36, 18, 18, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png")), e -> {
					int x = ChefsDiaryFoodTierGUIScreen.this.x;
					int y = ChefsDiaryFoodTierGUIScreen.this.y;
					if (true) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage(11, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage.handleButtonAction(entity, 11, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(button_itemslot_icon5);
		button_itemslot_icon6 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + -46, this.topPos + -36, 18, 18, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png")), e -> {
					int x = ChefsDiaryFoodTierGUIScreen.this.x;
					int y = ChefsDiaryFoodTierGUIScreen.this.y;
					if (true) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage(12, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage.handleButtonAction(entity, 12, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(button_itemslot_icon6);
		button_itemslot_icon7 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + -130, this.topPos + 9, 18, 18, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png")), e -> {
					int x = ChefsDiaryFoodTierGUIScreen.this.x;
					int y = ChefsDiaryFoodTierGUIScreen.this.y;
					if (true) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage(13, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage.handleButtonAction(entity, 13, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(button_itemslot_icon7);
		button_itemslot_icon8 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + -88, this.topPos + 9, 18, 18, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png")), e -> {
					int x = ChefsDiaryFoodTierGUIScreen.this.x;
					int y = ChefsDiaryFoodTierGUIScreen.this.y;
					if (true) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage(14, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage.handleButtonAction(entity, 14, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(button_itemslot_icon8);
		button_itemslot_icon9 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + -46, this.topPos + 9, 18, 18, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png")), e -> {
					int x = ChefsDiaryFoodTierGUIScreen.this.x;
					int y = ChefsDiaryFoodTierGUIScreen.this.y;
					if (true) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage(15, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage.handleButtonAction(entity, 15, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(button_itemslot_icon9);
		button_itemslot_icon10 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + 15, this.topPos + -81, 18, 18, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png")), e -> {
					int x = ChefsDiaryFoodTierGUIScreen.this.x;
					int y = ChefsDiaryFoodTierGUIScreen.this.y;
					if (true) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage(16, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage.handleButtonAction(entity, 16, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(button_itemslot_icon10);
		button_itemslot_icon11 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + 56, this.topPos + -81, 18, 18, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png")), e -> {
					int x = ChefsDiaryFoodTierGUIScreen.this.x;
					int y = ChefsDiaryFoodTierGUIScreen.this.y;
					if (true) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage(17, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage.handleButtonAction(entity, 17, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(button_itemslot_icon11);
		button_itemslot_icon12 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + 97, this.topPos + -81, 18, 18, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png")), e -> {
					int x = ChefsDiaryFoodTierGUIScreen.this.x;
					int y = ChefsDiaryFoodTierGUIScreen.this.y;
					if (true) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage(18, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage.handleButtonAction(entity, 18, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(button_itemslot_icon12);
		button_itemslot_icon13 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + 15, this.topPos + -36, 18, 18, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png")), e -> {
					int x = ChefsDiaryFoodTierGUIScreen.this.x;
					int y = ChefsDiaryFoodTierGUIScreen.this.y;
					if (true) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage(19, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage.handleButtonAction(entity, 19, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(button_itemslot_icon13);
		button_itemslot_icon14 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + 56, this.topPos + -36, 18, 18, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png")), e -> {
					int x = ChefsDiaryFoodTierGUIScreen.this.x;
					int y = ChefsDiaryFoodTierGUIScreen.this.y;
					if (true) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage(20, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage.handleButtonAction(entity, 20, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(button_itemslot_icon14);
		button_itemslot_icon15 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + 97, this.topPos + -36, 18, 18, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png")), e -> {
					int x = ChefsDiaryFoodTierGUIScreen.this.x;
					int y = ChefsDiaryFoodTierGUIScreen.this.y;
					if (true) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage(21, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage.handleButtonAction(entity, 21, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(button_itemslot_icon15);
		button_itemslot_icon16 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + 15, this.topPos + 9, 18, 18, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png")), e -> {
					int x = ChefsDiaryFoodTierGUIScreen.this.x;
					int y = ChefsDiaryFoodTierGUIScreen.this.y;
					if (true) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage(22, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage.handleButtonAction(entity, 22, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(button_itemslot_icon16);
		button_itemslot_icon17 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + 56, this.topPos + 9, 18, 18, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png")), e -> {
					int x = ChefsDiaryFoodTierGUIScreen.this.x;
					int y = ChefsDiaryFoodTierGUIScreen.this.y;
					if (true) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage(23, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage.handleButtonAction(entity, 23, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(button_itemslot_icon17);
		button_itemslot_icon18 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + 97, this.topPos + 9, 18, 18, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/itemslot_icon.png")), e -> {
					int x = ChefsDiaryFoodTierGUIScreen.this.x;
					int y = ChefsDiaryFoodTierGUIScreen.this.y;
					if (true) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage(24, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage.handleButtonAction(entity, 24, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(button_itemslot_icon18);
		button_bookmark_magenta_chefsdiarychangefoodfilt_2 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + 12, this.topPos + 86, 21, 21, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_magenta.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_magenta.png")), e -> {
					int x = ChefsDiaryFoodTierGUIScreen.this.x;
					int y = ChefsDiaryFoodTierGUIScreen.this.y;
					if (net.mcreator.omnichef.procedures.ShowUnselectedDiaryFoodFilterProcedure.execute(entity, 0.0)) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage(25, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage.handleButtonAction(entity, 25, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(button_bookmark_magenta_chefsdiarychangefoodfilt_2);
		button_bookmark_orange_chefsdiarychangefoodfilt_2 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + 35, this.topPos + 86, 21, 21, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_orange.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_orange.png")), e -> {
					int x = ChefsDiaryFoodTierGUIScreen.this.x;
					int y = ChefsDiaryFoodTierGUIScreen.this.y;
					if (net.mcreator.omnichef.procedures.ShowUnselectedDiaryFoodFilterProcedure.execute(entity, 1.0)) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage(26, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage.handleButtonAction(entity, 26, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(button_bookmark_orange_chefsdiarychangefoodfilt_2);
		button_bookmark_blood_chefsdiarychangefoodfilt_2 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + 58, this.topPos + 86, 21, 21, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_blood.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_blood.png")), e -> {
					int x = ChefsDiaryFoodTierGUIScreen.this.x;
					int y = ChefsDiaryFoodTierGUIScreen.this.y;
					if (net.mcreator.omnichef.procedures.ShowUnselectedDiaryFoodFilterProcedure.execute(entity, 2.0)) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage(27, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage.handleButtonAction(entity, 27, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(button_bookmark_blood_chefsdiarychangefoodfilt_2);
		button_bookmark_white_chefsdiarychangefoodfilt_2 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + 81, this.topPos + 86, 21, 21, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_white.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_white.png")), e -> {
					int x = ChefsDiaryFoodTierGUIScreen.this.x;
					int y = ChefsDiaryFoodTierGUIScreen.this.y;
					if (net.mcreator.omnichef.procedures.ShowUnselectedDiaryFoodFilterProcedure.execute(entity, 3.0)) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage(28, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage.handleButtonAction(entity, 28, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(button_bookmark_white_chefsdiarychangefoodfilt_2);
		image_bookmark_tier_0 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + -167, this.topPos + -40, 13, 11, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png")), e -> {
					int x = ChefsDiaryFoodTierGUIScreen.this.x;
					int y = ChefsDiaryFoodTierGUIScreen.this.y;
					if (net.mcreator.omnichef.procedures.ShowUnselectedDiaryTierProcedure.execute(entity, 0.0)) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage(29, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage.handleButtonAction(entity, 29, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(image_bookmark_tier_0);
		image_bookmark_tier_1 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + -167, this.topPos + -29, 13, 11, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png")), e -> {
					int x = ChefsDiaryFoodTierGUIScreen.this.x;
					int y = ChefsDiaryFoodTierGUIScreen.this.y;
					if (net.mcreator.omnichef.procedures.ShowUnselectedDiaryTierProcedure.execute(entity, 1.0)) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage(30, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage.handleButtonAction(entity, 30, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(image_bookmark_tier_1);
		image_bookmark_tier_2 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + -167, this.topPos + -18, 13, 11, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png")), e -> {
					int x = ChefsDiaryFoodTierGUIScreen.this.x;
					int y = ChefsDiaryFoodTierGUIScreen.this.y;
					if (net.mcreator.omnichef.procedures.ShowUnselectedDiaryTierProcedure.execute(entity, 2.0)) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage(31, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage.handleButtonAction(entity, 31, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(image_bookmark_tier_2);
		image_bookmark_tier_3 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + -167, this.topPos + -7, 13, 11, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png")), e -> {
					int x = ChefsDiaryFoodTierGUIScreen.this.x;
					int y = ChefsDiaryFoodTierGUIScreen.this.y;
					if (net.mcreator.omnichef.procedures.ShowUnselectedDiaryTierProcedure.execute(entity, 3.0)) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage(32, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage.handleButtonAction(entity, 32, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(image_bookmark_tier_3);
		image_bookmark_tier_4 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + -167, this.topPos + 4, 13, 11, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png")), e -> {
					int x = ChefsDiaryFoodTierGUIScreen.this.x;
					int y = ChefsDiaryFoodTierGUIScreen.this.y;
					if (net.mcreator.omnichef.procedures.ShowUnselectedDiaryTierProcedure.execute(entity, 4.0)) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage(33, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage.handleButtonAction(entity, 33, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(image_bookmark_tier_4);
		image_bookmark_tier_5 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + -167, this.topPos + 15, 13, 11, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png")), e -> {
					int x = ChefsDiaryFoodTierGUIScreen.this.x;
					int y = ChefsDiaryFoodTierGUIScreen.this.y;
					if (net.mcreator.omnichef.procedures.ShowUnselectedDiaryTierProcedure.execute(entity, 5.0)) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage(34, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage.handleButtonAction(entity, 34, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(image_bookmark_tier_5);
		image_bookmark_tier_6 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + -167, this.topPos + 26, 13, 11, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png")), e -> {
					int x = ChefsDiaryFoodTierGUIScreen.this.x;
					int y = ChefsDiaryFoodTierGUIScreen.this.y;
					if (net.mcreator.omnichef.procedures.ShowUnselectedDiaryTierProcedure.execute(entity, 6.0)) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage(35, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage.handleButtonAction(entity, 35, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(image_bookmark_tier_6);
		image_bookmark_tier_7 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + -167, this.topPos + 37, 13, 11, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png")), e -> {
					int x = ChefsDiaryFoodTierGUIScreen.this.x;
					int y = ChefsDiaryFoodTierGUIScreen.this.y;
					if (net.mcreator.omnichef.procedures.ShowUnselectedDiaryTierProcedure.execute(entity, 7.0)) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage(36, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage.handleButtonAction(entity, 36, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(image_bookmark_tier_7);
		image_bookmark_tier_8 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + -167, this.topPos + 48, 13, 11, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png")), e -> {
					int x = ChefsDiaryFoodTierGUIScreen.this.x;
					int y = ChefsDiaryFoodTierGUIScreen.this.y;
					if (net.mcreator.omnichef.procedures.ShowUnselectedDiaryTierProcedure.execute(entity, 8.0)) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage(37, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage.handleButtonAction(entity, 37, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(image_bookmark_tier_8);
		image_bookmark_tier_9 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + -167, this.topPos + 59, 13, 11, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png")), e -> {
					int x = ChefsDiaryFoodTierGUIScreen.this.x;
					int y = ChefsDiaryFoodTierGUIScreen.this.y;
					if (net.mcreator.omnichef.procedures.ShowUnselectedDiaryTierProcedure.execute(entity, 9.0)) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage(38, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage.handleButtonAction(entity, 38, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(image_bookmark_tier_9);
		button_bookmark_cyan_chefsdiaryswitchfoodgrou = new net.minecraft.client.gui.components.ImageButton(this.leftPos + -189, this.topPos + -101, 35, 26, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_cyan.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_cyan.png")), e -> {
					int x = ChefsDiaryFoodTierGUIScreen.this.x;
					int y = ChefsDiaryFoodTierGUIScreen.this.y;
					if (net.mcreator.omnichef.procedures.ShowUnselectedDiaryFoodGroupProcedure.execute(entity, "ingredients")) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage(39, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage.handleButtonAction(entity, 39, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(button_bookmark_cyan_chefsdiaryswitchfoodgrou);
		button_bookmark_cyan_chefsdiaryswitchfoodgrou_2 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + -201, this.topPos + -101, 47, 26, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_cyan.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_cyan.png")), e -> {
					int x = ChefsDiaryFoodTierGUIScreen.this.x;
					int y = ChefsDiaryFoodTierGUIScreen.this.y;
					if (net.mcreator.omnichef.procedures.ShowSelectedDiaryFoodGroupProcedure.execute(entity, "ingredients")) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage(40, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage.handleButtonAction(entity, 40, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(button_bookmark_cyan_chefsdiaryswitchfoodgrou_2);
		button_bookmark_purple_chefsdiaryswitchfoodgrou = new net.minecraft.client.gui.components.ImageButton(this.leftPos + -189, this.topPos + -72, 35, 26, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_purple.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_purple.png")), e -> {
					int x = ChefsDiaryFoodTierGUIScreen.this.x;
					int y = ChefsDiaryFoodTierGUIScreen.this.y;
					if (net.mcreator.omnichef.procedures.ShowUnselectedDiaryFoodGroupProcedure.execute(entity, "foods")) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage(41, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage.handleButtonAction(entity, 41, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(button_bookmark_purple_chefsdiaryswitchfoodgrou);
		button_bookmark_purple_chefsdiaryswitchfoodgrou_2 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + -201, this.topPos + -72, 47, 26, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_purple.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_purple.png")), e -> {
					int x = ChefsDiaryFoodTierGUIScreen.this.x;
					int y = ChefsDiaryFoodTierGUIScreen.this.y;
					if (net.mcreator.omnichef.procedures.ShowSelectedDiaryFoodGroupProcedure.execute(entity, "foods")) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage(42, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage.handleButtonAction(entity, 42, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(button_bookmark_purple_chefsdiaryswitchfoodgrou_2);
		image_bookmark_tier_0_2 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + -173, this.topPos + -40, 19, 11, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png")), e -> {
					int x = ChefsDiaryFoodTierGUIScreen.this.x;
					int y = ChefsDiaryFoodTierGUIScreen.this.y;
					if (net.mcreator.omnichef.procedures.ShowSelectedDiaryTierProcedure.execute(entity, 0.0)) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage(43, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage.handleButtonAction(entity, 43, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(image_bookmark_tier_0_2);
		image_bookmark_tier_1_2 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + -173, this.topPos + -29, 19, 11, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png")), e -> {
					int x = ChefsDiaryFoodTierGUIScreen.this.x;
					int y = ChefsDiaryFoodTierGUIScreen.this.y;
					if (net.mcreator.omnichef.procedures.ShowSelectedDiaryTierProcedure.execute(entity, 1.0)) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage(44, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage.handleButtonAction(entity, 44, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(image_bookmark_tier_1_2);
		image_bookmark_tier_2_2 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + -173, this.topPos + -18, 19, 11, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png")), e -> {
					int x = ChefsDiaryFoodTierGUIScreen.this.x;
					int y = ChefsDiaryFoodTierGUIScreen.this.y;
					if (net.mcreator.omnichef.procedures.ShowSelectedDiaryTierProcedure.execute(entity, 2.0)) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage(45, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage.handleButtonAction(entity, 45, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(image_bookmark_tier_2_2);
		image_bookmark_tier_3_2 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + -173, this.topPos + -7, 19, 11, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png")), e -> {
					int x = ChefsDiaryFoodTierGUIScreen.this.x;
					int y = ChefsDiaryFoodTierGUIScreen.this.y;
					if (net.mcreator.omnichef.procedures.ShowSelectedDiaryTierProcedure.execute(entity, 3.0)) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage(46, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage.handleButtonAction(entity, 46, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(image_bookmark_tier_3_2);
		image_bookmark_tier_4_2 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + -173, this.topPos + 4, 19, 11, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png")), e -> {
					int x = ChefsDiaryFoodTierGUIScreen.this.x;
					int y = ChefsDiaryFoodTierGUIScreen.this.y;
					if (net.mcreator.omnichef.procedures.ShowSelectedDiaryTierProcedure.execute(entity, 4.0)) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage(47, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage.handleButtonAction(entity, 47, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(image_bookmark_tier_4_2);
		image_bookmark_tier_5_2 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + -173, this.topPos + 15, 19, 11, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png")), e -> {
					int x = ChefsDiaryFoodTierGUIScreen.this.x;
					int y = ChefsDiaryFoodTierGUIScreen.this.y;
					if (net.mcreator.omnichef.procedures.ShowSelectedDiaryTierProcedure.execute(entity, 5.0)) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage(48, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage.handleButtonAction(entity, 48, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(image_bookmark_tier_5_2);
		image_bookmark_tier_6_2 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + -173, this.topPos + 26, 19, 11, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png")), e -> {
					int x = ChefsDiaryFoodTierGUIScreen.this.x;
					int y = ChefsDiaryFoodTierGUIScreen.this.y;
					if (net.mcreator.omnichef.procedures.ShowSelectedDiaryTierProcedure.execute(entity, 6.0)) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage(49, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage.handleButtonAction(entity, 49, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(image_bookmark_tier_6_2);
		image_bookmark_tier_7_2 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + -173, this.topPos + 37, 19, 11, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png")), e -> {
					int x = ChefsDiaryFoodTierGUIScreen.this.x;
					int y = ChefsDiaryFoodTierGUIScreen.this.y;
					if (net.mcreator.omnichef.procedures.ShowSelectedDiaryTierProcedure.execute(entity, 7.0)) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage(50, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage.handleButtonAction(entity, 50, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(image_bookmark_tier_7_2);
		image_bookmark_tier_8_2 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + -173, this.topPos + 48, 19, 11, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png")), e -> {
					int x = ChefsDiaryFoodTierGUIScreen.this.x;
					int y = ChefsDiaryFoodTierGUIScreen.this.y;
					if (net.mcreator.omnichef.procedures.ShowSelectedDiaryTierProcedure.execute(entity, 8.0)) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage(51, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage.handleButtonAction(entity, 51, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(image_bookmark_tier_8_2);
		image_bookmark_tier_9_2 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + -173, this.topPos + 59, 19, 11, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png")), e -> {
					int x = ChefsDiaryFoodTierGUIScreen.this.x;
					int y = ChefsDiaryFoodTierGUIScreen.this.y;
					if (net.mcreator.omnichef.procedures.ShowSelectedDiaryTierProcedure.execute(entity, 9.0)) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage(52, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage.handleButtonAction(entity, 52, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(image_bookmark_tier_9_2);
		button_bookmark_magenta_chefsdiarychangefoodfilt = new net.minecraft.client.gui.components.ImageButton(this.leftPos + 12, this.topPos + 86, 21, 29, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_magenta.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_magenta.png")), e -> {
					int x = ChefsDiaryFoodTierGUIScreen.this.x;
					int y = ChefsDiaryFoodTierGUIScreen.this.y;
					if (net.mcreator.omnichef.procedures.ShowSelectedDiaryFoodFilterProcedure.execute(entity, 0.0)) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage(53, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage.handleButtonAction(entity, 53, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(button_bookmark_magenta_chefsdiarychangefoodfilt);
		button_bookmark_orange_chefsdiarychangefoodfilt = new net.minecraft.client.gui.components.ImageButton(this.leftPos + 35, this.topPos + 86, 21, 29, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_orange.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_orange.png")), e -> {
					int x = ChefsDiaryFoodTierGUIScreen.this.x;
					int y = ChefsDiaryFoodTierGUIScreen.this.y;
					if (net.mcreator.omnichef.procedures.ShowSelectedDiaryFoodFilterProcedure.execute(entity, 1.0)) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage(54, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage.handleButtonAction(entity, 54, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(button_bookmark_orange_chefsdiarychangefoodfilt);
		button_bookmark_blood_chefsdiarychangefoodfilt = new net.minecraft.client.gui.components.ImageButton(this.leftPos + 58, this.topPos + 86, 21, 29, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_blood.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_blood.png")), e -> {
					int x = ChefsDiaryFoodTierGUIScreen.this.x;
					int y = ChefsDiaryFoodTierGUIScreen.this.y;
					if (net.mcreator.omnichef.procedures.ShowSelectedDiaryFoodFilterProcedure.execute(entity, 2.0)) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage(55, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage.handleButtonAction(entity, 55, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(button_bookmark_blood_chefsdiarychangefoodfilt);
		button_bookmark_white_chefsdiarychangefoodfilt = new net.minecraft.client.gui.components.ImageButton(this.leftPos + 81, this.topPos + 86, 21, 29, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_white.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_white.png")), e -> {
					int x = ChefsDiaryFoodTierGUIScreen.this.x;
					int y = ChefsDiaryFoodTierGUIScreen.this.y;
					if (net.mcreator.omnichef.procedures.ShowSelectedDiaryFoodFilterProcedure.execute(entity, 3.0)) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage(56, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodTierGUIButtonMessage.handleButtonAction(entity, 56, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(button_bookmark_white_chefsdiarychangefoodfilt);
		guiTools$input0 = new net.minecraft.client.gui.components.EditBox(this.font, this.leftPos + -164, this.topPos + 95, 120, 20, net.minecraft.network.chat.Component.literal("input_search")) {
			@Override
			public int getInnerWidth() {
				return Math.max(1, (int) ((super.getInnerWidth() - 8) / 1.0F));
			}

			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
				graphics.enableScissor(getX() + 4, getY(), getX() + getWidth() - 4, getY() + getHeight());
				try {
					graphics.pose().pushPose();
					try {
						graphics.pose().translate(getX() + 4, (getY() + (getHeight() - 8F * 1.0F) / 2F), 0F);
						graphics.pose().scale(1.0F, 1.0F, 1F);
						graphics.pose().translate(-getX(), -getY(), 0F);
						super.renderWidget(graphics, mouseX, mouseY, partialTicks);
					} finally {
						graphics.pose().popPose();
					}
				} finally {
					graphics.disableScissor();
				}
			}

			@Override
			public void onClick(double mouseX, double mouseY) {
				super.onClick(getX() + (mouseX - getX() - 4) / 1.0F, mouseY);
			}
		};
		guiTools$input0.setMaxLength(128);
		guiTools$input0.setTextColor(-1);
		guiTools$input0.setBordered(false);
		guiTools$input0.setHint(net.minecraft.network.chat.Component.literal("Search..."));
		guiTools$input0.setValue(menu.getMenuState(0, "gui_tools:input:input_search", ""));
		guiTools$input0.setResponder(content -> {
			if (!menuStateUpdateActive) {
				menu.sendMenuStateUpdate(entity, 0, "gui_tools:input:input_search", content, false);
			}
		});
		this.addRenderableWidget(guiTools$input0);
		if (!menuStateUpdateActive)
			menu.sendMenuStateUpdate(entity, 0, "gui_tools:input:input_search", guiTools$input0.getValue(), false);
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

	private final java.util.Map<String, java.util.List<java.util.List<String>>> guiTools$multilineCache = new java.util.HashMap<>();

	private void guiTools$renderMultilineLabel(GuiGraphics guiGraphics, String text, int x, int y, int boxWidth, int boxHeight, int color, boolean shadow, float scale, int overflowMode, int alignment) {
		if (text == null || scale <= 0.0F || boxWidth <= 0 || boxHeight <= 0)
			return;
		int wrapWidth = Math.max(1, (int) Math.floor(boxWidth / scale));
		int lineStep = this.font.lineHeight + 1;
		String cacheKey = text + "\u0000" + wrapWidth;
		java.util.List<java.util.List<String>> paragraphs = this.guiTools$multilineCache.computeIfAbsent(cacheKey,
				key -> java.util.Arrays.stream(text.replace("\r", "").split("\n", -1)).map(paragraph -> this.guiTools$wrapMultilineText(paragraph, wrapWidth)).toList());
		if (this.guiTools$multilineCache.size() > 64)
			this.guiTools$multilineCache.clear();
		boolean clip = overflowMode != 0;
		if (clip)
			guiGraphics.enableScissor(this.leftPos + x, this.topPos + y, this.leftPos + x + boxWidth, this.topPos + y + boxHeight);
		guiGraphics.pose().pushPose();
		try {
			guiGraphics.pose().translate(x, y, 0.0F);
			guiGraphics.pose().scale(scale, scale, 1.0F);
			int currentY = 0;
			for (java.util.List<String> lines : paragraphs) {
				for (int index = 0; index < lines.size(); index++) {
					String line = lines.get(index);
					int remaining = wrapWidth - this.font.width(line);
					if (alignment == 3 && index < lines.size() - 1 && remaining > 0 && line.contains(" ")) {
						String[] words = line.split(" ");
						int advance = 0;
						for (int word = 0; word < words.length; word++) {
							int currentX = advance + (int) Math.round((double) remaining * word / (words.length - 1));
							guiGraphics.drawString(this.font, words[word], currentX, currentY, color, shadow);
							advance += this.font.width(words[word] + " ");
						}
					} else {
						int currentX = alignment == 1 ? remaining : alignment == 2 ? remaining / 2 : 0;
						guiGraphics.drawString(this.font, line, currentX, currentY, color, shadow);
					}
					currentY += lineStep;
				}
			}
		} finally {
			guiGraphics.pose().popPose();
			if (clip)
				guiGraphics.disableScissor();
		}
	}

	private java.util.List<String> guiTools$wrapMultilineText(String text, int wrapWidth) {
		java.util.List<String> lines = new java.util.ArrayList<>();
		for (String paragraph : text.replace("\r", "").split("\n", -1)) {
			if (paragraph.isEmpty()) {
				lines.add("");
				continue;
			}
			StringBuilder line = new StringBuilder();
			for (String word : paragraph.split("\s+")) {
				String candidate = line.isEmpty() ? word : line + " " + word;
				if (!line.isEmpty() && this.font.width(candidate) > wrapWidth) {
					lines.add(line.toString());
					line.setLength(0);
					line.append(word);
				} else {
					line.setLength(0);
					line.append(candidate);
				}
			}
			lines.add(line.toString());
		}
		return java.util.List.copyOf(lines);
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
	private net.minecraft.client.gui.components.ImageButton button_itemslot_icon1;
	private net.minecraft.client.gui.components.ImageButton button_itemslot_icon2;
	private net.minecraft.client.gui.components.ImageButton button_itemslot_icon3;
	private net.minecraft.client.gui.components.ImageButton button_itemslot_icon4;
	private net.minecraft.client.gui.components.ImageButton button_itemslot_icon5;
	private net.minecraft.client.gui.components.ImageButton button_itemslot_icon6;
	private net.minecraft.client.gui.components.ImageButton button_itemslot_icon7;
	private net.minecraft.client.gui.components.ImageButton button_itemslot_icon8;
	private net.minecraft.client.gui.components.ImageButton button_itemslot_icon9;
	private net.minecraft.client.gui.components.ImageButton button_itemslot_icon10;
	private net.minecraft.client.gui.components.ImageButton button_itemslot_icon11;
	private net.minecraft.client.gui.components.ImageButton button_itemslot_icon12;
	private net.minecraft.client.gui.components.ImageButton button_itemslot_icon13;
	private net.minecraft.client.gui.components.ImageButton button_itemslot_icon14;
	private net.minecraft.client.gui.components.ImageButton button_itemslot_icon15;
	private net.minecraft.client.gui.components.ImageButton button_itemslot_icon16;
	private net.minecraft.client.gui.components.ImageButton button_itemslot_icon17;
	private net.minecraft.client.gui.components.ImageButton button_itemslot_icon18;
	private net.minecraft.client.gui.components.ImageButton button_bookmark_magenta_chefsdiarychangefoodfilt_2;
	private net.minecraft.client.gui.components.ImageButton button_bookmark_orange_chefsdiarychangefoodfilt_2;
	private net.minecraft.client.gui.components.ImageButton button_bookmark_blood_chefsdiarychangefoodfilt_2;
	private net.minecraft.client.gui.components.ImageButton button_bookmark_white_chefsdiarychangefoodfilt_2;
	private net.minecraft.client.gui.components.ImageButton image_bookmark_tier_0;
	private net.minecraft.client.gui.components.ImageButton image_bookmark_tier_1;
	private net.minecraft.client.gui.components.ImageButton image_bookmark_tier_2;
	private net.minecraft.client.gui.components.ImageButton image_bookmark_tier_3;
	private net.minecraft.client.gui.components.ImageButton image_bookmark_tier_4;
	private net.minecraft.client.gui.components.ImageButton image_bookmark_tier_5;
	private net.minecraft.client.gui.components.ImageButton image_bookmark_tier_6;
	private net.minecraft.client.gui.components.ImageButton image_bookmark_tier_7;
	private net.minecraft.client.gui.components.ImageButton image_bookmark_tier_8;
	private net.minecraft.client.gui.components.ImageButton image_bookmark_tier_9;
	private net.minecraft.client.gui.components.ImageButton button_bookmark_cyan_chefsdiaryswitchfoodgrou;
	private net.minecraft.client.gui.components.ImageButton button_bookmark_cyan_chefsdiaryswitchfoodgrou_2;
	private net.minecraft.client.gui.components.ImageButton button_bookmark_purple_chefsdiaryswitchfoodgrou;
	private net.minecraft.client.gui.components.ImageButton button_bookmark_purple_chefsdiaryswitchfoodgrou_2;
	private net.minecraft.client.gui.components.ImageButton image_bookmark_tier_0_2;
	private net.minecraft.client.gui.components.ImageButton image_bookmark_tier_1_2;
	private net.minecraft.client.gui.components.ImageButton image_bookmark_tier_2_2;
	private net.minecraft.client.gui.components.ImageButton image_bookmark_tier_3_2;
	private net.minecraft.client.gui.components.ImageButton image_bookmark_tier_4_2;
	private net.minecraft.client.gui.components.ImageButton image_bookmark_tier_5_2;
	private net.minecraft.client.gui.components.ImageButton image_bookmark_tier_6_2;
	private net.minecraft.client.gui.components.ImageButton image_bookmark_tier_7_2;
	private net.minecraft.client.gui.components.ImageButton image_bookmark_tier_8_2;
	private net.minecraft.client.gui.components.ImageButton image_bookmark_tier_9_2;
	private net.minecraft.client.gui.components.ImageButton button_bookmark_magenta_chefsdiarychangefoodfilt;
	private net.minecraft.client.gui.components.ImageButton button_bookmark_orange_chefsdiarychangefoodfilt;
	private net.minecraft.client.gui.components.ImageButton button_bookmark_blood_chefsdiarychangefoodfilt;
	private net.minecraft.client.gui.components.ImageButton button_bookmark_white_chefsdiarychangefoodfilt;

	@Override
	protected void containerTick() {
		super.containerTick();
		this.button_bookmark_magenta_chefsdiarychangefoodfilt_2.visible = net.mcreator.omnichef.procedures.ShowUnselectedDiaryFoodFilterProcedure.execute(entity, 0.0);
		this.button_bookmark_orange_chefsdiarychangefoodfilt_2.visible = net.mcreator.omnichef.procedures.ShowUnselectedDiaryFoodFilterProcedure.execute(entity, 1.0);
		this.button_bookmark_blood_chefsdiarychangefoodfilt_2.visible = net.mcreator.omnichef.procedures.ShowUnselectedDiaryFoodFilterProcedure.execute(entity, 2.0);
		this.button_bookmark_white_chefsdiarychangefoodfilt_2.visible = net.mcreator.omnichef.procedures.ShowUnselectedDiaryFoodFilterProcedure.execute(entity, 3.0);
		this.image_bookmark_tier_0.visible = net.mcreator.omnichef.procedures.ShowUnselectedDiaryTierProcedure.execute(entity, 0.0);
		this.image_bookmark_tier_1.visible = net.mcreator.omnichef.procedures.ShowUnselectedDiaryTierProcedure.execute(entity, 1.0);
		this.image_bookmark_tier_2.visible = net.mcreator.omnichef.procedures.ShowUnselectedDiaryTierProcedure.execute(entity, 2.0);
		this.image_bookmark_tier_3.visible = net.mcreator.omnichef.procedures.ShowUnselectedDiaryTierProcedure.execute(entity, 3.0);
		this.image_bookmark_tier_4.visible = net.mcreator.omnichef.procedures.ShowUnselectedDiaryTierProcedure.execute(entity, 4.0);
		this.image_bookmark_tier_5.visible = net.mcreator.omnichef.procedures.ShowUnselectedDiaryTierProcedure.execute(entity, 5.0);
		this.image_bookmark_tier_6.visible = net.mcreator.omnichef.procedures.ShowUnselectedDiaryTierProcedure.execute(entity, 6.0);
		this.image_bookmark_tier_7.visible = net.mcreator.omnichef.procedures.ShowUnselectedDiaryTierProcedure.execute(entity, 7.0);
		this.image_bookmark_tier_8.visible = net.mcreator.omnichef.procedures.ShowUnselectedDiaryTierProcedure.execute(entity, 8.0);
		this.image_bookmark_tier_9.visible = net.mcreator.omnichef.procedures.ShowUnselectedDiaryTierProcedure.execute(entity, 9.0);
		this.button_bookmark_cyan_chefsdiaryswitchfoodgrou.visible = net.mcreator.omnichef.procedures.ShowUnselectedDiaryFoodGroupProcedure.execute(entity, "ingredients");
		this.button_bookmark_cyan_chefsdiaryswitchfoodgrou_2.visible = net.mcreator.omnichef.procedures.ShowSelectedDiaryFoodGroupProcedure.execute(entity, "ingredients");
		this.button_bookmark_purple_chefsdiaryswitchfoodgrou.visible = net.mcreator.omnichef.procedures.ShowUnselectedDiaryFoodGroupProcedure.execute(entity, "foods");
		this.button_bookmark_purple_chefsdiaryswitchfoodgrou_2.visible = net.mcreator.omnichef.procedures.ShowSelectedDiaryFoodGroupProcedure.execute(entity, "foods");
		this.image_bookmark_tier_0_2.visible = net.mcreator.omnichef.procedures.ShowSelectedDiaryTierProcedure.execute(entity, 0.0);
		this.image_bookmark_tier_1_2.visible = net.mcreator.omnichef.procedures.ShowSelectedDiaryTierProcedure.execute(entity, 1.0);
		this.image_bookmark_tier_2_2.visible = net.mcreator.omnichef.procedures.ShowSelectedDiaryTierProcedure.execute(entity, 2.0);
		this.image_bookmark_tier_3_2.visible = net.mcreator.omnichef.procedures.ShowSelectedDiaryTierProcedure.execute(entity, 3.0);
		this.image_bookmark_tier_4_2.visible = net.mcreator.omnichef.procedures.ShowSelectedDiaryTierProcedure.execute(entity, 4.0);
		this.image_bookmark_tier_5_2.visible = net.mcreator.omnichef.procedures.ShowSelectedDiaryTierProcedure.execute(entity, 5.0);
		this.image_bookmark_tier_6_2.visible = net.mcreator.omnichef.procedures.ShowSelectedDiaryTierProcedure.execute(entity, 6.0);
		this.image_bookmark_tier_7_2.visible = net.mcreator.omnichef.procedures.ShowSelectedDiaryTierProcedure.execute(entity, 7.0);
		this.image_bookmark_tier_8_2.visible = net.mcreator.omnichef.procedures.ShowSelectedDiaryTierProcedure.execute(entity, 8.0);
		this.image_bookmark_tier_9_2.visible = net.mcreator.omnichef.procedures.ShowSelectedDiaryTierProcedure.execute(entity, 9.0);
		this.button_bookmark_magenta_chefsdiarychangefoodfilt.visible = net.mcreator.omnichef.procedures.ShowSelectedDiaryFoodFilterProcedure.execute(entity, 0.0);
		this.button_bookmark_orange_chefsdiarychangefoodfilt.visible = net.mcreator.omnichef.procedures.ShowSelectedDiaryFoodFilterProcedure.execute(entity, 1.0);
		this.button_bookmark_blood_chefsdiarychangefoodfilt.visible = net.mcreator.omnichef.procedures.ShowSelectedDiaryFoodFilterProcedure.execute(entity, 2.0);
		this.button_bookmark_white_chefsdiarychangefoodfilt.visible = net.mcreator.omnichef.procedures.ShowSelectedDiaryFoodFilterProcedure.execute(entity, 3.0);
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

	private net.minecraft.client.gui.components.EditBox guiTools$input0;
}