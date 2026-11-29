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
							ItemStack _displayStack14 = displayStack.copy();
							_menu.sendMenuStateUpdate(_player, 3, Integer.toString((int) (slotIndex + 19)), _displayStack14, true);
						}
						if (entity instanceof Player _guiToolsLabelPlayer16 && _guiToolsLabelPlayer16.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu16) {
							_guiToolsLabelMenu16.sendMenuStateUpdate(_guiToolsLabelPlayer16, 0, "gui_tools:multiline:" + java.util.Objects.toString(("t_" + (int) (slotIndex + 101)), ""), java.util.Objects.toString(rewardText, ""), true);
						}
					} else {
						if (entity instanceof Player _player && _player.containerMenu instanceof OmnichefModMenus.MenuAccessor _menu) {
							ItemStack _displayStack17 = displayStack.copy();
							_menu.sendMenuStateUpdate(_player, 3, Integer.toString((int) (slotIndex + 1)), _displayStack17, true);
						}
						if (entity instanceof Player _guiToolsLabelPlayer19 && _guiToolsLabelPlayer19.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu19) {
							_guiToolsLabelMenu19.sendMenuStateUpdate(_guiToolsLabelPlayer19, 0, "gui_tools:multiline:" + java.util.Objects.toString(("t_" + (int) (slotIndex + 101)), ""), java.util.Objects.toString(("???" + "\n" + "???"), ""), true);
						}
					}
				}
				slotIndex = slotIndex + 1;
			}
			if (entity.getData(OmnichefModVariables.PLAYER_VARIABLES).DiaryFoodFilter == 0) {
				if (entity instanceof Player _guiToolsLabelPlayer20 && _guiToolsLabelPlayer20.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu20) {
					String _guiToolsTextId20 = java.util.Objects.toString("food_filter", "");
					String _guiToolsTextValue20 = java.util.Objects.toString("Filter: All", "");
					_guiToolsLabelMenu20.sendMenuStateUpdate(_guiToolsLabelPlayer20, 0, "gui_tools:sized:" + _guiToolsTextId20, _guiToolsTextValue20, true);
					_guiToolsLabelMenu20.sendMenuStateUpdate(_guiToolsLabelPlayer20, 0, "gui_tools:multiline:" + _guiToolsTextId20, _guiToolsTextValue20, true);
				}
			} else if (entity.getData(OmnichefModVariables.PLAYER_VARIABLES).DiaryFoodFilter == 1) {
				if (entity instanceof Player _guiToolsLabelPlayer21 && _guiToolsLabelPlayer21.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu21) {
					String _guiToolsTextId21 = java.util.Objects.toString("food_filter", "");
					String _guiToolsTextValue21 = java.util.Objects.toString("Filter: Unlockable", "");
					_guiToolsLabelMenu21.sendMenuStateUpdate(_guiToolsLabelPlayer21, 0, "gui_tools:sized:" + _guiToolsTextId21, _guiToolsTextValue21, true);
					_guiToolsLabelMenu21.sendMenuStateUpdate(_guiToolsLabelPlayer21, 0, "gui_tools:multiline:" + _guiToolsTextId21, _guiToolsTextValue21, true);
				}
			} else if (entity.getData(OmnichefModVariables.PLAYER_VARIABLES).DiaryFoodFilter == 2) {
				if (entity instanceof Player _guiToolsLabelPlayer22 && _guiToolsLabelPlayer22.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu22) {
					String _guiToolsTextId22 = java.util.Objects.toString("food_filter", "");
					String _guiToolsTextValue22 = java.util.Objects.toString("Filter: Locked", "");
					_guiToolsLabelMenu22.sendMenuStateUpdate(_guiToolsLabelPlayer22, 0, "gui_tools:sized:" + _guiToolsTextId22, _guiToolsTextValue22, true);
					_guiToolsLabelMenu22.sendMenuStateUpdate(_guiToolsLabelPlayer22, 0, "gui_tools:multiline:" + _guiToolsTextId22, _guiToolsTextValue22, true);
				}
			} else {
				if (entity instanceof Player _guiToolsLabelPlayer23 && _guiToolsLabelPlayer23.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu23) {
					String _guiToolsTextId23 = java.util.Objects.toString("food_filter", "");
					String _guiToolsTextValue23 = java.util.Objects.toString("Filter: Discovered", "");
					_guiToolsLabelMenu23.sendMenuStateUpdate(_guiToolsLabelPlayer23, 0, "gui_tools:sized:" + _guiToolsTextId23, _guiToolsTextValue23, true);
					_guiToolsLabelMenu23.sendMenuStateUpdate(_guiToolsLabelPlayer23, 0, "gui_tools:multiline:" + _guiToolsTextId23, _guiToolsTextValue23, true);
				}
			}
			if (entity instanceof Player _guiToolsLabelPlayer27 && _guiToolsLabelPlayer27.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu27) {
				String _guiToolsTextId27 = java.util.Objects.toString("page", "");
				String _guiToolsTextValue27 = java.util.Objects.toString(("Page " + (int) (page + 1) + " / " + (int) Math.max(1, Math.ceil(foodDataArray.size() / 18))), "");
				_guiToolsLabelMenu27.sendMenuStateUpdate(_guiToolsLabelPlayer27, 0, "gui_tools:sized:" + _guiToolsTextId27, _guiToolsTextValue27, true);
				_guiToolsLabelMenu27.sendMenuStateUpdate(_guiToolsLabelPlayer27, 0, "gui_tools:multiline:" + _guiToolsTextId27, _guiToolsTextValue27, true);
			}
			databaseObject = ReadFoodDatabaseProcedure.execute(world);
			allTierItems = GetFoodDataFromGroupTierProcedure.execute(world, tier, groupName);
			availableInputs = GetAvailableRecipeInputsProcedure.execute(GetDiscoveredItemsProcedure.execute(world, entity), databaseObject);
			index = 0;
			for (int _i1 = 0; _i1 < (int) allTierItems.size(); _i1++) {
				foodObject = foodArray.get((int) index).getAsJsonObject();
				foodID = foodObject.get("id").getAsString();
				if (GetDiaryItemStateProcedure.execute(availableInputs, databaseObject, -1, -1, foodID) == 3) {
					discoveredCount = discoveredCount + 1;
				}
				index = index + 1;
			}
			if (entity instanceof Player _guiToolsLabelPlayer34 && _guiToolsLabelPlayer34.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu34) {
				String _guiToolsTextId34 = java.util.Objects.toString("tier_progress", "");
				String _guiToolsTextValue34 = java.util.Objects.toString(("Tier " + (int) tier + " | " + (int) allTierItems.size()), "");
				_guiToolsLabelMenu34.sendMenuStateUpdate(_guiToolsLabelPlayer34, 0, "gui_tools:sized:" + _guiToolsTextId34, _guiToolsTextValue34, true);
				_guiToolsLabelMenu34.sendMenuStateUpdate(_guiToolsLabelPlayer34, 0, "gui_tools:multiline:" + _guiToolsTextId34, _guiToolsTextValue34, true);
			}
		}
	}
}