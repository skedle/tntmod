package net.tntmaster.dreamscapes.entity.client;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.tntmaster.dreamscapes.Dreamscapes;
import net.tntmaster.dreamscapes.entity.custom.PupfishEntity;

public class ShelbFishRenderer extends MobRenderer<PupfishEntity, PupfishModel<PupfishEntity>> {

    public ShelbFishRenderer(EntityRendererProvider.Context pContext) {
        super(pContext, new PupfishModel<>(pContext.bakeLayer(ModModelLayers.PUPFISH_LAYER)), .3f);
    }

    @Override
    public ResourceLocation getTextureLocation(PupfishEntity pEntity) {
        return new ResourceLocation(Dreamscapes.MODID, "textures/entity/shelbfish.png");
    }
}
