package net.mcreator.omnichef.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.omnichef.network.OmnichefModVariables;

public class CardDiscoveryTitleProcedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		if ((entity.getData(OmnichefModVariables.PLAYER_VARIABLES).FoodUnlockGroup).equals("FOOD")) {
			return "New Food Discovery!";
		}
		return "New Ingredient Discovery!";
	}
}