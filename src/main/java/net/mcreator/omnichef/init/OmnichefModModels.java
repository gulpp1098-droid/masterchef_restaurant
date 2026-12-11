/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.omnichef.init;

import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.mcreator.omnichef.client.model.*;

@EventBusSubscriber(Dist.CLIENT)
public class OmnichefModModels {
	@SubscribeEvent
	public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
		event.registerLayerDefinition(Modelchefs_leggings.LAYER_LOCATION, Modelchefs_leggings::createBodyLayer);
		event.registerLayerDefinition(ModelClientBase.LAYER_LOCATION, ModelClientBase::createBodyLayer);
		event.registerLayerDefinition(ModelRestaurantArea.LAYER_LOCATION, ModelRestaurantArea::createBodyLayer);
		event.registerLayerDefinition(ModelRestaurantEdge.LAYER_LOCATION, ModelRestaurantEdge::createBodyLayer);
		event.registerLayerDefinition(ModelClientHatCap.LAYER_LOCATION, ModelClientHatCap::createBodyLayer);
		event.registerLayerDefinition(ModelClientFat.LAYER_LOCATION, ModelClientFat::createBodyLayer);
		event.registerLayerDefinition(ModelChairMob.LAYER_LOCATION, ModelChairMob::createBodyLayer);
		event.registerLayerDefinition(ModelClientCowboyHat.LAYER_LOCATION, ModelClientCowboyHat::createBodyLayer);
		event.registerLayerDefinition(Modelchefs_chestplate.LAYER_LOCATION, Modelchefs_chestplate::createBodyLayer);
		event.registerLayerDefinition(Modelchefs_hat.LAYER_LOCATION, Modelchefs_hat::createBodyLayer);
		event.registerLayerDefinition(ModelClientNormal.LAYER_LOCATION, ModelClientNormal::createBodyLayer);
		event.registerLayerDefinition(ModelCriticBase.LAYER_LOCATION, ModelCriticBase::createBodyLayer);
		event.registerLayerDefinition(Modelchefs_boots.LAYER_LOCATION, Modelchefs_boots::createBodyLayer);
	}
}