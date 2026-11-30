package net.mcreator.omnichef.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;

import net.mcreator.omnichef.network.OmnichefModVariables;
import net.mcreator.omnichef.init.OmnichefModMenus;

public class ChefsDiarySearchTickProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		String seachText = "";
		double index = 0;
		boolean fountTier = false;
		com.google.gson.JsonArray foodArray = new com.google.gson.JsonArray();
		if (!world.isClientSide()) {
			seachText = entity instanceof Player _guiToolsInputPlayer1 && _guiToolsInputPlayer1.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsInputMenu1
					? _guiToolsInputMenu1.getMenuState(0, "gui_tools:input:" + java.util.Objects.toString("input_search", ""), "")
					: "";
			if (!(seachText).equals(entity.getData(OmnichefModVariables.PLAYER_VARIABLES).DiaryFoodSearch)) {
				{
					OmnichefModVariables.PlayerVariables _vars = entity.getData(OmnichefModVariables.PLAYER_VARIABLES);
					_vars.DiaryFoodSearch = seachText;
					_vars.DiaryFoodPage = 0;
					_vars.markSyncDirty();
				}
				if (!(seachText).equals("")) {
					while (index < 10 && !fountTier) {
						foodArray = GetFilteredDiaryFoodDataProcedure.execute(world, entity, index, entity.getData(OmnichefModVariables.PLAYER_VARIABLES).DiaryFoodGroup);
						if (foodArray.size() > 0) {
							{
								OmnichefModVariables.PlayerVariables _vars = entity.getData(OmnichefModVariables.PLAYER_VARIABLES);
								_vars.DiaryFoodTier = index;
								_vars.markSyncDirty();
							}
							fountTier = true;
						}
						index = index + 1;
					}
				}
				FillChefsDiaryFoodTierProcedure.execute(world, entity);
			}
		}
	}
}