package net.mcreator.omnichef.client.gui;

import net.minecraft.world.level.Level;
import net.minecraft.world.item.Items;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.GuiGraphics;

import net.mcreator.omnichef.world.inventory.ChefsDiaryFoodGUIMenu;
import net.mcreator.omnichef.init.OmnichefModScreens;

import com.mojang.blaze3d.systems.RenderSystem;

public class ChefsDiaryFoodGUIScreen extends AbstractContainerScreen<ChefsDiaryFoodGUIMenu> implements OmnichefModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private static final ResourceLocation BACKGROUND = ResourceLocation.parse("omnichef:textures/screens/chefs_diary_food_gui.png");
	private static final ResourceLocation IMAGE_0 = ResourceLocation.parse("omnichef:textures/screens/chefsdiary2.png");

	public ChefsDiaryFoodGUIScreen(ChefsDiaryFoodGUIMenu container, Inventory inventory, Component text) {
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
	}

	@Override
	protected void renderBg(GuiGraphics guiGraphics, float partialTicks, int mouseX, int mouseY) {
		RenderSystem.setShaderColor(1, 1, 1, 1);
		RenderSystem.enableBlend();
		RenderSystem.defaultBlendFunc();
		guiTools$alphaBlit(guiGraphics, BACKGROUND, this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight, this.imageWidth, this.imageHeight);
		guiTools$orderedLayers : {
			guiTools$alphaBlit(guiGraphics, IMAGE_0, this.leftPos + -178, this.topPos + -124, 0, 0, 340, 230, 340, 230);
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
			if (yellow_bookmark.visible) {
				net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_yellow.png");
				net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
				net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
				boolean guiTools$mouseOverButton = mouseX >= yellow_bookmark.getX() && mouseY >= yellow_bookmark.getY() && mouseX < yellow_bookmark.getX() + 35 && mouseY < yellow_bookmark.getY() + 26;
				boolean guiTools$mousePressed = guiTools$mouseOverButton
						&& org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
				net.minecraft.resources.ResourceLocation buttonTexture = guiTools$mousePressed ? guiTools$pressedTexture : guiTools$mouseOverButton ? guiTools$hoveredTexture : guiTools$normalTexture;
				guiTools$alphaBlit(guiGraphics, buttonTexture, yellow_bookmark.getX(), yellow_bookmark.getY(), 0, 0, 35, 26, 35, 26);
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
					guiTools$alphaBlit(guiGraphics, guiTools$image, this.leftPos + 149 + guiTools$xOffset, this.topPos + -68 + guiTools$yOffset, 0, 0, guiTools$visibleWidth, guiTools$visibleHeight, 18, 18);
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
			if (enhanced_image_button_bookmark_cyan.visible) {
				net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_cyan.png");
				net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
				net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
				boolean guiTools$mouseOverButton = mouseX >= enhanced_image_button_bookmark_cyan.getX() && mouseY >= enhanced_image_button_bookmark_cyan.getY() && mouseX < enhanced_image_button_bookmark_cyan.getX() + 35
						&& mouseY < enhanced_image_button_bookmark_cyan.getY() + 26;
				boolean guiTools$mousePressed = guiTools$mouseOverButton
						&& org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
				net.minecraft.resources.ResourceLocation buttonTexture = guiTools$mousePressed ? guiTools$pressedTexture : guiTools$mouseOverButton ? guiTools$hoveredTexture : guiTools$normalTexture;
				guiTools$alphaBlit(guiGraphics, buttonTexture, enhanced_image_button_bookmark_cyan.getX(), enhanced_image_button_bookmark_cyan.getY(), 0, 0, 35, 26, 35, 26);
			}
			if (enhanced_image_button_bookmark_cyan_copy.visible) {
				net.minecraft.resources.ResourceLocation guiTools$normalTexture = net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_purple.png");
				net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
				net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
				boolean guiTools$mouseOverButton = mouseX >= enhanced_image_button_bookmark_cyan_copy.getX() && mouseY >= enhanced_image_button_bookmark_cyan_copy.getY() && mouseX < enhanced_image_button_bookmark_cyan_copy.getX() + 35
						&& mouseY < enhanced_image_button_bookmark_cyan_copy.getY() + 26;
				boolean guiTools$mousePressed = guiTools$mouseOverButton
						&& org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
				net.minecraft.resources.ResourceLocation buttonTexture = guiTools$mousePressed ? guiTools$pressedTexture : guiTools$mouseOverButton ? guiTools$hoveredTexture : guiTools$normalTexture;
				guiTools$alphaBlit(guiGraphics, buttonTexture, enhanced_image_button_bookmark_cyan_copy.getX(), enhanced_image_button_bookmark_cyan_copy.getY(), 0, 0, 35, 26, 35, 26);
			}
			guiTools$itemDisplay0 : {
				if (!(true))
					break guiTools$itemDisplay0;
				net.minecraft.world.item.ItemStack guiTools$displayStack0 = menu.getMenuState(3, "0", new net.minecraft.world.item.ItemStack(Items.WHEAT, 1));
				if (guiTools$displayStack0 == null || guiTools$displayStack0.isEmpty())
					break guiTools$itemDisplay0;
				boolean guiTools$displayMasked0 = false;
				guiGraphics.pose().pushPose();
				try {
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + -178), (1.0F - 1.0f) * (this.topPos + -96), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					guiGraphics.renderFakeItem(guiTools$displayStack0, this.leftPos + -178, this.topPos + -96);
				} finally {
					guiGraphics.pose().popPose();
				}
			}
			guiTools$itemDisplay1 : {
				if (!(true))
					break guiTools$itemDisplay1;
				net.minecraft.world.item.ItemStack guiTools$displayStack1 = menu.getMenuState(3, "0", new net.minecraft.world.item.ItemStack(Items.RABBIT_STEW, 1));
				if (guiTools$displayStack1 == null || guiTools$displayStack1.isEmpty())
					break guiTools$itemDisplay1;
				boolean guiTools$displayMasked1 = false;
				guiGraphics.pose().pushPose();
				try {
					guiGraphics.pose().translate((1.0F - 1.0f) * (this.leftPos + -178), (1.0F - 1.0f) * (this.topPos + -67), 0.0F);
					guiGraphics.pose().scale(1.0f, 1.0f, 1.0F);
					guiGraphics.renderFakeItem(guiTools$displayStack1, this.leftPos + -178, this.topPos + -67);
				} finally {
					guiGraphics.pose().popPose();
				}
			}
			guiTools$advancedImage0 : {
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
			guiTools$advancedImage1 : {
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
			guiTools$advancedImage2 : {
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
			guiTools$advancedImage3 : {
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
			guiTools$advancedImage4 : {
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
			guiTools$advancedImage5 : {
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
			guiTools$advancedImage6 : {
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
			guiTools$advancedImage7 : {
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
			guiTools$advancedImage8 : {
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
			guiTools$advancedImage9 : {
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
		guiGraphics.drawString(this.font, Component.translatable("gui.omnichef.chefs_diary_food_gui.label_food_wip"), -145, -98, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.omnichef.chefs_diary_food_gui.label_food_wip_copy"), 4, -98, -12829636, false);
		this.guiTools$renderMultilineLabel(guiGraphics,
				menu.getMenuState(0, "gui_tools:multiline:multiline_label_food_is_categoried_into_multiple",
						"I have started sorting every dish I know by how demanding it is to prepare. Simple ingredients and quick meals belong in the lower tiers, while recipes with more ingredients and preparation steps sit higher. "),
				-145, -87, 130, 155, (0xFF000000 | (menu.getMenuState(2, "gui_tools:text_color:multiline_label_food_is_categoried_into_multiple", 3947580.0).intValue() & 0xFFFFFF)), false, 1.00F, 0, 0);
		this.guiTools$renderMultilineLabel(guiGraphics, menu.getMenuState(0, "gui_tools:multiline:multiline_label_highertier_food_also_provides_m", "Every recipe I have discovered, filed neatly for once."), 4, -87, 130, 40,
				(0xFF000000 | (menu.getMenuState(2, "gui_tools:text_color:multiline_label_highertier_food_also_provides_m", 3947580.0).intValue() & 0xFFFFFF)), false, 1.00F, 0, 0);
	}

	@Override
	public void init() {
		super.init();
		red_bookmark = new net.minecraft.client.gui.components.ImageButton(this.leftPos + 140, this.topPos + -101, 35, 26, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_red.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_red.png")), e -> {
					int x = ChefsDiaryFoodGUIScreen.this.x;
					int y = ChefsDiaryFoodGUIScreen.this.y;
					if (true) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodGUIButtonMessage(0, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodGUIButtonMessage.handleButtonAction(entity, 0, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
				// Rendered manually in the ordered GUI layer block.
			}
		};
		this.addRenderableWidget(red_bookmark);
		yellow_bookmark = new net.minecraft.client.gui.components.ImageButton(this.leftPos + 140, this.topPos + -72, 35, 26, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_yellow.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_yellow.png")), e -> {
					int x = ChefsDiaryFoodGUIScreen.this.x;
					int y = ChefsDiaryFoodGUIScreen.this.y;
					if (true) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodGUIButtonMessage(1, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodGUIButtonMessage.handleButtonAction(entity, 1, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
				// Rendered manually in the ordered GUI layer block.
			}
		};
		this.addRenderableWidget(yellow_bookmark);
		green_bookmark = new net.minecraft.client.gui.components.ImageButton(this.leftPos + 140, this.topPos + -43, 35, 26, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_green.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_green.png")), e -> {
					int x = ChefsDiaryFoodGUIScreen.this.x;
					int y = ChefsDiaryFoodGUIScreen.this.y;
					if (true) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodGUIButtonMessage(2, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodGUIButtonMessage.handleButtonAction(entity, 2, x, y, z);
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
					int x = ChefsDiaryFoodGUIScreen.this.x;
					int y = ChefsDiaryFoodGUIScreen.this.y;
					if (true) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodGUIButtonMessage(3, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodGUIButtonMessage.handleButtonAction(entity, 3, x, y, z);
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
					int x = ChefsDiaryFoodGUIScreen.this.x;
					int y = ChefsDiaryFoodGUIScreen.this.y;
					if (true) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodGUIButtonMessage(4, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodGUIButtonMessage.handleButtonAction(entity, 4, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
				// Rendered manually in the ordered GUI layer block.
			}
		};
		this.addRenderableWidget(blue_bookmark);
		enhanced_image_button_bookmark_cyan = new net.minecraft.client.gui.components.ImageButton(this.leftPos + -189, this.topPos + -101, 35, 26, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_cyan.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_cyan.png")), e -> {
					int x = ChefsDiaryFoodGUIScreen.this.x;
					int y = ChefsDiaryFoodGUIScreen.this.y;
					if (true) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodGUIButtonMessage(5, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodGUIButtonMessage.handleButtonAction(entity, 5, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
				// Rendered manually in the ordered GUI layer block.
			}
		};
		this.addRenderableWidget(enhanced_image_button_bookmark_cyan);
		enhanced_image_button_bookmark_cyan_copy = new net.minecraft.client.gui.components.ImageButton(this.leftPos + -189, this.topPos + -72, 35, 26, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_purple.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_purple.png")), e -> {
					int x = ChefsDiaryFoodGUIScreen.this.x;
					int y = ChefsDiaryFoodGUIScreen.this.y;
					if (true) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodGUIButtonMessage(6, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodGUIButtonMessage.handleButtonAction(entity, 6, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
				// Rendered manually in the ordered GUI layer block.
			}
		};
		this.addRenderableWidget(enhanced_image_button_bookmark_cyan_copy);
		image_bookmark_tier_0 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + -167, this.topPos + -40, 13, 11, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png")), e -> {
					int x = ChefsDiaryFoodGUIScreen.this.x;
					int y = ChefsDiaryFoodGUIScreen.this.y;
					if (net.mcreator.omnichef.procedures.ShowDiaryTierProcedure.execute(entity, 0.0)) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodGUIButtonMessage(7, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodGUIButtonMessage.handleButtonAction(entity, 7, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(image_bookmark_tier_0);
		image_bookmark_tier_1 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + -167, this.topPos + -29, 13, 11, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png")), e -> {
					int x = ChefsDiaryFoodGUIScreen.this.x;
					int y = ChefsDiaryFoodGUIScreen.this.y;
					if (net.mcreator.omnichef.procedures.ShowDiaryTierProcedure.execute(entity, 1.0)) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodGUIButtonMessage(8, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodGUIButtonMessage.handleButtonAction(entity, 8, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(image_bookmark_tier_1);
		image_bookmark_tier_2 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + -167, this.topPos + -18, 13, 11, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png")), e -> {
					int x = ChefsDiaryFoodGUIScreen.this.x;
					int y = ChefsDiaryFoodGUIScreen.this.y;
					if (net.mcreator.omnichef.procedures.ShowDiaryTierProcedure.execute(entity, 2.0)) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodGUIButtonMessage(9, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodGUIButtonMessage.handleButtonAction(entity, 9, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(image_bookmark_tier_2);
		image_bookmark_tier_3 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + -167, this.topPos + -7, 13, 11, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png")), e -> {
					int x = ChefsDiaryFoodGUIScreen.this.x;
					int y = ChefsDiaryFoodGUIScreen.this.y;
					if (net.mcreator.omnichef.procedures.ShowDiaryTierProcedure.execute(entity, 3.0)) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodGUIButtonMessage(10, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodGUIButtonMessage.handleButtonAction(entity, 10, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(image_bookmark_tier_3);
		image_bookmark_tier_4 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + -167, this.topPos + 4, 13, 11, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png")), e -> {
					int x = ChefsDiaryFoodGUIScreen.this.x;
					int y = ChefsDiaryFoodGUIScreen.this.y;
					if (net.mcreator.omnichef.procedures.ShowDiaryTierProcedure.execute(entity, 4.0)) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodGUIButtonMessage(11, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodGUIButtonMessage.handleButtonAction(entity, 11, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(image_bookmark_tier_4);
		image_bookmark_tier_5 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + -167, this.topPos + 15, 13, 11, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png")), e -> {
					int x = ChefsDiaryFoodGUIScreen.this.x;
					int y = ChefsDiaryFoodGUIScreen.this.y;
					if (net.mcreator.omnichef.procedures.ShowDiaryTierProcedure.execute(entity, 5.0)) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodGUIButtonMessage(12, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodGUIButtonMessage.handleButtonAction(entity, 12, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(image_bookmark_tier_5);
		image_bookmark_tier_6 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + -167, this.topPos + 26, 13, 11, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png")), e -> {
					int x = ChefsDiaryFoodGUIScreen.this.x;
					int y = ChefsDiaryFoodGUIScreen.this.y;
					if (net.mcreator.omnichef.procedures.ShowDiaryTierProcedure.execute(entity, 6.0)) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodGUIButtonMessage(13, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodGUIButtonMessage.handleButtonAction(entity, 13, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(image_bookmark_tier_6);
		image_bookmark_tier_7 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + -167, this.topPos + 37, 13, 11, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png")), e -> {
					int x = ChefsDiaryFoodGUIScreen.this.x;
					int y = ChefsDiaryFoodGUIScreen.this.y;
					if (net.mcreator.omnichef.procedures.ShowDiaryTierProcedure.execute(entity, 7.0)) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodGUIButtonMessage(14, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodGUIButtonMessage.handleButtonAction(entity, 14, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(image_bookmark_tier_7);
		image_bookmark_tier_8 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + -167, this.topPos + 48, 13, 11, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png")), e -> {
					int x = ChefsDiaryFoodGUIScreen.this.x;
					int y = ChefsDiaryFoodGUIScreen.this.y;
					if (net.mcreator.omnichef.procedures.ShowDiaryTierProcedure.execute(entity, 8.0)) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodGUIButtonMessage(15, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodGUIButtonMessage.handleButtonAction(entity, 15, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(image_bookmark_tier_8);
		image_bookmark_tier_9 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + -167, this.topPos + 59, 13, 11, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/bookmark_tier.png")), e -> {
					int x = ChefsDiaryFoodGUIScreen.this.x;
					int y = ChefsDiaryFoodGUIScreen.this.y;
					if (net.mcreator.omnichef.procedures.ShowDiaryTierProcedure.execute(entity, 9.0)) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.ChefsDiaryFoodGUIButtonMessage(16, x, y, z));
						net.mcreator.omnichef.network.ChefsDiaryFoodGUIButtonMessage.handleButtonAction(entity, 16, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
			}
		};
		this.addRenderableWidget(image_bookmark_tier_9);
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

	private static final boolean guiTools$enhancedImageButton = true;
	private net.minecraft.client.gui.components.ImageButton red_bookmark;
	private net.minecraft.client.gui.components.ImageButton yellow_bookmark;
	private net.minecraft.client.gui.components.ImageButton green_bookmark;
	private net.minecraft.client.gui.components.ImageButton gray_bookmark;
	private net.minecraft.client.gui.components.ImageButton blue_bookmark;
	private net.minecraft.client.gui.components.ImageButton enhanced_image_button_bookmark_cyan;
	private net.minecraft.client.gui.components.ImageButton enhanced_image_button_bookmark_cyan_copy;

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

	@Override
	protected void containerTick() {
		super.containerTick();
		this.image_bookmark_tier_0.visible = net.mcreator.omnichef.procedures.ShowDiaryTierProcedure.execute(entity, 0.0);
		this.image_bookmark_tier_1.visible = net.mcreator.omnichef.procedures.ShowDiaryTierProcedure.execute(entity, 1.0);
		this.image_bookmark_tier_2.visible = net.mcreator.omnichef.procedures.ShowDiaryTierProcedure.execute(entity, 2.0);
		this.image_bookmark_tier_3.visible = net.mcreator.omnichef.procedures.ShowDiaryTierProcedure.execute(entity, 3.0);
		this.image_bookmark_tier_4.visible = net.mcreator.omnichef.procedures.ShowDiaryTierProcedure.execute(entity, 4.0);
		this.image_bookmark_tier_5.visible = net.mcreator.omnichef.procedures.ShowDiaryTierProcedure.execute(entity, 5.0);
		this.image_bookmark_tier_6.visible = net.mcreator.omnichef.procedures.ShowDiaryTierProcedure.execute(entity, 6.0);
		this.image_bookmark_tier_7.visible = net.mcreator.omnichef.procedures.ShowDiaryTierProcedure.execute(entity, 7.0);
		this.image_bookmark_tier_8.visible = net.mcreator.omnichef.procedures.ShowDiaryTierProcedure.execute(entity, 8.0);
		this.image_bookmark_tier_9.visible = net.mcreator.omnichef.procedures.ShowDiaryTierProcedure.execute(entity, 9.0);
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