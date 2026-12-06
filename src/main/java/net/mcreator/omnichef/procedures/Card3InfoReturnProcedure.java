package net.mcreator.omnichef.procedures;

import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.core.component.DataComponents;

import net.mcreator.omnichef.network.OmnichefModVariables;
import net.mcreator.omnichef.init.OmnichefModMenus;

public class Card3InfoReturnProcedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		ItemStack card = ItemStack.EMPTY;
		String cardInfo = "";
		card = (entity instanceof Player _guiToolsDisplayPlayer0 && _guiToolsDisplayPlayer0.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsDisplayMenu0
				? _guiToolsDisplayMenu0.getMenuState(3, Integer.toString(2), ItemStack.EMPTY)
				: ItemStack.EMPTY).copy();
		if ((Food3RewardReturnProcedure.execute(entity)).equals("")) {
			return "";
		}
		cardInfo = "Tier " + new java.text.DecimalFormat("0").format(card.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("RecipeTier")) + "\n" + Food3NameReturnProcedure.execute(entity);
		if ((entity.getData(OmnichefModVariables.PLAYER_VARIABLES).FoodUnlockGroup).equals("INGREDIENT")) {
			cardInfo = cardInfo + "\n" + "Related: " + new java.text.DecimalFormat("0").format(card.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("RelatedCount")) + "\n" + "Unlocks: "
					+ new java.text.DecimalFormat("0").format(card.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("UnlocksCount"));
		}
		return cardInfo;
	}
}