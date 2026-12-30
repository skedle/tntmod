package net.tntmaster.dreamscapes.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.tntmaster.dreamscapes.Dreamscapes;
import net.tntmaster.dreamscapes.entity.custom.PupfishEntity;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, Dreamscapes.MODID);

    public static final RegistryObject<EntityType<PupfishEntity>> PUPFISH =
            ENTITY_TYPES.register("pupfish", () -> EntityType.Builder.of(PupfishEntity::new, MobCategory.AMBIENT)
                    .sized(.3f, .6f).build("pupfish"));

    public static final RegistryObject<EntityType<PupfishEntity>> SHELBFISH =
            ENTITY_TYPES.register("shelbfish", () -> EntityType.Builder.of(PupfishEntity::new, MobCategory.AMBIENT)
                    .sized(.3f, .6f).build("shelbfish"));

    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }
}
