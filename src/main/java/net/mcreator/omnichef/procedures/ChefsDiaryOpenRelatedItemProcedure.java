package net.mcreator.omnichef.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.core.registries.BuiltInRegistries;

import net.mcreator.omnichef.network.OmnichefModVariables;
import net.mcreator.omnichef.init.OmnichefModMenus;

public class ChefsDiaryOpenRelatedItemProcedure {
	public static void execute(LevelAccessor world, Entity entity, double maskedDisplayID, double normalDisplayID) {
		if (entity == null)
			return;
		ItemStack selectedStack = ItemStack.EMPTY;
		String selectedID = "";
		com.google.gson.JsonObject databaseObject = new com.google.gson.JsonObject();
		com.google.gson.JsonObject itemData = new com.google.gson.JsonObject();
		if (!world.isClientSide()) {
			selectedStack = (entity instanceof Player _guiToolsDisplayPlayer1 && _guiToolsDisplayPlayer1.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsDisplayMenu1
					? _guiToolsDisplayMenu1.getMenuState(3, Integer.toString((int) normalDisplayID), ItemStack.EMPTY)
					: ItemStack.EMPTY).copy();
			if (selectedStack.getItem() == ItemStack.EMPTY.getItem()) {
				selectedStack = (entity instanceof Player _guiToolsDisplayPlayer4 && _guiToolsDisplayPlayer4.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsDisplayMenu4
						? _guiToolsDisplayMenu4.getMenuState(3, Integer.toString((int) maskedDisplayID), ItemStack.EMPTY)
						: ItemStack.EMPTY).copy();
			}
			if (!(selectedStack.getItem() == ItemStack.EMPTY.getItem())) {
				selectedID = BuiltInRegistries.ITEM.getKey(selectedStack.getItem()).toString();
				databaseObject = ReadFoodDatabaseProcedure.execute(world);
				itemData = GetDiaryItemDataProcedure.execute(databaseObject, selectedID);
				if (itemData.has("id")) {
					if (normalDisplayID >= 10 && normalDisplayID <= 14) {
						{
							OmnichefModVariables.PlayerVariables _vars = entity.getData(OmnichefModVariables.PLAYER_VARIABLES);
							_vars.DiaryRelatedSourceID = entity.getData(OmnichefModVariables.PLAYER_VARIABLES).DiarySelectedItem;
							_vars.markSyncDirty();
						}
					} else {
						{
							OmnichefModVariables.PlayerVariables _vars = entity.getData(OmnichefModVariables.PLAYER_VARIABLES);
							_vars.DiaryRelatedSourceID = "";
							_vars.markSyncDirty();
						}
					}
					{
						OmnichefModVariables.PlayerVariables _vars = entity.getData(OmnichefModVariables.PLAYER_VARIABLES);
						_vars.DiarySelectedItem = selectedID;
						_vars.DiaryRecipeIndex = GetDiaryRelatedRecipeIndexProcedure.execute(itemData, entity.getData(OmnichefModVariables.PLAYER_VARIABLES).DiaryRelatedSourceID);
						_vars.DiaryDependentFilter = 0;
						_vars.DiaryDependentPage = 0;
						_vars.markSyncDirty();
					}
					FillChefsDiaryItemDetailProcedure.execute(world, entity);
				}
			}
		}
	}
}