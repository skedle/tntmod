package net.tntmaster.dreamscapes.event;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.tntmaster.dreamscapes.Dreamscapes;
import net.tntmaster.dreamscapes.entity.client.ModModelLayers;
import net.tntmaster.dreamscapes.entity.client.PupfishModel;

@Mod.EventBusSubscriber(modid = Dreamscapes.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ModEventBusClientEvent {

    @SubscribeEvent
    public static void  registerLayer(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(ModModelLayers.PUPFISH_LAYER, PupfishModel::createBodyLayer);
        event.registerLayerDefinition(ModModelLayers.SHELB_FISH_LAYER, PupfishModel::createBodyLayer);
    }
}
