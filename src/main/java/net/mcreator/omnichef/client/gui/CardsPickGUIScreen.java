package net.mcreator.omnichef.client.gui;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.GuiGraphics;

import net.mcreator.omnichef.world.inventory.CardsPickGUIMenu;
import net.mcreator.omnichef.init.OmnichefModScreens;

import com.mojang.blaze3d.systems.RenderSystem;

public class CardsPickGUIScreen extends AbstractContainerScreen<CardsPickGUIMenu> implements OmnichefModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private static final ResourceLocation BACKGROUND = ResourceLocation.parse("omnichef:textures/screens/cards_pick_gui.png");

	public CardsPickGUIScreen(CardsPickGUIMenu container, Inventory inventory, Component text) {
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
		guiTools$itemDisplayTooltips : {
			guiTools$itemDisplayTooltip0 : {
				if (!(true))
					break guiTools$itemDisplayTooltip0;
				if (mouseX < this.leftPos + -117 || mouseX >= this.leftPos + -85 || mouseY < this.topPos + -25 || mouseY >= this.topPos + 7)
					break guiTools$itemDisplayTooltip0;
				boolean guiTools$displayMasked0 = false;
				if (guiTools$displayMasked0)
					break guiTools$itemDisplayTooltip0;
				net.minecraft.world.item.ItemStack guiTools$tooltipStack0 = menu.getMenuState(3, "0", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$tooltipStack0 == null || guiTools$tooltipStack0.isEmpty())
					break guiTools$itemDisplayTooltip0;
				guiGraphics.renderTooltip(font, guiTools$tooltipStack0, mouseX, mouseY);
			}
			guiTools$itemDisplayTooltip1 : {
				if (!(true))
					break guiTools$itemDisplayTooltip1;
				if (mouseX < this.leftPos + -7 || mouseX >= this.leftPos + 25 || mouseY < this.topPos + -24 || mouseY >= this.topPos + 8)
					break guiTools$itemDisplayTooltip1;
				boolean guiTools$displayMasked1 = false;
				if (guiTools$displayMasked1)
					break guiTools$itemDisplayTooltip1;
				net.minecraft.world.item.ItemStack guiTools$tooltipStack1 = menu.getMenuState(3, "1", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$tooltipStack1 == null || guiTools$tooltipStack1.isEmpty())
					break guiTools$itemDisplayTooltip1;
				guiGraphics.renderTooltip(font, guiTools$tooltipStack1, mouseX, mouseY);
			}
			guiTools$itemDisplayTooltip2 : {
				if (!(true))
					break guiTools$itemDisplayTooltip2;
				if (mouseX < this.leftPos + 103 || mouseX >= this.leftPos + 135 || mouseY < this.topPos + -24 || mouseY >= this.topPos + 8)
					break guiTools$itemDisplayTooltip2;
				boolean guiTools$displayMasked2 = false;
				if (guiTools$displayMasked2)
					break guiTools$itemDisplayTooltip2;
				net.minecraft.world.item.ItemStack guiTools$tooltipStack2 = menu.getMenuState(3, "2", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$tooltipStack2 == null || guiTools$tooltipStack2.isEmpty())
					break guiTools$itemDisplayTooltip2;
				guiGraphics.renderTooltip(font, guiTools$tooltipStack2, mouseX, mouseY);
			}
		}
	}

	@Override
	protected void renderBg(GuiGraphics guiGraphics, float partialTicks, int mouseX, int mouseY) {
		RenderSystem.setShaderColor(1, 1, 1, 1);
		RenderSystem.enableBlend();
		RenderSystem.defaultBlendFunc();
		guiTools$alphaBlit(guiGraphics, BACKGROUND, this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight, this.imageWidth, this.imageHeight);
		RenderSystem.disableBlend();
		guiTools$orderedLayers : {
			if (enhanced_image_button_cardbigtier0.visible) {
				net.minecraft.resources.ResourceLocation guiTools$normalTexture = guiTools$buttonTexture(java.util.Objects.toString(net.mcreator.omnichef.procedures.Card1TextureReturnProcedure.execute(entity), ""),
						net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/card-big-tier0.png"));
				net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
				net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
				boolean guiTools$mouseOverButton = mouseX >= enhanced_image_button_cardbigtier0.getX() && mouseY >= enhanced_image_button_cardbigtier0.getY() && mouseX < enhanced_image_button_cardbigtier0.getX() + 64
						&& mouseY < enhanced_image_button_cardbigtier0.getY() + 64;
				boolean guiTools$mousePressed = guiTools$mouseOverButton
						&& org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
				net.minecraft.resources.ResourceLocation buttonTexture = guiTools$mousePressed ? guiTools$pressedTexture : guiTools$mouseOverButton ? guiTools$hoveredTexture : guiTools$normalTexture;
				guiTools$alphaBlit(guiGraphics, buttonTexture, enhanced_image_button_cardbigtier0.getX(), enhanced_image_button_cardbigtier0.getY(), 0, 0, 64, 64, 64, 64);
			}
			if (enhanced_image_button_cardbigtier1.visible) {
				net.minecraft.resources.ResourceLocation guiTools$normalTexture = guiTools$buttonTexture(java.util.Objects.toString(net.mcreator.omnichef.procedures.Card2TextureReturnProcedure.execute(entity), ""),
						net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/card-big-tier0.png"));
				net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
				net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
				boolean guiTools$mouseOverButton = mouseX >= enhanced_image_button_cardbigtier1.getX() && mouseY >= enhanced_image_button_cardbigtier1.getY() && mouseX < enhanced_image_button_cardbigtier1.getX() + 64
						&& mouseY < enhanced_image_button_cardbigtier1.getY() + 64;
				boolean guiTools$mousePressed = guiTools$mouseOverButton
						&& org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
				net.minecraft.resources.ResourceLocation buttonTexture = guiTools$mousePressed ? guiTools$pressedTexture : guiTools$mouseOverButton ? guiTools$hoveredTexture : guiTools$normalTexture;
				guiTools$alphaBlit(guiGraphics, buttonTexture, enhanced_image_button_cardbigtier1.getX(), enhanced_image_button_cardbigtier1.getY(), 0, 0, 64, 64, 64, 64);
			}
			if (enhanced_image_button_cardbigtier2.visible) {
				net.minecraft.resources.ResourceLocation guiTools$normalTexture = guiTools$buttonTexture(java.util.Objects.toString(net.mcreator.omnichef.procedures.Card3TextureReturnProcedure.execute(entity), ""),
						net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/card-big-tier0.png"));
				net.minecraft.resources.ResourceLocation guiTools$hoveredTexture = guiTools$normalTexture;
				net.minecraft.resources.ResourceLocation guiTools$pressedTexture = guiTools$hoveredTexture;
				boolean guiTools$mouseOverButton = mouseX >= enhanced_image_button_cardbigtier2.getX() && mouseY >= enhanced_image_button_cardbigtier2.getY() && mouseX < enhanced_image_button_cardbigtier2.getX() + 64
						&& mouseY < enhanced_image_button_cardbigtier2.getY() + 64;
				boolean guiTools$mousePressed = guiTools$mouseOverButton
						&& org.lwjgl.glfw.GLFW.glfwGetMouseButton(net.minecraft.client.Minecraft.getInstance().getWindow().getWindow(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
				net.minecraft.resources.ResourceLocation buttonTexture = guiTools$mousePressed ? guiTools$pressedTexture : guiTools$mouseOverButton ? guiTools$hoveredTexture : guiTools$normalTexture;
				guiTools$alphaBlit(guiGraphics, buttonTexture, enhanced_image_button_cardbigtier2.getX(), enhanced_image_button_cardbigtier2.getY(), 0, 0, 64, 64, 64, 64);
			}
			guiTools$itemDisplay0 : {
				if (!(true))
					break guiTools$itemDisplay0;
				net.minecraft.world.item.ItemStack guiTools$displayStack0 = menu.getMenuState(3, "0", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$displayStack0 == null || guiTools$displayStack0.isEmpty())
					break guiTools$itemDisplay0;
				boolean guiTools$displayMasked0 = false;
				guiGraphics.pose().pushPose();
				try {
					guiGraphics.pose().translate((1.0F - 2.0f) * (this.leftPos + -117), (1.0F - 2.0f) * (this.topPos + -25), 0.0F);
					guiGraphics.pose().scale(2.0f, 2.0f, 1.0F);
					guiGraphics.renderFakeItem(guiTools$displayStack0, this.leftPos + -117, this.topPos + -25);
				} finally {
					guiGraphics.pose().popPose();
				}
			}
			guiTools$itemDisplay1 : {
				if (!(true))
					break guiTools$itemDisplay1;
				net.minecraft.world.item.ItemStack guiTools$displayStack1 = menu.getMenuState(3, "1", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$displayStack1 == null || guiTools$displayStack1.isEmpty())
					break guiTools$itemDisplay1;
				boolean guiTools$displayMasked1 = false;
				guiGraphics.pose().pushPose();
				try {
					guiGraphics.pose().translate((1.0F - 2.0f) * (this.leftPos + -7), (1.0F - 2.0f) * (this.topPos + -24), 0.0F);
					guiGraphics.pose().scale(2.0f, 2.0f, 1.0F);
					guiGraphics.renderFakeItem(guiTools$displayStack1, this.leftPos + -7, this.topPos + -24);
				} finally {
					guiGraphics.pose().popPose();
				}
			}
			guiTools$itemDisplay2 : {
				if (!(true))
					break guiTools$itemDisplay2;
				net.minecraft.world.item.ItemStack guiTools$displayStack2 = menu.getMenuState(3, "2", net.minecraft.world.item.ItemStack.EMPTY);
				if (guiTools$displayStack2 == null || guiTools$displayStack2.isEmpty())
					break guiTools$itemDisplay2;
				boolean guiTools$displayMasked2 = false;
				guiGraphics.pose().pushPose();
				try {
					guiGraphics.pose().translate((1.0F - 2.0f) * (this.leftPos + 103), (1.0F - 2.0f) * (this.topPos + -24), 0.0F);
					guiGraphics.pose().scale(2.0f, 2.0f, 1.0F);
					guiGraphics.renderFakeItem(guiTools$displayStack2, this.leftPos + 103, this.topPos + -24);
				} finally {
					guiGraphics.pose().popPose();
				}
			}
		}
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
		guiGraphics.drawString(this.font, Component.translatable("gui.omnichef.cards_pick_gui.label_pick_one_of_cards_to_unlock_new"), -90, -60, -1, false);
		if (true)
			guiTools$renderAdvancedText(guiGraphics, this.font,
					menu.getMenuState(0, "gui_tools:multiline:label_your_chosen_dish_may_app", java.util.Objects.toString(net.mcreator.omnichef.procedures.CardDiscoveryDescriptionProcedure.execute(entity), "")), -117, 92, this.leftPos, this.topPos,
					261, 24, (0xFF000000 | (menu.getMenuState(2, "gui_tools:text_color:label_your_chosen_dish_may_app", 16777215.0).intValue() & 0xFFFFFF)), false, 1.0F, true, 0, 2, 0, "");
		if (true)
			guiTools$renderAdvancedText(guiGraphics, this.font, menu.getMenuState(0, "gui_tools:multiline:label_card1inforeturn", java.util.Objects.toString(net.mcreator.omnichef.procedures.Card1InfoReturnProcedure.execute(entity), "")), -148, 38,
					this.leftPos, this.topPos, 92, 22, (0xFF000000 | (menu.getMenuState(2, "gui_tools:text_color:label_card1inforeturn", 16777215.0).intValue() & 0xFFFFFF)), false, 1.0F, true, 0, 2, 0, "");
		if (true)
			guiTools$renderAdvancedText(guiGraphics, this.font, menu.getMenuState(0, "gui_tools:multiline:label_card2inforeturn", java.util.Objects.toString(net.mcreator.omnichef.procedures.Card2InfoReturnProcedure.execute(entity), "")), -36, 38,
					this.leftPos, this.topPos, 92, 22, (0xFF000000 | (menu.getMenuState(2, "gui_tools:text_color:label_card2inforeturn", 16777215.0).intValue() & 0xFFFFFF)), false, 1.0F, true, 0, 2, 0, "");
		if (true)
			guiTools$renderAdvancedText(guiGraphics, this.font, menu.getMenuState(0, "gui_tools:multiline:label_card3inforeturn", java.util.Objects.toString(net.mcreator.omnichef.procedures.Card3InfoReturnProcedure.execute(entity), "")), 75, 38,
					this.leftPos, this.topPos, 92, 22, (0xFF000000 | (menu.getMenuState(2, "gui_tools:text_color:label_card3inforeturn", 16777215.0).intValue() & 0xFFFFFF)), false, 1.0F, true, 0, 2, 0, "");
		if (true)
			guiTools$renderAdvancedText(guiGraphics, this.font,
					menu.getMenuState(0, "gui_tools:sized:label_new_discovery_carddiscoverytitle", java.util.Objects.toString(net.mcreator.omnichef.procedures.CardDiscoveryTitleProcedure.execute(entity), "")), -74, -73, this.leftPos, this.topPos,
					179, 13, (0xFF000000 | (menu.getMenuState(2, "gui_tools:text_color:label_new_discovery_carddiscoverytitle", 16777011.0).intValue() & 0xFFFFFF)), false, 1.0F, true, 0, 2, 0, "");
	}

	@Override
	public void init() {
		super.init();
		enhanced_image_button_cardbigtier0 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + -134, this.topPos + -32, 64, 64, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/card-big-tier0.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/card-big-tier0.png")), e -> {
					int x = CardsPickGUIScreen.this.x;
					int y = CardsPickGUIScreen.this.y;
					if (true) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.CardsPickGUIButtonMessage(0, x, y, z));
						net.mcreator.omnichef.network.CardsPickGUIButtonMessage.handleButtonAction(entity, 0, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
				// Rendered manually in the ordered GUI layer block.
			}
		};
		this.addRenderableWidget(enhanced_image_button_cardbigtier0);
		enhanced_image_button_cardbigtier1 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + -24, this.topPos + -32, 64, 64, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/card-big-tier0.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/card-big-tier0.png")), e -> {
					int x = CardsPickGUIScreen.this.x;
					int y = CardsPickGUIScreen.this.y;
					if (true) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.CardsPickGUIButtonMessage(1, x, y, z));
						net.mcreator.omnichef.network.CardsPickGUIButtonMessage.handleButtonAction(entity, 1, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
				// Rendered manually in the ordered GUI layer block.
			}
		};
		this.addRenderableWidget(enhanced_image_button_cardbigtier1);
		enhanced_image_button_cardbigtier2 = new net.minecraft.client.gui.components.ImageButton(this.leftPos + 86, this.topPos + -33, 64, 64, new net.minecraft.client.gui.components.WidgetSprites(
				net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/card-big-tier0.png"), net.minecraft.resources.ResourceLocation.parse("omnichef:textures/screens/card-big-tier0.png")), e -> {
					int x = CardsPickGUIScreen.this.x;
					int y = CardsPickGUIScreen.this.y;
					if (true) {
						net.neoforged.neoforge.network.PacketDistributor.sendToServer(new net.mcreator.omnichef.network.CardsPickGUIButtonMessage(2, x, y, z));
						net.mcreator.omnichef.network.CardsPickGUIButtonMessage.handleButtonAction(entity, 2, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(net.minecraft.client.gui.GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
				// Rendered manually in the ordered GUI layer block.
			}
		};
		this.addRenderableWidget(enhanced_image_button_cardbigtier2);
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
	private net.minecraft.client.gui.components.ImageButton enhanced_image_button_cardbigtier0;
	private net.minecraft.client.gui.components.ImageButton enhanced_image_button_cardbigtier1;
	private net.minecraft.client.gui.components.ImageButton enhanced_image_button_cardbigtier2;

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