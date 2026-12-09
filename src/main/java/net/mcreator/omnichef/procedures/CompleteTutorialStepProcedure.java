package net.mcreator.omnichef.procedures;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.chat.Component;

import net.mcreator.omnichef.network.OmnichefModVariables;

public class CompleteTutorialStepProcedure {
	public static void execute(Entity entity, double completedStep) {
		if (entity == null)
			return;
		if (entity.getData(OmnichefModVariables.PLAYER_VARIABLES).TutorialActive && entity.getData(OmnichefModVariables.PLAYER_VARIABLES).TutorialStep == completedStep) {
			if (completedStep == 10) {
				{
					OmnichefModVariables.PlayerVariables _vars = entity.getData(OmnichefModVariables.PLAYER_VARIABLES);
					_vars.TutorialActive = false;
					_vars.TutorialStep = 1;
					_vars.markSyncDirty();
				}
				if (entity instanceof Player _player && !_player.level().isClientSide())
					_player.displayClientMessage(Component.literal("Tutorial Complete"), false);
			} else {
				{
					OmnichefModVariables.PlayerVariables _vars = entity.getData(OmnichefModVariables.PLAYER_VARIABLES);
					_vars.TutorialStep = entity.getData(OmnichefModVariables.PLAYER_VARIABLES).TutorialStep + 1;
					_vars.markSyncDirty();
				}
			}
		}
	}
}