package net.mcreator.omnichef.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;

import net.mcreator.omnichef.OmnichefMod;

public class SendFoodTooltipStatesToPlayerProcedure {
	public static void execute(LevelAccessor world, Entity entity, com.google.gson.JsonObject databaseObject) {
		if (entity == null || databaseObject == null)
			return;
		com.google.gson.JsonObject states = new com.google.gson.JsonObject();
		com.google.gson.JsonObject batch = new com.google.gson.JsonObject();
		com.google.gson.JsonObject result = new com.google.gson.JsonObject();
		com.google.gson.JsonArray keys = new com.google.gson.JsonArray();
		String foodID = "";
		double index = 0;
		double batchCount = 0;
		if (!world.isClientSide()) {
			result = BuildFoodTooltipStatesProcedure.execute(world, entity, databaseObject);
			states = result.get("states").getAsJsonObject();
			keys = result.get("keys").getAsJsonArray();
			SendFoodTooltipStateBatchProcedure.execute(world, entity, batch, true);
			for (int _i1 = 0; _i1 < (int) keys.size(); _i1++) {
				foodID = keys.get((int) index).getAsString();
				batch.addProperty(foodID, states.get(foodID).getAsDouble());
				batchCount = batchCount + 1;
				if (batchCount >= 100) {
					SendFoodTooltipStateBatchProcedure.execute(world, entity, batch, false);
					batch = new Object() {
						public com.google.gson.JsonObject parse(String rawJson) {
							try {
								return new com.google.gson.Gson().fromJson(rawJson, com.google.gson.JsonObject.class);
							} catch (Exception e) {
								OmnichefMod.LOGGER.error(e);
								return new com.google.gson.Gson().fromJson("{}", com.google.gson.JsonObject.class);
							}
						}
					}.parse("{}");
					batchCount = 0;
				}
				index = index + 1;
			}
		}
		if (batchCount > 0) {
			SendFoodTooltipStateBatchProcedure.execute(world, entity, batch, false);
		}
	}
}