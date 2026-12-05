package net.mcreator.omnichef.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;

import net.mcreator.omnichef.network.OmnichefModVariables;

public class ChefsDiaryChangeVariantProcedure {
	public static void execute(LevelAccessor world, Entity entity, double direction) {
		if (entity == null)
			return;
		com.google.gson.JsonObject databaseObject = new com.google.gson.JsonObject();
		com.google.gson.JsonArray variants = new com.google.gson.JsonArray();
		double currentIndex = 0;
		double index = 0;
		double newIndex = 0;
		if (!world.isClientSide()) {
			databaseObject = ReadFoodDatabaseProcedure.execute(world);
			variants = GetDiaryVariantIDsProcedure.execute(databaseObject, entity.getData(OmnichefModVariables.PLAYER_VARIABLES).DiarySelectedItem);
			if (variants.size() > 1) {
				for (int _i1 = 0; _i1 < (int) variants.size(); _i1++) {
					if ((variants.get((int) index).getAsString()).equals(entity.getData(OmnichefModVariables.PLAYER_VARIABLES).DiarySelectedItem)) {
						currentIndex = index;
					}
					index = index + 1;
				}
				newIndex = currentIndex + direction;
				if (newIndex < 0) {
					newIndex = variants.size() - 1;
				}
				if (newIndex >= variants.size()) {
					newIndex = 0;
				}
				{
					OmnichefModVariables.PlayerVariables _vars = entity.getData(OmnichefModVariables.PLAYER_VARIABLES);
					_vars.DiarySelectedItem = variants.get((int) newIndex).getAsString();
					_vars.DiaryRelatedSourceID = "";
					_vars.DiaryRecipeIndex = 0;
					_vars.DiaryDependentPage = 0;
					_vars.markSyncDirty();
				}
				FillChefsDiaryItemDetailProcedure.execute(world, entity);
			}
		}
	}
}