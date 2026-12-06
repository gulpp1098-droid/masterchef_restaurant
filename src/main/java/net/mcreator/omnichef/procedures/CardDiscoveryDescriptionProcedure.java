package net.mcreator.omnichef.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.omnichef.network.OmnichefModVariables;

public class CardDiscoveryDescriptionProcedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		if ((entity.getData(OmnichefModVariables.PLAYER_VARIABLES).FoodUnlockGroup).equals("FOOD")) {
			return "Choose a dish to add to your restaurant's available recipes.";
		}
		return "Choose an ingredient to expand your available recipes.";
	}
}