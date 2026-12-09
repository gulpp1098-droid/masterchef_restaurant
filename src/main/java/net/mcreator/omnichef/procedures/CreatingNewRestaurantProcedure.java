package net.mcreator.omnichef.procedures;

import org.spongepowered.asm.mixin.injection.Group;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.MenuProvider;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.core.BlockPos;
import net.minecraft.ChatFormatting;

import net.mcreator.omnichef.world.inventory.CardsPickGUIMenu;
import net.mcreator.omnichef.network.OmnichefModVariables;
import net.mcreator.omnichef.init.OmnichefModMenus;

import java.io.IOException;
import java.io.FileReader;
import java.io.File;
import java.io.BufferedReader;

import io.netty.buffer.Unpooled;

public class CreatingNewRestaurantProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		Entity Owner = null;
		boolean IsNameAccepted = false;
		boolean SaveConfirmed = false;
		boolean saveSuccessful = false;
		String Restaurant_Name = "";
		String NewRestaurant_Name = "";
		double index = 0;
		File ListOfRestaurants = new File("");
		File MenuFile = new File("");
		File ClientsFile = new File("");
		File RestaurantsFoodUnlock = new File("");
		com.google.gson.JsonArray Restaurant_Array = new com.google.gson.JsonArray();
		com.google.gson.JsonArray NewRestaurantArray = new com.google.gson.JsonArray();
		com.google.gson.JsonArray LocationArray = new com.google.gson.JsonArray();
		com.google.gson.JsonArray Menu = new com.google.gson.JsonArray();
		com.google.gson.JsonArray menus_array = new com.google.gson.JsonArray();
		com.google.gson.JsonArray ClientsGroup = new com.google.gson.JsonArray();
		com.google.gson.JsonArray ClientsArray = new com.google.gson.JsonArray();
		com.google.gson.JsonArray NewFoodRestaurantArray = new com.google.gson.JsonArray();
		com.google.gson.JsonArray pending_cards = new com.google.gson.JsonArray();
		com.google.gson.JsonObject Restaurants = new com.google.gson.JsonObject();
		com.google.gson.JsonObject Restaurant = new com.google.gson.JsonObject();
		com.google.gson.JsonObject NewRestaurant = new com.google.gson.JsonObject();
		com.google.gson.JsonObject RestaurantMenuData = new com.google.gson.JsonObject();
		com.google.gson.JsonObject menus = new com.google.gson.JsonObject();
		com.google.gson.JsonObject ClientsRestaurant = new com.google.gson.JsonObject();
		com.google.gson.JsonObject Group = new com.google.gson.JsonObject();
		com.google.gson.JsonObject RestaurantsClient = new com.google.gson.JsonObject();
		com.google.gson.JsonObject newClientRestaurant = new com.google.gson.JsonObject();
		com.google.gson.JsonObject ClientRestaurantObject = new com.google.gson.JsonObject();
		com.google.gson.JsonObject dailyStatsObject = new com.google.gson.JsonObject();
		com.google.gson.JsonObject lastDayStatsObject = new com.google.gson.JsonObject();
		com.google.gson.JsonObject NewRestaurantFood = new com.google.gson.JsonObject();
		com.google.gson.JsonObject NewRestaurantFoodUnlock = new com.google.gson.JsonObject();
		com.google.gson.JsonObject tradeBoardData = new com.google.gson.JsonObject();
		com.google.gson.JsonObject starterUnlockData = new com.google.gson.JsonObject();
		if (!world.isClientSide()) {
			Owner = entity;
			NewRestaurant_Name = (Owner instanceof Player _entity1 && _entity1.containerMenu instanceof OmnichefModMenus.MenuAccessor _menu1) ? _menu1.getMenuState(0, "Restaurant_Name", "") : "";
			IsNameAccepted = true;
			if ((NewRestaurant_Name).length() < 3 || (NewRestaurant_Name).length() > 30) {
				if (Owner instanceof Player _player4 && !_player4.level().isClientSide())
					_player4.displayClientMessage(Component.literal("Restaurant name must be between 3 and 30 characters.").withStyle(ChatFormatting.RED), false);
				IsNameAccepted = false;
			} else if (IsUserRestaurantOwnerProcedure.execute(world, entity)) {
				if (Owner instanceof Player _player7 && !_player7.level().isClientSide())
					_player7.displayClientMessage(Component.literal("You already own a restaurant.").withStyle(ChatFormatting.RED), false);
				IsNameAccepted = false;
			} else if (NewRestaurant_Name.contains("!") || NewRestaurant_Name.contains("@") || NewRestaurant_Name.contains("%") || NewRestaurant_Name.contains("^") || NewRestaurant_Name.contains("(") || NewRestaurant_Name.contains(")")
					|| NewRestaurant_Name.contains("=") || NewRestaurant_Name.contains("\\") || NewRestaurant_Name.contains("/") || NewRestaurant_Name.contains("<") || NewRestaurant_Name.contains(">")) {
				if (Owner instanceof Player _player10 && !_player10.level().isClientSide())
					_player10.displayClientMessage(Component.literal("The restaurant name contains unsupported characters.").withStyle(ChatFormatting.RED), false);
				IsNameAccepted = false;
			} else {
				Restaurant_Array = GetRestaurantsListArrayProcedure.execute(world);
				index = 0;
				for (int _i1 = 0; _i1 < (int) Restaurant_Array.size(); _i1++) {
					Restaurant = Restaurant_Array.get((int) index).getAsJsonObject();
					Restaurant_Name = Restaurant.get("name").getAsString();
					if ((NewRestaurant_Name).equals(Restaurant_Name)) {
						if (Owner instanceof Player _player16 && !_player16.level().isClientSide())
							_player16.displayClientMessage(Component.literal("A restaurant with this name already exists.").withStyle(ChatFormatting.RED), false);
						IsNameAccepted = false;
						break;
					}
					index = index + 1;
				}
			}
			if (IsNameAccepted) {
				NewRestaurant = CreateDefaultRestaurantFieldsProcedure.execute();
				NewRestaurant.addProperty("ID", ((int) OmnichefModVariables.MapVariables.get(world).RestaurantID));
				NewRestaurant.addProperty("name", NewRestaurant_Name);
				NewRestaurant.addProperty("owner", (Owner.getStringUUID()));
				NewRestaurant.addProperty("ownerName", (Owner.getDisplayName().getString()));
				{
					OmnichefModVariables.PlayerVariables _vars = Owner.getData(OmnichefModVariables.PLAYER_VARIABLES);
					_vars.owner = Owner.getDisplayName().getString();
					_vars.markSyncDirty();
				}
				NewRestaurant.addProperty("level", 0);
				NewRestaurant.addProperty("reputation", 0);
				NewRestaurant.add("locations", LocationArray);
				NewRestaurant.addProperty("active_groups", 0);
				NewRestaurant.add("tables", LocationArray);
				NewRestaurant.addProperty("reception", "");
				NewRestaurant.add("menu", LocationArray);
				NewRestaurant.add("next_menu", LocationArray);
				dailyStatsObject = CreateDefaultRestaurantStatsProcedure.execute();
				lastDayStatsObject = CreateDefaultRestaurantStatsProcedure.execute();
				NewRestaurant.add("daily_stats", dailyStatsObject);
				NewRestaurant.add("last_day_stats", lastDayStatsObject);
				tradeBoardData = CreateDefaultTradeBoardDataProcedure.execute();
				NewRestaurant.add("trade_board", tradeBoardData);
				ListOfRestaurants = new File(OmnichefModVariables.MapVariables.get(world).Restaurant_Info_Path, File.separator + OmnichefModVariables.MapVariables.get(world).Restaurant_File_Name);
				{
					try {
						BufferedReader bufferedReader = new BufferedReader(new FileReader(ListOfRestaurants));
						StringBuilder jsonstringbuilder = new StringBuilder();
						String line;
						while ((line = bufferedReader.readLine()) != null) {
							jsonstringbuilder.append(line);
						}
						bufferedReader.close();
						Restaurants = new com.google.gson.Gson().fromJson(jsonstringbuilder.toString(), com.google.gson.JsonObject.class);
						NewRestaurantArray = Restaurants.get("restaurants").getAsJsonArray();
						NewRestaurantArray.add(NewRestaurant);
						Restaurants.add("restaurants", NewRestaurantArray);
						saveSuccessful = SaveJsonAtomicallyProcedure.execute(Restaurants, OmnichefModVariables.MapVariables.get(world).Restaurant_Info_Path, OmnichefModVariables.MapVariables.get(world).Restaurant_File_Name);
					} catch (IOException e) {
						e.printStackTrace();
					}
				}
				NewRestaurantFoodUnlock.addProperty("ID", ((int) OmnichefModVariables.MapVariables.get(world).RestaurantID));
				starterUnlockData.addProperty("stage_tier", 0);
				starterUnlockData.addProperty("starter_unlocks_remaining", 3);
				NewRestaurantFoodUnlock.add("unlocked_ingredients", LocationArray);
				NewRestaurantFoodUnlock.add("unlocked_foods", LocationArray);
				NewRestaurantFoodUnlock.addProperty("ingredient_exp", 0);
				NewRestaurantFoodUnlock.addProperty("food_exp", 0);
				NewRestaurantFoodUnlock.addProperty("ingredient_stage_tier", 0);
				NewRestaurantFoodUnlock.addProperty("food_stage_tier", 0);
				NewRestaurantFoodUnlock.addProperty("pending_ingredient_unlocks", 0);
				NewRestaurantFoodUnlock.addProperty("pending_food_unlocks", 0);
				NewRestaurantFoodUnlock.addProperty("ingredient_starter_unlocks_remaining", 3);
				NewRestaurantFoodUnlock.add("pending_food_cards", LocationArray);
				starterUnlockData.add("unlocked", LocationArray);
				starterUnlockData.add("unlock_options", GetFoodListFromTierProcedure.execute(world, 0));
				starterUnlockData.addProperty("unlock_group", "INGREDIENT");
				pending_cards = GeneratePendingCardsFromDataProcedure.execute(world, starterUnlockData);
				NewRestaurantFoodUnlock.add("pending_ingredient_cards", pending_cards);
				RestaurantsFoodUnlock = new File(OmnichefModVariables.MapVariables.get(world).Restaurant_Info_Path, File.separator + OmnichefModVariables.MapVariables.get(world).RestaurantFood_File_Name);
				{
					try {
						BufferedReader bufferedReader = new BufferedReader(new FileReader(RestaurantsFoodUnlock));
						StringBuilder jsonstringbuilder = new StringBuilder();
						String line;
						while ((line = bufferedReader.readLine()) != null) {
							jsonstringbuilder.append(line);
						}
						bufferedReader.close();
						NewRestaurantFood = new com.google.gson.Gson().fromJson(jsonstringbuilder.toString(), com.google.gson.JsonObject.class);
						NewFoodRestaurantArray = NewRestaurantFood.get("restaurants").getAsJsonArray();
						NewFoodRestaurantArray.add(NewRestaurantFoodUnlock);
						NewRestaurantFood.add("restaurants", NewFoodRestaurantArray);
						saveSuccessful = SaveJsonAtomicallyProcedure.execute(NewRestaurantFood, OmnichefModVariables.MapVariables.get(world).Restaurant_Info_Path, OmnichefModVariables.MapVariables.get(world).RestaurantFood_File_Name);
					} catch (IOException e) {
						e.printStackTrace();
					}
				}
				SaveConfirmed = RestaurantIndexSearchByIDProcedure.execute(world, OmnichefModVariables.MapVariables.get(world).RestaurantID) >= 0;
				if (SaveConfirmed) {
					{
						OmnichefModVariables.PlayerVariables _vars = entity.getData(OmnichefModVariables.PLAYER_VARIABLES);
						_vars.Restaurant_ID = OmnichefModVariables.MapVariables.get(world).RestaurantID;
						_vars.markSyncDirty();
					}
					RefreshDiscoveryProgressStateProcedure.execute(world, entity);
					CreateOverlayDataTransferProcedure.execute(world, entity);
					SendFoodTooltipStatesToPlayerProcedure.execute(world, entity, ReadFoodDatabaseProcedure.execute(world));
					if (Owner instanceof Player _player69 && !_player69.level().isClientSide())
						_player69.displayClientMessage(Component.literal("Restaurant created!").withStyle(ChatFormatting.GREEN), false);
					OmnichefModVariables.MapVariables.get(world).RestaurantID = OmnichefModVariables.MapVariables.get(world).RestaurantID + 1;
					OmnichefModVariables.MapVariables.get(world).markSyncDirty();
					{
						OmnichefModVariables.PlayerVariables _vars = entity.getData(OmnichefModVariables.PLAYER_VARIABLES);
						_vars.FoodUnlockGroup = "INGREDIENT";
						_vars.markSyncDirty();
					}
					if (entity instanceof ServerPlayer _ent) {
						BlockPos _bpos = BlockPos.containing(x, y, z);
						_ent.openMenu(new MenuProvider() {
							@Override
							public Component getDisplayName() {
								return Component.literal("CardsPickGUI");
							}

							@Override
							public boolean shouldTriggerClientSideContainerClosingOnOpen() {
								return false;
							}

							@Override
							public AbstractContainerMenu createMenu(int id, Inventory inventory, Player player) {
								return new CardsPickGUIMenu(id, inventory, new FriendlyByteBuf(Unpooled.buffer()).writeBlockPos(_bpos));
							}
						}, _bpos);
					}
					CompleteTutorialStepProcedure.execute(entity, 2);
				} else {
					if (Owner instanceof Player _player73 && !_player73.level().isClientSide())
						_player73.displayClientMessage(Component.literal("Restaurant data could not be saved.").withStyle(ChatFormatting.RED), false);
					net.mcreator.omnichef.OmnichefMod.LOGGER.error("Failed to save the new restaurant.");
				}
			}
		}
	}
}