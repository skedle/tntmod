package net.tntmaster.dreamscapes.event;

import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.tntmaster.dreamscapes.Dreamscapes;
import net.tntmaster.dreamscapes.entity.ModEntities;
import net.tntmaster.dreamscapes.entity.custom.PupfishEntity;

@Mod.EventBusSubscriber(modid = Dreamscapes.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)

public class ModEventBusEvent {

    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.PUPFISH.get(), PupfishEntity.createAttributes().build());
        event.put(ModEntities.SHELBFISH.get(), PupfishEntity.createAttributes().build());
    }
}

