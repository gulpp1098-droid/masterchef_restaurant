package net.mcreator.omnichef.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.client.Minecraft;

import net.mcreator.omnichef.client.toasts.IngredientDiscoveryToast;
import net.mcreator.omnichef.client.toasts.FoodDiscoveryToast;

public class DiscoveryToastReceivedByClientProcedure {
	public static void execute(LevelAccessor world, String inboundString) {
		if (inboundString == null)
			return;
		if (!world.isClientSide()) {
			if ((inboundString).equals("INGREDIENT")) {
				Minecraft.getInstance().getToasts().addToast(new IngredientDiscoveryToast());
			} else if ((inboundString).equals("FOOD")) {
				Minecraft.getInstance().getToasts().addToast(new FoodDiscoveryToast());
			}
		}
	}
}