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

public class FillChefsDiaryDependentsProcedure {
	public static void execute(LevelAccessor world, Entity entity, com.google.gson.JsonObject databaseObject) {
		if (entity == null || databaseObject == null)
			return;
		com.google.gson.JsonArray dependentItems = new com.google.gson.JsonArray();
		com.google.gson.JsonArray discoveredItems = new com.google.gson.JsonArray();
		com.google.gson.JsonArray availableInputs = new com.google.gson.JsonArray();
		com.google.gson.JsonArray simulatedDiscovered = new com.google.gson.JsonArray();
		com.google.gson.JsonArray simulatedAvailable = new com.google.gson.JsonArray();
		com.google.gson.JsonArray filteredItems = new com.google.gson.JsonArray();
		String candidateID = "";
		String nameColor = "";
		String selectedDiscoveryID = "";
		ItemStack displayStack = ItemStack.EMPTY;
		double rowIndex = 0;
		double itemIndex = 0;
		double pageCount = 0;
		double restaurantIndex = 0;
		double ingredientStage = 0;
		double foodStage = 0;
		double itemState = 0;
		double newRecipesCount = 0;
		double checkIndex = 0;
		dependentItems = GetDiaryDependentItemsProcedure.execute(databaseObject, entity.getData(OmnichefModVariables.PLAYER_VARIABLES).DiarySelectedItem);
		discoveredItems = GetDiscoveredItemsProcedure.execute(world, entity);
		availableInputs = GetAvailableRecipeInputsProcedure.execute(discoveredItems, databaseObject);
		restaurantIndex = RestaurantIndexSearchByIDProcedure.execute(world, entity.getData(OmnichefModVariables.PLAYER_VARIABLES).Restaurant_ID);
		ingredientStage = -1;
		foodStage = -1;
		if (restaurantIndex >= 0) {
			ingredientStage = GetRestaurantNumberParameterProcedure.execute(restaurantIndex, "restaurants", OmnichefModVariables.MapVariables.get(world).RestaurantFood_File_Name, OmnichefModVariables.MapVariables.get(world).Restaurant_Info_Path,
					"ingredient_stage_tier");
			foodStage = GetRestaurantNumberParameterProcedure.execute(restaurantIndex, "restaurants", OmnichefModVariables.MapVariables.get(world).RestaurantFood_File_Name, OmnichefModVariables.MapVariables.get(world).Restaurant_Info_Path,
					"food_stage_tier");
		}
		if (IsFoodInDatabaseProcedure.execute(databaseObject, entity.getData(OmnichefModVariables.PLAYER_VARIABLES).DiarySelectedItem)) {
			selectedDiscoveryID = GetFoodDiscoveryIDProcedure.execute(databaseObject, entity.getData(OmnichefModVariables.PLAYER_VARIABLES).DiarySelectedItem);
			simulatedDiscovered = discoveredItems.deepCopy();
			simulatedDiscovered.add(selectedDiscoveryID);
			simulatedAvailable = GetAvailableRecipeInputsProcedure.execute(simulatedDiscovered, databaseObject);
			for (int _i1 = 0; _i1 < (int) dependentItems.size(); _i1++) {
				candidateID = dependentItems.get((int) checkIndex).getAsString();
				if (GetDiaryItemStateProcedure.execute(availableInputs, databaseObject, foodStage, ingredientStage, candidateID) == 2) {
					if (GetDiaryItemStateProcedure.execute(simulatedAvailable, databaseObject, foodStage, ingredientStage, candidateID) == 1) {
						newRecipesCount = newRecipesCount + 1;
					}
				}
				checkIndex = checkIndex + 1;
			}
		}
		if (newRecipesCount > 0) {
			if (entity instanceof Player _guiToolsLabelPlayer5 && _guiToolsLabelPlayer5.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu5) {
				_guiToolsLabelMenu5.sendMenuStateUpdate(_guiToolsLabelPlayer5, 0, "gui_tools:sized:" + java.util.Objects.toString("sized_text_label_text_label_copy_copy_copy_copy_copy_2", ""),
						java.util.Objects.toString(("Unlocks " + (int) newRecipesCount + " new recipes"), ""), true);
			}
		} else {
			if (entity instanceof Player _guiToolsLabelPlayer6 && _guiToolsLabelPlayer6.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu6) {
				_guiToolsLabelMenu6.sendMenuStateUpdate(_guiToolsLabelPlayer6, 0, "gui_tools:sized:" + java.util.Objects.toString("sized_text_label_text_label_copy_copy_copy_copy_copy_2", ""), java.util.Objects.toString("", ""), true);
			}
		}
		checkIndex = 0;
		for (int _i1 = 0; _i1 < (int) dependentItems.size(); _i1++) {
			candidateID = dependentItems.get((int) checkIndex).getAsString();
			itemState = GetDiaryItemStateProcedure.execute(availableInputs, databaseObject, foodStage, ingredientStage, candidateID);
			if (entity.getData(OmnichefModVariables.PLAYER_VARIABLES).DiaryDependentFilter == 0 || entity.getData(OmnichefModVariables.PLAYER_VARIABLES).DiaryDependentFilter == itemState) {
				filteredItems.add(candidateID);
			}
			checkIndex = checkIndex + 1;
		}
		pageCount = Math.max(1, Math.floor((filteredItems.size() + 4) / (int) 5));
		{
			OmnichefModVariables.PlayerVariables _vars = entity.getData(OmnichefModVariables.PLAYER_VARIABLES);
			_vars.DiaryDependentPage = Math.max(0, Math.min(entity.getData(OmnichefModVariables.PLAYER_VARIABLES).DiaryDependentPage, pageCount - 1));
			_vars.markSyncDirty();
		}
		for (int _i1 = 0; _i1 < 5; _i1++) {
			if (entity instanceof Player _player && _player.containerMenu instanceof OmnichefModMenus.MenuAccessor _menu) {
				ItemStack _displayStack12 = new ItemStack(Blocks.AIR).copy();
				_menu.sendMenuStateUpdate(_player, 3, Integer.toString((int) (rowIndex + 10)), _displayStack12, true);
				ItemStack _displayStack13 = new ItemStack(Blocks.AIR).copy();
				_menu.sendMenuStateUpdate(_player, 3, Integer.toString((int) (rowIndex + 24)), _displayStack13, true);
			}
			if (entity instanceof Player _guiToolsLabelPlayer14 && _guiToolsLabelPlayer14.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu14) {
				_guiToolsLabelMenu14.sendMenuStateUpdate(_guiToolsLabelPlayer14, 0, "gui_tools:sized:" + java.util.Objects.toString(("dependent_row_" + new java.text.DecimalFormat("0").format(rowIndex)), ""), java.util.Objects.toString("", ""),
						true);
			}
			itemIndex = entity.getData(OmnichefModVariables.PLAYER_VARIABLES).DiaryDependentPage * 5 + rowIndex;
			if (itemIndex < filteredItems.size()) {
				candidateID = filteredItems.get((int) itemIndex).getAsString();
				displayStack = new ItemStack(BuiltInRegistries.ITEM.get(ResourceLocation.parse((candidateID).toLowerCase(java.util.Locale.ENGLISH)))).copy();
				itemState = GetDiaryItemStateProcedure.execute(availableInputs, databaseObject, foodStage, ingredientStage, candidateID);
				if (itemState == 3) {
					if (entity instanceof Player _player && _player.containerMenu instanceof OmnichefModMenus.MenuAccessor _menu) {
						ItemStack _displayStack18 = displayStack.copy();
						_menu.sendMenuStateUpdate(_player, 3, Integer.toString((int) (rowIndex + 10)), _displayStack18, true);
					}
					nameColor = "\u00A72";
				} else {
					if (entity instanceof Player _player && _player.containerMenu instanceof OmnichefModMenus.MenuAccessor _menu) {
						ItemStack _displayStack19 = displayStack.copy();
						_menu.sendMenuStateUpdate(_player, 3, Integer.toString((int) (rowIndex + 24)), _displayStack19, true);
					}
					if (itemState == 1) {
						nameColor = "\u00A76";
					} else {
						nameColor = "\u00A74";
					}
				}
				if (entity instanceof Player _guiToolsLabelPlayer22 && _guiToolsLabelPlayer22.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu22) {
					_guiToolsLabelMenu22.sendMenuStateUpdate(_guiToolsLabelPlayer22, 0, "gui_tools:sized:" + java.util.Objects.toString(("dependent_row_" + new java.text.DecimalFormat("0").format(rowIndex)), ""), java.util.Objects.toString(
							(nameColor + "" + (displayStack.getDisplayName().getString()).substring((int) (displayStack.getDisplayName().getString()).indexOf("[") + "[".length(), (int) (displayStack.getDisplayName().getString()).indexOf("]"))), ""),
							true);
				}
			}
			rowIndex = rowIndex + 1;
		}
		if (entity instanceof Player _guiToolsLabelPlayer24 && _guiToolsLabelPlayer24.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu24) {
			_guiToolsLabelMenu24.sendMenuStateUpdate(_guiToolsLabelPlayer24, 0, "gui_tools:sized:" + java.util.Objects.toString("sized_text_label_text_label_copy_copy_copy_copy_copy", ""),
					java.util.Objects.toString(("Related recipes: " + new java.text.DecimalFormat("0").format(dependentItems.size())), ""), true);
		}
		if (entity instanceof Player _guiToolsLabelPlayer25 && _guiToolsLabelPlayer25.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu25) {
			_guiToolsLabelMenu25.sendMenuStateUpdate(_guiToolsLabelPlayer25, 0, "gui_tools:sized:" + java.util.Objects.toString("sized_text_label_page_1_1", ""),
					java.util.Objects.toString(("Page " + new java.text.DecimalFormat("0").format(entity.getData(OmnichefModVariables.PLAYER_VARIABLES).DiaryDependentPage + 1) + " / " + new java.text.DecimalFormat("0").format(pageCount)), ""), true);
		}
		if (entity.getData(OmnichefModVariables.PLAYER_VARIABLES).DiaryDependentFilter == 0) {
			if (entity instanceof Player _guiToolsLabelPlayer26 && _guiToolsLabelPlayer26.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu26) {
				_guiToolsLabelMenu26.sendMenuStateUpdate(_guiToolsLabelPlayer26, 0, "gui_tools:sized:" + java.util.Objects.toString("sized_text_label_text_label_copy_copy_copy_copy_copy_copy", ""), java.util.Objects.toString("Filter: All", ""),
						true);
			}
		} else if (entity.getData(OmnichefModVariables.PLAYER_VARIABLES).DiaryDependentFilter == 1) {
			if (entity instanceof Player _guiToolsLabelPlayer27 && _guiToolsLabelPlayer27.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu27) {
				_guiToolsLabelMenu27.sendMenuStateUpdate(_guiToolsLabelPlayer27, 0, "gui_tools:sized:" + java.util.Objects.toString("sized_text_label_text_label_copy_copy_copy_copy_copy_copy", ""),
						java.util.Objects.toString("Filter: Unlockable", ""), true);
			}
		} else if (entity.getData(OmnichefModVariables.PLAYER_VARIABLES).DiaryDependentFilter == 2) {
			if (entity instanceof Player _guiToolsLabelPlayer28 && _guiToolsLabelPlayer28.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu28) {
				_guiToolsLabelMenu28.sendMenuStateUpdate(_guiToolsLabelPlayer28, 0, "gui_tools:sized:" + java.util.Objects.toString("sized_text_label_text_label_copy_copy_copy_copy_copy_copy", ""), java.util.Objects.toString("Filter: Locked", ""),
						true);
			}
		} else {
			if (entity instanceof Player _guiToolsLabelPlayer29 && _guiToolsLabelPlayer29.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu29) {
				_guiToolsLabelMenu29.sendMenuStateUpdate(_guiToolsLabelPlayer29, 0, "gui_tools:sized:" + java.util.Objects.toString("sized_text_label_text_label_copy_copy_copy_copy_copy_copy", ""),
						java.util.Objects.toString("Filter: Discovered", ""), true);
			}
		}
	}
}