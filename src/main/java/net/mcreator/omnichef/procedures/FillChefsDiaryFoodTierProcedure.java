package net.mcreator.omnichef.procedures;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.BuiltInRegistries;

import net.mcreator.omnichef.network.OmnichefModVariables;
import net.mcreator.omnichef.init.OmnichefModMenus;

public class FillChefsDiaryFoodTierProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		double index = 0;
		double tier = 0;
		double page = 0;
		double startIndex = 0;
		double restaurantIndex = 0;
		double slotIndex = 0;
		double foodIndex = 0;
		double unlockedIndex = 0;
		double coins = 0;
		double dishExp = 0;
		double discoveredCount = 0;
		com.google.gson.JsonArray foodArray = new com.google.gson.JsonArray();
		com.google.gson.JsonArray unlockedArray = new com.google.gson.JsonArray();
		com.google.gson.JsonArray foodDataArray = new com.google.gson.JsonArray();
		com.google.gson.JsonArray allTierItems = new com.google.gson.JsonArray();
		com.google.gson.JsonArray availableInputs = new com.google.gson.JsonArray();
		String foodID = "";
		String rewardText = "";
		String groupName = "";
		String unlockedKey = "";
		ItemStack displayStack = ItemStack.EMPTY;
		boolean isUnlocked = false;
		com.google.gson.JsonObject foodObject = new com.google.gson.JsonObject();
		com.google.gson.JsonObject databaseObject = new com.google.gson.JsonObject();
		if (!world.isClientSide()) {
			index = 1;
			for (int _i1 = 0; _i1 < 36; _i1++) {
				if (entity instanceof Player _player && _player.containerMenu instanceof OmnichefModMenus.MenuAccessor _menu) {
					ItemStack _displayStack1 = new ItemStack(Blocks.AIR).copy();
					_menu.sendMenuStateUpdate(_player, 3, Integer.toString((int) index), _displayStack1, true);
				}
				index = index + 1;
			}
			index = 101;
			for (int _i1 = 0; _i1 < 18; _i1++) {
				if (entity instanceof Player _guiToolsLabelPlayer3 && _guiToolsLabelPlayer3.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu3) {
					_guiToolsLabelMenu3.sendMenuStateUpdate(_guiToolsLabelPlayer3, 0, "gui_tools:multiline:" + java.util.Objects.toString(("t_" + (int) index), ""), java.util.Objects.toString("", ""), true);
				}
				index = index + 1;
			}
			tier = entity.getData(OmnichefModVariables.PLAYER_VARIABLES).DiaryFoodTier;
			page = entity.getData(OmnichefModVariables.PLAYER_VARIABLES).DiaryFoodPage;
			startIndex = page * 18;
			restaurantIndex = RestaurantIndexSearchByIDProcedure.execute(world, entity.getData(OmnichefModVariables.PLAYER_VARIABLES).Restaurant_ID);
			if ((entity.getData(OmnichefModVariables.PLAYER_VARIABLES).DiaryFoodGroup).equals("ingredients")) {
				groupName = "ingredients";
				unlockedKey = "unlocked_ingredients";
			} else {
				groupName = "foods";
				unlockedKey = "unlocked_foods";
			}
			{
				OmnichefModVariables.PlayerVariables _vars = entity.getData(OmnichefModVariables.PLAYER_VARIABLES);
				_vars.DiaryAvailableTiers = "|";
				_vars.markSyncDirty();
			}
			index = 0;
			for (int _i1 = 0; _i1 < 10; _i1++) {
				foodArray = GetFoodDataFromGroupTierProcedure.execute(world, index, groupName);
				if (foodArray.size() > 0) {
					{
						OmnichefModVariables.PlayerVariables _vars = entity.getData(OmnichefModVariables.PLAYER_VARIABLES);
						_vars.DiaryAvailableTiers = entity.getData(OmnichefModVariables.PLAYER_VARIABLES).DiaryAvailableTiers + "" + (int) index + "|";
						_vars.markSyncDirty();
					}
				}
				index = index + 1;
			}
			foodDataArray = GetFilteredDiaryFoodDataProcedure.execute(world, entity, tier, groupName);
			if (restaurantIndex >= 0) {
				unlockedArray = GetRestaurantArrayParameterProcedure.execute(restaurantIndex, "restaurants", unlockedKey, OmnichefModVariables.MapVariables.get(world).RestaurantFood_File_Name,
						OmnichefModVariables.MapVariables.get(world).Restaurant_Info_Path);
			}
			for (int _i1 = 0; _i1 < 18; _i1++) {
				foodIndex = startIndex + slotIndex;
				if (foodIndex < foodDataArray.size()) {
					foodObject = foodDataArray.get((int) foodIndex).getAsJsonObject();
					foodID = foodObject.get("id").getAsString();
					displayStack = new ItemStack(BuiltInRegistries.ITEM.get(ResourceLocation.parse((foodID).toLowerCase(java.util.Locale.ENGLISH)))).copy();
					coins = tier + 1;
					dishExp = foodObject.get("base_exp").getAsDouble();
					rewardText = (int) coins + "\n" + (int) dishExp;
					isUnlocked = entity instanceof Player _plr ? _plr.getAbilities().instabuild : false;
					unlockedIndex = 0;
					for (int _i2 = 0; _i2 < (int) unlockedArray.size(); _i2++) {
						if ((foodID).equals(unlockedArray.get((int) unlockedIndex).getAsString())) {
							isUnlocked = true;
						}
						unlockedIndex = unlockedIndex + 1;
					}
					if (isUnlocked) {
						if (entity instanceof Player _player && _player.containerMenu instanceof OmnichefModMenus.MenuAccessor _menu) {
							ItemStack _displayStack16 = displayStack.copy();
							_menu.sendMenuStateUpdate(_player, 3, Integer.toString((int) (slotIndex + 19)), _displayStack16, true);
						}
						if (entity instanceof Player _guiToolsLabelPlayer18 && _guiToolsLabelPlayer18.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu18) {
							_guiToolsLabelMenu18.sendMenuStateUpdate(_guiToolsLabelPlayer18, 0, "gui_tools:multiline:" + java.util.Objects.toString(("t_" + (int) (slotIndex + 101)), ""), java.util.Objects.toString(rewardText, ""), true);
						}
					} else {
						if (entity instanceof Player _player && _player.containerMenu instanceof OmnichefModMenus.MenuAccessor _menu) {
							ItemStack _displayStack19 = displayStack.copy();
							_menu.sendMenuStateUpdate(_player, 3, Integer.toString((int) (slotIndex + 1)), _displayStack19, true);
						}
						if (entity instanceof Player _guiToolsLabelPlayer21 && _guiToolsLabelPlayer21.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu21) {
							_guiToolsLabelMenu21.sendMenuStateUpdate(_guiToolsLabelPlayer21, 0, "gui_tools:multiline:" + java.util.Objects.toString(("t_" + (int) (slotIndex + 101)), ""), java.util.Objects.toString(("???" + "\n" + "???"), ""), true);
						}
					}
				}
				slotIndex = slotIndex + 1;
			}
			if (entity.getData(OmnichefModVariables.PLAYER_VARIABLES).DiaryFoodFilter == 0) {
				if (entity instanceof Player _guiToolsLabelPlayer22 && _guiToolsLabelPlayer22.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu22) {
					String _guiToolsTextId22 = java.util.Objects.toString("food_filter", "");
					String _guiToolsTextValue22 = java.util.Objects.toString("Filter: All", "");
					_guiToolsLabelMenu22.sendMenuStateUpdate(_guiToolsLabelPlayer22, 0, "gui_tools:sized:" + _guiToolsTextId22, _guiToolsTextValue22, true);
					_guiToolsLabelMenu22.sendMenuStateUpdate(_guiToolsLabelPlayer22, 0, "gui_tools:multiline:" + _guiToolsTextId22, _guiToolsTextValue22, true);
				}
			} else if (entity.getData(OmnichefModVariables.PLAYER_VARIABLES).DiaryFoodFilter == 1) {
				if (entity instanceof Player _guiToolsLabelPlayer23 && _guiToolsLabelPlayer23.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu23) {
					String _guiToolsTextId23 = java.util.Objects.toString("food_filter", "");
					String _guiToolsTextValue23 = java.util.Objects.toString("Filter: Unlockable", "");
					_guiToolsLabelMenu23.sendMenuStateUpdate(_guiToolsLabelPlayer23, 0, "gui_tools:sized:" + _guiToolsTextId23, _guiToolsTextValue23, true);
					_guiToolsLabelMenu23.sendMenuStateUpdate(_guiToolsLabelPlayer23, 0, "gui_tools:multiline:" + _guiToolsTextId23, _guiToolsTextValue23, true);
				}
			} else if (entity.getData(OmnichefModVariables.PLAYER_VARIABLES).DiaryFoodFilter == 2) {
				if (entity instanceof Player _guiToolsLabelPlayer24 && _guiToolsLabelPlayer24.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu24) {
					String _guiToolsTextId24 = java.util.Objects.toString("food_filter", "");
					String _guiToolsTextValue24 = java.util.Objects.toString("Filter: Locked", "");
					_guiToolsLabelMenu24.sendMenuStateUpdate(_guiToolsLabelPlayer24, 0, "gui_tools:sized:" + _guiToolsTextId24, _guiToolsTextValue24, true);
					_guiToolsLabelMenu24.sendMenuStateUpdate(_guiToolsLabelPlayer24, 0, "gui_tools:multiline:" + _guiToolsTextId24, _guiToolsTextValue24, true);
				}
			} else {
				if (entity instanceof Player _guiToolsLabelPlayer25 && _guiToolsLabelPlayer25.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu25) {
					String _guiToolsTextId25 = java.util.Objects.toString("food_filter", "");
					String _guiToolsTextValue25 = java.util.Objects.toString("Filter: Discovered", "");
					_guiToolsLabelMenu25.sendMenuStateUpdate(_guiToolsLabelPlayer25, 0, "gui_tools:sized:" + _guiToolsTextId25, _guiToolsTextValue25, true);
					_guiToolsLabelMenu25.sendMenuStateUpdate(_guiToolsLabelPlayer25, 0, "gui_tools:multiline:" + _guiToolsTextId25, _guiToolsTextValue25, true);
				}
			}
			if (entity instanceof Player _guiToolsLabelPlayer29 && _guiToolsLabelPlayer29.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu29) {
				String _guiToolsTextId29 = java.util.Objects.toString("page", "");
				String _guiToolsTextValue29 = java.util.Objects.toString(("Page " + (int) (page + 1) + " / " + (int) Math.max(1, Math.ceil(foodDataArray.size() / 18))), "");
				_guiToolsLabelMenu29.sendMenuStateUpdate(_guiToolsLabelPlayer29, 0, "gui_tools:sized:" + _guiToolsTextId29, _guiToolsTextValue29, true);
				_guiToolsLabelMenu29.sendMenuStateUpdate(_guiToolsLabelPlayer29, 0, "gui_tools:multiline:" + _guiToolsTextId29, _guiToolsTextValue29, true);
			}
			databaseObject = ReadFoodDatabaseProcedure.execute(world);
			allTierItems = GetFoodDataFromGroupTierProcedure.execute(world, tier, groupName);
			availableInputs = GetAvailableRecipeInputsProcedure.execute(GetDiscoveredItemsProcedure.execute(world, entity), databaseObject);
			index = 0;
			for (int _i1 = 0; _i1 < (int) allTierItems.size(); _i1++) {
				foodObject = allTierItems.get((int) index).getAsJsonObject();
				foodID = foodObject.get("id").getAsString();
				if (GetDiaryItemStateProcedure.execute(availableInputs, databaseObject, -1, -1, foodID) == 3) {
					discoveredCount = discoveredCount + 1;
				}
				index = index + 1;
			}
			if (entity instanceof Player _guiToolsLabelPlayer37 && _guiToolsLabelPlayer37.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu37) {
				String _guiToolsTextId37 = java.util.Objects.toString("tier_progress", "");
				String _guiToolsTextValue37 = java.util.Objects.toString(("Tier " + (int) tier + " | " + (int) discoveredCount + "/" + (int) allTierItems.size() + " unlocked"), "");
				_guiToolsLabelMenu37.sendMenuStateUpdate(_guiToolsLabelPlayer37, 0, "gui_tools:sized:" + _guiToolsTextId37, _guiToolsTextValue37, true);
				_guiToolsLabelMenu37.sendMenuStateUpdate(_guiToolsLabelPlayer37, 0, "gui_tools:multiline:" + _guiToolsTextId37, _guiToolsTextValue37, true);
			}
		}
	}
}