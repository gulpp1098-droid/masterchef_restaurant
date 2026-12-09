package net.mcreator.omnichef.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;

import net.mcreator.omnichef.network.OmnichefModVariables;

public class ToggleRestaurantTutorialProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		if (entity.getData(OmnichefModVariables.PLAYER_VARIABLES).TutorialActive) {
			{
				OmnichefModVariables.PlayerVariables _vars = entity.getData(OmnichefModVariables.PLAYER_VARIABLES);
				_vars.TutorialActive = false;
				_vars.markSyncDirty();
			}
		} else {
			if (entity.getData(OmnichefModVariables.PLAYER_VARIABLES).TutorialStep == 0) {
				{
					OmnichefModVariables.PlayerVariables _vars = entity.getData(OmnichefModVariables.PLAYER_VARIABLES);
					_vars.TutorialStep = 1;
					_vars.markSyncDirty();
				}
			}
			{
				OmnichefModVariables.PlayerVariables _vars = entity.getData(OmnichefModVariables.PLAYER_VARIABLES);
				_vars.TutorialActive = true;
				_vars.markSyncDirty();
			}
			CheckExistingTutorialProgressProcedure.execute(world, entity);
		}
	}
}