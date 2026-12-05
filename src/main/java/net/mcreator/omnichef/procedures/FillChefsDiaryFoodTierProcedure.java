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
import net.mcreator.omnichef.init.OmnichefModItems;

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
		String availableTiers = "";
		ItemStack displayStack = ItemStack.EMPTY;
		boolean isUnlocked = false;
		com.google.gson.JsonObject foodObject = new com.google.gson.JsonObject();
		com.google.gson.JsonObject databaseObject = new com.google.gson.JsonObject();
		if (!world.isClientSide()) {
			if (entity instanceof Player _player && _player.containerMenu instanceof OmnichefModMenus.MenuAccessor _menu) {
				ItemStack _displayStack1 = new ItemStack(OmnichefModItems.FLOUR.get()).copy();
				_menu.sendMenuStateUpdate(_player, 3, Integer.toString(108), _displayStack1, true);
				ItemStack _displayStack2 = new ItemStack(OmnichefModItems.BURGER_DELUXE.get()).copy();
				_menu.sendMenuStateUpdate(_player, 3, Integer.toString(109), _displayStack2, true);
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
			availableTiers = "|";
			index = 0;
			for (int _i1 = 0; _i1 < 10; _i1++) {
				foodArray = GetFoodDataFromGroupTierProcedure.execute(world, index, groupName);
				if (foodArray.size() > 0) {
					availableTiers = availableTiers + "" + (int) index + "|";
				}
				index = index + 1;
			}
			{
				OmnichefModVariables.PlayerVariables _vars = entity.getData(OmnichefModVariables.PLAYER_VARIABLES);
				_vars.DiaryAvailableTiers = availableTiers;
				_vars.markSyncDirty();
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
							ItemStack _displayStack15 = displayStack.copy();
							_menu.sendMenuStateUpdate(_player, 3, Integer.toString((int) (slotIndex + 19)), _displayStack15, true);
							ItemStack _displayStack16 = new ItemStack(Blocks.AIR).copy();
							_menu.sendMenuStateUpdate(_player, 3, Integer.toString((int) (slotIndex + 1)), _displayStack16, true);
						}
						if (entity instanceof Player _guiToolsLabelPlayer18 && _guiToolsLabelPlayer18.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu18) {
							_guiToolsLabelMenu18.sendMenuStateUpdate(_guiToolsLabelPlayer18, 0, "gui_tools:multiline:" + java.util.Objects.toString(("t_" + (int) (slotIndex + 101)), ""), java.util.Objects.toString(rewardText, ""), true);
						}
					} else {
						if (entity instanceof Player _player && _player.containerMenu instanceof OmnichefModMenus.MenuAccessor _menu) {
							ItemStack _displayStack19 = displayStack.copy();
							_menu.sendMenuStateUpdate(_player, 3, Integer.toString((int) (slotIndex + 1)), _displayStack19, true);
							ItemStack _displayStack20 = new ItemStack(Blocks.AIR).copy();
							_menu.sendMenuStateUpdate(_player, 3, Integer.toString((int) (slotIndex + 19)), _displayStack20, true);
						}
						if (entity instanceof Player _guiToolsLabelPlayer22 && _guiToolsLabelPlayer22.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu22) {
							_guiToolsLabelMenu22.sendMenuStateUpdate(_guiToolsLabelPlayer22, 0, "gui_tools:multiline:" + java.util.Objects.toString(("t_" + (int) (slotIndex + 101)), ""), java.util.Objects.toString(("???" + "\n" + "???"), ""), true);
						}
					}
				} else {
					if (entity instanceof Player _player && _player.containerMenu instanceof OmnichefModMenus.MenuAccessor _menu) {
						ItemStack _displayStack23 = new ItemStack(Blocks.AIR).copy();
						_menu.sendMenuStateUpdate(_player, 3, Integer.toString((int) (slotIndex + 1)), _displayStack23, true);
						ItemStack _displayStack24 = new ItemStack(Blocks.AIR).copy();
						_menu.sendMenuStateUpdate(_player, 3, Integer.toString((int) (slotIndex + 19)), _displayStack24, true);
					}
					if (entity instanceof Player _guiToolsLabelPlayer26 && _guiToolsLabelPlayer26.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu26) {
						_guiToolsLabelMenu26.sendMenuStateUpdate(_guiToolsLabelPlayer26, 0, "gui_tools:multiline:" + java.util.Objects.toString(("t_" + (int) (slotIndex + 101)), ""), java.util.Objects.toString("", ""), true);
					}
				}
				slotIndex = slotIndex + 1;
			}
			if (entity.getData(OmnichefModVariables.PLAYER_VARIABLES).DiaryFoodFilter == 0) {
				if (entity instanceof Player _guiToolsLabelPlayer27 && _guiToolsLabelPlayer27.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu27) {
					String _guiToolsTextId27 = java.util.Objects.toString("food_filter", "");
					String _guiToolsTextValue27 = java.util.Objects.toString("Filter: All", "");
					_guiToolsLabelMenu27.sendMenuStateUpdate(_guiToolsLabelPlayer27, 0, "gui_tools:sized:" + _guiToolsTextId27, _guiToolsTextValue27, true);
					_guiToolsLabelMenu27.sendMenuStateUpdate(_guiToolsLabelPlayer27, 0, "gui_tools:multiline:" + _guiToolsTextId27, _guiToolsTextValue27, true);
				}
			} else if (entity.getData(OmnichefModVariables.PLAYER_VARIABLES).DiaryFoodFilter == 1) {
				if (entity instanceof Player _guiToolsLabelPlayer28 && _guiToolsLabelPlayer28.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu28) {
					String _guiToolsTextId28 = java.util.Objects.toString("food_filter", "");
					String _guiToolsTextValue28 = java.util.Objects.toString("Filter: Unlockable", "");
					_guiToolsLabelMenu28.sendMenuStateUpdate(_guiToolsLabelPlayer28, 0, "gui_tools:sized:" + _guiToolsTextId28, _guiToolsTextValue28, true);
					_guiToolsLabelMenu28.sendMenuStateUpdate(_guiToolsLabelPlayer28, 0, "gui_tools:multiline:" + _guiToolsTextId28, _guiToolsTextValue28, true);
				}
			} else if (entity.getData(OmnichefModVariables.PLAYER_VARIABLES).DiaryFoodFilter == 2) {
				if (entity instanceof Player _guiToolsLabelPlayer29 && _guiToolsLabelPlayer29.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu29) {
					String _guiToolsTextId29 = java.util.Objects.toString("food_filter", "");
					String _guiToolsTextValue29 = java.util.Objects.toString("Filter: Locked", "");
					_guiToolsLabelMenu29.sendMenuStateUpdate(_guiToolsLabelPlayer29, 0, "gui_tools:sized:" + _guiToolsTextId29, _guiToolsTextValue29, true);
					_guiToolsLabelMenu29.sendMenuStateUpdate(_guiToolsLabelPlayer29, 0, "gui_tools:multiline:" + _guiToolsTextId29, _guiToolsTextValue29, true);
				}
			} else {
				if (entity instanceof Player _guiToolsLabelPlayer30 && _guiToolsLabelPlayer30.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu30) {
					String _guiToolsTextId30 = java.util.Objects.toString("food_filter", "");
					String _guiToolsTextValue30 = java.util.Objects.toString("Filter: Discovered", "");
					_guiToolsLabelMenu30.sendMenuStateUpdate(_guiToolsLabelPlayer30, 0, "gui_tools:sized:" + _guiToolsTextId30, _guiToolsTextValue30, true);
					_guiToolsLabelMenu30.sendMenuStateUpdate(_guiToolsLabelPlayer30, 0, "gui_tools:multiline:" + _guiToolsTextId30, _guiToolsTextValue30, true);
				}
			}
			if (entity instanceof Player _guiToolsLabelPlayer34 && _guiToolsLabelPlayer34.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu34) {
				String _guiToolsTextId34 = java.util.Objects.toString("page", "");
				String _guiToolsTextValue34 = java.util.Objects.toString(("Page " + (int) (page + 1) + " / " + (int) Math.max(1, Math.floor((foodDataArray.size() + 17) / 18))), "");
				_guiToolsLabelMenu34.sendMenuStateUpdate(_guiToolsLabelPlayer34, 0, "gui_tools:sized:" + _guiToolsTextId34, _guiToolsTextValue34, true);
				_guiToolsLabelMenu34.sendMenuStateUpdate(_guiToolsLabelPlayer34, 0, "gui_tools:multiline:" + _guiToolsTextId34, _guiToolsTextValue34, true);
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
			if (entity instanceof Player _guiToolsLabelPlayer42 && _guiToolsLabelPlayer42.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu42) {
				String _guiToolsTextId42 = java.util.Objects.toString("tier_progress", "");
				String _guiToolsTextValue42 = java.util.Objects.toString(("Tier " + (int) tier + " | " + (int) discoveredCount + "/" + (int) allTierItems.size() + " unlocked"), "");
				_guiToolsLabelMenu42.sendMenuStateUpdate(_guiToolsLabelPlayer42, 0, "gui_tools:sized:" + _guiToolsTextId42, _guiToolsTextValue42, true);
				_guiToolsLabelMenu42.sendMenuStateUpdate(_guiToolsLabelPlayer42, 0, "gui_tools:multiline:" + _guiToolsTextId42, _guiToolsTextValue42, true);
			}
		}
	}
}