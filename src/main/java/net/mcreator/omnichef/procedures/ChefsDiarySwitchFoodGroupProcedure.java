package net.mcreator.omnichef.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;

import net.mcreator.omnichef.network.OmnichefModVariables;
import net.mcreator.omnichef.init.OmnichefModMenus;

public class ChefsDiarySwitchFoodGroupProcedure {
	public static void execute(LevelAccessor world, Entity entity, String groupName) {
		if (entity == null || groupName == null)
			return;
		if (!world.isClientSide()) {
			{
				OmnichefModVariables.PlayerVariables _vars = entity.getData(OmnichefModVariables.PLAYER_VARIABLES);
				_vars.DiaryFoodGroup = groupName;
				_vars.DiaryFoodTier = 0;
				_vars.DiaryFoodPage = 0;
				_vars.DiaryFoodFilter = 0;
				_vars.DiaryFoodSearch = "";
				_vars.markSyncDirty();
			}
			if (entity instanceof Player _guiToolsInputPlayer1 && _guiToolsInputPlayer1.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsInputMenu1) {
				_guiToolsInputMenu1.sendMenuStateUpdate(_guiToolsInputPlayer1, 0, "gui_tools:input:" + java.util.Objects.toString("input_search", ""), java.util.Objects.toString("", ""), true);
			}
			FillChefsDiaryFoodTierProcedure.execute(world, entity);
		}
	}
}