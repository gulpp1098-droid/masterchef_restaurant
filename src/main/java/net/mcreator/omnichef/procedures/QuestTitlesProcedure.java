package net.mcreator.omnichef.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.omnichef.network.OmnichefModVariables;

public class QuestTitlesProcedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		if (entity.getData(OmnichefModVariables.PLAYER_VARIABLES).TutorialStep == 1) {
			return "CRAFT GOLDEN SPATULA";
		} else if (entity.getData(OmnichefModVariables.PLAYER_VARIABLES).TutorialStep == 2) {
			return "CREATE YOUR RESTAURANT";
		} else if (entity.getData(OmnichefModVariables.PLAYER_VARIABLES).TutorialStep == 3) {
			return "CLAIM SPOT FOR RESTAURANT";
		} else if (entity.getData(OmnichefModVariables.PLAYER_VARIABLES).TutorialStep == 4) {
			return "PLACE DOWN RECEPTION";
		} else if (entity.getData(OmnichefModVariables.PLAYER_VARIABLES).TutorialStep == 5) {
			return "SET UP TABLE AND CHAIRS";
		} else if (entity.getData(OmnichefModVariables.PLAYER_VARIABLES).TutorialStep == 6) {
			return "OPEN INCOMING MENU";
		} else if (entity.getData(OmnichefModVariables.PLAYER_VARIABLES).TutorialStep == 7) {
			return "COLLECT INGREDIENTS";
		} else if (entity.getData(OmnichefModVariables.PLAYER_VARIABLES).TutorialStep == 8) {
			return "PLACE DOWN PREPARATION STATION";
		} else if (entity.getData(OmnichefModVariables.PLAYER_VARIABLES).TutorialStep == 9) {
			return "OPEN RESTAURANT";
		} else if (entity.getData(OmnichefModVariables.PLAYER_VARIABLES).TutorialStep == 10) {
			return "PREPARE ORDER FOR CLIENT";
		}
		return "???";
	}
}