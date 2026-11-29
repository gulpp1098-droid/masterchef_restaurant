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
		pageCount = Math.max(1, Math.floor(dependentItems.size() / (int) 5));
		{
			OmnichefModVariables.PlayerVariables _vars = entity.getData(OmnichefModVariables.PLAYER_VARIABLES);
			_vars.DiaryDependentPage = Math.max(0, Math.min(entity.getData(OmnichefModVariables.PLAYER_VARIABLES).DiaryDependentPage, pageCount - 1));
			_vars.markSyncDirty();
		}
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
		if (entity instanceof Player _guiToolsLabelPlayer7 && _guiToolsLabelPlayer7.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu7) {
			_guiToolsLabelMenu7.sendMenuStateUpdate(_guiToolsLabelPlayer7, 0, "gui_tools:sized:" + java.util.Objects.toString("sized_text_label_text_label_copy_copy_copy_copy_copy_2", ""),
					java.util.Objects.toString(("Unlocks " + (int) newRecipesCount + " new recipes"), ""), true);
		}
		for (int _i1 = 0; _i1 < 5; _i1++) {
			if (entity instanceof Player _player && _player.containerMenu instanceof OmnichefModMenus.MenuAccessor _menu) {
				ItemStack _displayStack8 = new ItemStack(Blocks.AIR).copy();
				_menu.sendMenuStateUpdate(_player, 3, Integer.toString((int) (rowIndex + 10)), _displayStack8, true);
				ItemStack _displayStack9 = new ItemStack(Blocks.AIR).copy();
				_menu.sendMenuStateUpdate(_player, 3, Integer.toString((int) (rowIndex + 24)), _displayStack9, true);
			}
			if (entity instanceof Player _guiToolsLabelPlayer10 && _guiToolsLabelPlayer10.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu10) {
				_guiToolsLabelMenu10.sendMenuStateUpdate(_guiToolsLabelPlayer10, 0, "gui_tools:sized:" + java.util.Objects.toString(("dependent_row_" + new java.text.DecimalFormat("0").format(rowIndex)), ""), java.util.Objects.toString("", ""),
						true);
			}
			itemIndex = entity.getData(OmnichefModVariables.PLAYER_VARIABLES).DiaryDependentPage * 5 + rowIndex;
			if (itemIndex < dependentItems.size()) {
				candidateID = dependentItems.get((int) itemIndex).getAsString();
				displayStack = new ItemStack(BuiltInRegistries.ITEM.get(ResourceLocation.parse((candidateID).toLowerCase(java.util.Locale.ENGLISH)))).copy();
				itemState = GetDiaryItemStateProcedure.execute(availableInputs, databaseObject, foodStage, ingredientStage, candidateID);
				if (itemState == 3) {
					if (entity instanceof Player _player && _player.containerMenu instanceof OmnichefModMenus.MenuAccessor _menu) {
						ItemStack _displayStack14 = displayStack.copy();
						_menu.sendMenuStateUpdate(_player, 3, Integer.toString((int) (rowIndex + 10)), _displayStack14, true);
					}
					nameColor = "\u00A72";
				} else {
					if (entity instanceof Player _player && _player.containerMenu instanceof OmnichefModMenus.MenuAccessor _menu) {
						ItemStack _displayStack15 = displayStack.copy();
						_menu.sendMenuStateUpdate(_player, 3, Integer.toString((int) (rowIndex + 24)), _displayStack15, true);
					}
					if (itemState == 1) {
						nameColor = "\u00A76";
					} else {
						nameColor = "\u00A74";
					}
				}
				if (entity instanceof Player _guiToolsLabelPlayer18 && _guiToolsLabelPlayer18.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu18) {
					_guiToolsLabelMenu18.sendMenuStateUpdate(_guiToolsLabelPlayer18, 0, "gui_tools:sized:" + java.util.Objects.toString(("dependent_row_" + new java.text.DecimalFormat("0").format(rowIndex)), ""), java.util.Objects.toString(
							(nameColor + "" + (displayStack.getDisplayName().getString()).substring((int) (displayStack.getDisplayName().getString()).indexOf("[") + "[".length(), (int) (displayStack.getDisplayName().getString()).indexOf("]"))), ""),
							true);
				}
			}
			rowIndex = rowIndex + 1;
		}
		if (entity instanceof Player _guiToolsLabelPlayer20 && _guiToolsLabelPlayer20.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu20) {
			_guiToolsLabelMenu20.sendMenuStateUpdate(_guiToolsLabelPlayer20, 0, "gui_tools:sized:" + java.util.Objects.toString("sized_text_label_text_label_copy_copy_copy_copy_copy", ""),
					java.util.Objects.toString(("Related recipes: " + new java.text.DecimalFormat("0").format(dependentItems.size())), ""), true);
		}
		if (entity instanceof Player _guiToolsLabelPlayer21 && _guiToolsLabelPlayer21.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu21) {
			_guiToolsLabelMenu21.sendMenuStateUpdate(_guiToolsLabelPlayer21, 0, "gui_tools:sized:" + java.util.Objects.toString("sized_text_label_page_1_1", ""),
					java.util.Objects.toString(("Page " + new java.text.DecimalFormat("0").format(entity.getData(OmnichefModVariables.PLAYER_VARIABLES).DiaryDependentPage + 1) + " / " + new java.text.DecimalFormat("0").format(pageCount)), ""), true);
		}
	}
}