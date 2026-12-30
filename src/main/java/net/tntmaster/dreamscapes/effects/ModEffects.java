package net.tntmaster.dreamscapes.effects;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.tntmaster.dreamscapes.Dreamscapes;
import net.tntmaster.dreamscapes.effects.custom.LeechMobEffect;

import java.util.UUID;

public class ModEffects {

    public static final DeferredRegister<MobEffect> EFFECTS =
            DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, Dreamscapes.MODID);

    public static final RegistryObject<MobEffect> LEECH = EFFECTS.register("leech",
            () -> new LeechMobEffect(MobEffectCategory.HARMFUL, 100).addAttributeModifier(Attributes.MAX_HEALTH, UUID.randomUUID().toString(), -0.5, AttributeModifier.Operation.MULTIPLY_TOTAL ));

    public static void  register(IEventBus eventBus) {
        EFFECTS.register(eventBus);
    }
}