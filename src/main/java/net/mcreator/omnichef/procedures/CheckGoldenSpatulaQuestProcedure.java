package net.mcreator.omnichef.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;

import net.mcreator.omnichef.network.OmnichefModVariables;

public class CheckGoldenSpatulaQuestProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		if (!world.isClientSide()) {
			if (entity.getData(OmnichefModVariables.PLAYER_VARIABLES).TutorialActive) {
				if (entity.getData(OmnichefModVariables.PLAYER_VARIABLES).TutorialStep == 1) {
					CompleteTutorialStepProcedure.execute(entity, 1);
					CheckExistingTutorialProgressProcedure.execute(world, entity);
				}
			}
		}
	}
}