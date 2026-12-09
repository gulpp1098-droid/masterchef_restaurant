package net.mcreator.omnichef.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.omnichef.network.OmnichefModVariables;

public class QuestInfosProcedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		if (entity.getData(OmnichefModVariables.PLAYER_VARIABLES).TutorialStep == 1) {
			return "Craft golden spatula with iron and gold.";
		} else if (entity.getData(OmnichefModVariables.PLAYER_VARIABLES).TutorialStep == 2) {
			return "Right-click with golden spatula in your hand and create restaurant.";
		} else if (entity.getData(OmnichefModVariables.PLAYER_VARIABLES).TutorialStep == 3) {
			return "Use again golden spatula to select area.";
		} else if (entity.getData(OmnichefModVariables.PLAYER_VARIABLES).TutorialStep == 4) {
			return "Craft reception and place it down in restaurant area.";
		} else if (entity.getData(OmnichefModVariables.PLAYER_VARIABLES).TutorialStep == 5) {
			return "Craft service table and chair and place it in restaurant area.";
		} else if (entity.getData(OmnichefModVariables.PLAYER_VARIABLES).TutorialStep == 6) {
			return "Open your menu from your inventory.";
		} else if (entity.getData(OmnichefModVariables.PLAYER_VARIABLES).TutorialStep == 7) {
			return "Collect some ingredients from your incoming menu.";
		} else if (entity.getData(OmnichefModVariables.PLAYER_VARIABLES).TutorialStep == 8) {
			return "Place down preparation station. It does not have to be inside restaurant area.";
		} else if (entity.getData(OmnichefModVariables.PLAYER_VARIABLES).TutorialStep == 9) {
			return "Use your golden spatula once again between 6.00-15.00 and open restaurant.";
		} else if (entity.getData(OmnichefModVariables.PLAYER_VARIABLES).TutorialStep == 10) {
			return "Wait until client spawn, take their order and serve them meal.";
		}
		return "???";
	}
}