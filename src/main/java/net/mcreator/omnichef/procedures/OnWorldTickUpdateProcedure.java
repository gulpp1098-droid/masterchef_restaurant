package net.mcreator.omnichef.procedures;

import net.neoforged.neoforge.event.tick.LevelTickEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;

import net.mcreator.omnichef.network.OmnichefModVariables;

import javax.annotation.Nullable;

@EventBusSubscriber
public class OnWorldTickUpdateProcedure {
	@SubscribeEvent
	public static void onWorldTick(LevelTickEvent.Post event) {
		execute(event, event.getLevel());
	}

	public static void execute(LevelAccessor world) {
		execute(null, world);
	}

	private static void execute(@Nullable Event event, LevelAccessor world) {
		boolean shiftsSettled = false;
		boolean groupsUpdated = false;
		double ingredientIndex = 0;
		double ingredientRestaurantID = 0;
		double restaurantIndex = 0;
		double passiveUsed = 0;
		double pendingUnlocks = 0;
		com.google.gson.JsonObject restaurantObject = new com.google.gson.JsonObject();
		if ((((Level) world).dimension().location().toString()).equals("minecraft:overworld")) {
			if (!world.isClientSide()) {
				if (OmnichefModVariables.MapVariables.get(world).ModDataReady) {
					ClosingRestaurantsProcedure.execute(world);
					OmnichefModVariables.IngredientExpTickCounter = OmnichefModVariables.IngredientExpTickCounter + 1;
					if (OmnichefModVariables.IngredientExpTickCounter >= 100) {
						OmnichefModVariables.IngredientExpTickCounter = 0;
						for (int _i1 = 0; _i1 < (int) OmnichefModVariables.MapVariables.get(world).RestaurantsOpen.size(); _i1++) {
							ingredientRestaurantID = OmnichefModVariables.MapVariables.get(world).RestaurantsOpen.get((int) ingredientIndex) instanceof Double _doub3 ? _doub3 : 0.0D;
							restaurantIndex = RestaurantIndexSearchByIDProcedure.execute(world, ingredientRestaurantID);
							if (restaurantIndex >= 0) {
								restaurantObject = FindRestaurantInfoByIndexViaIDProcedure.execute(world, ingredientRestaurantID);
								passiveUsed = 0;
								if (restaurantObject.has("ingredient_passive_used")) {
									passiveUsed = restaurantObject.get("ingredient_passive_used").getAsDouble();
								}
								if (passiveUsed < 50) {
									pendingUnlocks = GetRestaurantNumberParameterProcedure.execute(restaurantIndex, "restaurants", OmnichefModVariables.MapVariables.get(world).RestaurantFood_File_Name,
											OmnichefModVariables.MapVariables.get(world).Restaurant_Info_Path, "pending_ingredient_unlocks");
									if (pendingUnlocks < 5) {
										AddIngredientExpProcedure.execute(world, 1, ingredientRestaurantID);
										ModifyRestaurantNumberParameterProcedure.execute(passiveUsed + 1, restaurantIndex, "restaurants", OmnichefModVariables.MapVariables.get(world).Restaurant_File_Name,
												OmnichefModVariables.MapVariables.get(world).Restaurant_Info_Path, "ingredient_passive_used");
									}
								}
							}
							ingredientIndex = ingredientIndex + 1;
						}
					}
					groupsUpdated = true;
					if (world.dayTime() % 100 == 0) {
						groupsUpdated = FinishExpiredUnspawnedGroupsProcedure.execute(world);
					}
					if (groupsUpdated) {
						if (world.dayTime() % 100 == 0) {
							shiftsSettled = SettleAllRestaurantShiftsProcedure.execute(world);
						}
						DeleteClientsDatabaseFileProcedure.execute(world);
						SpawnClientsProcedure.execute(world);
					}
				}
			}
		}
	}
}