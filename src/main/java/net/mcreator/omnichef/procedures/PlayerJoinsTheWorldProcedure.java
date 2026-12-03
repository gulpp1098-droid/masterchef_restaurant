package net.mcreator.omnichef.procedures;

import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.ChatFormatting;

import net.mcreator.omnichef.network.OmnichefModVariables;

import javax.annotation.Nullable;

@EventBusSubscriber
public class PlayerJoinsTheWorldProcedure {
	@SubscribeEvent
	public static void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event) {
		execute(event, event.getEntity().level(), event.getEntity());
	}

	public static void execute(LevelAccessor world, Entity entity) {
		execute(null, world, entity);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		if (!entity.getData(OmnichefModVariables.PLAYER_VARIABLES).BookGained) {
			if (entity instanceof ServerPlayer _player) {
				AdvancementHolder _adv = _player.server.getAdvancements().get(ResourceLocation.parse("omnichef:cooking_time"));
				if (_adv != null) {
					AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
					if (!_ap.isDone()) {
						for (String criteria : _ap.getRemainingCriteria())
							_player.getAdvancements().award(_adv, criteria);
					}
				}
			}
			{
				OmnichefModVariables.PlayerVariables _vars = entity.getData(OmnichefModVariables.PLAYER_VARIABLES);
				_vars.BookGained = true;
				_vars.markSyncDirty();
			}
		}
		if (OmnichefModVariables.MapVariables.get(world).ModDataReady) {
			RefreshDiscoveryProgressStateProcedure.execute(world, entity);
			CreateOverlayDataTransferProcedure.execute(world, entity);
			SendFoodRolesToPlayerProcedure.execute(world, entity, ReadFoodDatabaseProcedure.execute(world));
			SendFoodTooltipStatesToPlayerProcedure.execute(world, entity, ReadFoodDatabaseProcedure.execute(world));
		} else {
			if (entity instanceof Player _player3 && !_player3.level().isClientSide())
				_player3.displayClientMessage(Component.literal("[Omnichef] Failed to load restaurant data. Restaurant features are unavailable. See latest.log for details.").withStyle(ChatFormatting.RED), true);
		}
	}
}