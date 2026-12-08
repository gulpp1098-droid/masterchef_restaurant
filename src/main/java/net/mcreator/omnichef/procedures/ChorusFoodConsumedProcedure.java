package net.mcreator.omnichef.procedures;

import net.minecraft.world.entity.Entity;

public class ChorusFoodConsumedProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		Entity teleportEntity = null;
		teleportEntity = entity;
		if (teleportEntity instanceof net.minecraft.world.entity.LivingEntity eater && eater.level() instanceof net.minecraft.server.level.ServerLevel level) {
			var random = eater.getRandom();
			int minY = level.getMinBuildHeight();
			int maxY = minY + level.getLogicalHeight() - 1;
			for (int attempt = 0; attempt < 16; attempt++) {
				double targetX = eater.getX() + random.nextDouble() * 16.0 - 8.0;
				double targetY = net.minecraft.util.Mth.clamp(eater.getY() + random.nextInt(16) - 8, minY, maxY);
				double targetZ = eater.getZ() + random.nextDouble() * 16.0 - 8.0;
				if (eater.isPassenger()) {
					eater.stopRiding();
				}
				var origin = eater.position();
				var teleportEvent = net.neoforged.neoforge.event.EventHooks.onChorusFruitTeleport(eater, targetX, targetY, targetZ);
				if (teleportEvent.isCanceled()) {
					break;
				}
				if (eater.randomTeleport(teleportEvent.getTargetX(), teleportEvent.getTargetY(), teleportEvent.getTargetZ(), true)) {
					level.gameEvent(net.minecraft.world.level.gameevent.GameEvent.TELEPORT, origin, net.minecraft.world.level.gameevent.GameEvent.Context.of(eater));
					level.playSound(null, eater.getX(), eater.getY(), eater.getZ(), net.minecraft.sounds.SoundEvents.CHORUS_FRUIT_TELEPORT, net.minecraft.sounds.SoundSource.PLAYERS, 1.0F, 1.0F);
					eater.resetFallDistance();
					break;
				}
			}
		}
	}
}