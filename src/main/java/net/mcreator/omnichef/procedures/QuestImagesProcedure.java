package net.mcreator.omnichef.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.omnichef.network.OmnichefModVariables;

public class QuestImagesProcedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		if (entity.getData(OmnichefModVariables.PLAYER_VARIABLES).TutorialStep == 1) {
			return "spatula_icon.png";
		} else if (entity.getData(OmnichefModVariables.PLAYER_VARIABLES).TutorialStep == 2) {
			return "openrestaurant_icon.png";
		} else if (entity.getData(OmnichefModVariables.PLAYER_VARIABLES).TutorialStep == 3) {
			return "localization_icon.png";
		} else if (entity.getData(OmnichefModVariables.PLAYER_VARIABLES).TutorialStep == 4) {
			return "reception_item.png";
		} else if (entity.getData(OmnichefModVariables.PLAYER_VARIABLES).TutorialStep == 5) {
			return "servicetable_icon.png";
		} else if (entity.getData(OmnichefModVariables.PLAYER_VARIABLES).TutorialStep == 6) {
			return "menu_small_icon.png";
		} else if (entity.getData(OmnichefModVariables.PLAYER_VARIABLES).TutorialStep == 7) {
			return "flour.png";
		} else if (entity.getData(OmnichefModVariables.PLAYER_VARIABLES).TutorialStep == 8) {
			return "preparationstation_tier0.png";
		} else if (entity.getData(OmnichefModVariables.PLAYER_VARIABLES).TutorialStep == 9) {
			return "open_icon.png";
		} else if (entity.getData(OmnichefModVariables.PLAYER_VARIABLES).TutorialStep == 10) {
			return "marker_icon.png";
		}
		return "questionmark_icon.png";
	}
}