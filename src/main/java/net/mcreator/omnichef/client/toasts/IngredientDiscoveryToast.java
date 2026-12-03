package net.mcreator.omnichef.client.toasts;

import org.jetbrains.annotations.NotNull;

import net.minecraft.world.level.entity.Visibility;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.gui.components.toasts.Toast;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.Font;

public class IngredientDiscoveryToast implements Toast {
	private Toast.Visibility wantedVisibility = Toast.Visibility.HIDE;
	private static final ResourceLocation BACKGROUND_SPRITE = ResourceLocation.withDefaultNamespace("toast/recipe");
	private static final ResourceLocation ICON_SPRITE = ResourceLocation.parse("omnichef:textures/screens/base_icon.png");
	private static final Component TITLE_TEXT = Component.translatable("toasts.omnichef.ingredient_discovery.title");
	private static final Component DESCRIPTION_TEXT = Component.translatable("toasts.omnichef.ingredient_discovery.description");
	private static final int DEFAULT_TIME = 5000;
	private final double displayTime;
	private final ResourceLocation icon;

	public IngredientDiscoveryToast() {
		this(DEFAULT_TIME, ICON_SPRITE);
	}

	public IngredientDiscoveryToast(double time) {
		this(time, ICON_SPRITE);
	}

	public IngredientDiscoveryToast(double displayTime, ResourceLocation icon) {
		this.displayTime = displayTime;
		this.icon = icon;
	}

	@Override
	public @NotNull Visibility getWantedVisibility() {
		return wantedVisibility;
	}

	@Override
	public void update(@NotNull ToastManager toastManager, long lastChanged) {
		double totalMS = (double) displayTime * toastManager.getNotificationDisplayTimeMultiplier();
		this.wantedVisibility = (double) lastChanged <= totalMS ? Toast.Visibility.SHOW : Toast.Visibility.HIDE;
	}

	@Override
	public void render(GuiGraphics guiGraphics, @NotNull Font font, long l) {
		guiGraphics.blitSprite(RenderType::guiTextured, BACKGROUND_SPRITE, 0, 0, this.width(), this.height());
		guiGraphics.blit(RenderType::guiTextured, icon, 6, 6, 0, 0, 20, 20, 20, 20);
		guiGraphics.drawString(font, TITLE_TEXT, 30, 7, -11534256, false);
		guiGraphics.drawString(font, DESCRIPTION_TEXT, 30, 18, -16777216, false);
	}
}