package net.tntmaster.dreamscapes.datagen;

import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.client.model.generators.ItemModelBuilder;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.RegistryObject;
import net.tntmaster.dreamscapes.Dreamscapes;
import net.tntmaster.dreamscapes.block.ModBlocks;
import net.tntmaster.dreamscapes.item.ModItems;

public class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, Dreamscapes.MODID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        simpleItem(ModItems.ROUGH_SAPPHIRE);
        simpleItem(ModItems.CUT_SAPPHIRE);
        simpleItem(ModItems.SAPPHIRE_LENS);
        simpleItem(ModItems.WORLD_ESSENCE);
        simpleItem(ModItems.MOON_ESSENCE);
        simpleItem(ModItems.EMPTY_BOTTLE);
        simpleItem(ModItems.CAMELLIA);
        simpleItem(ModItems.RUNE1);
        simpleItem(ModItems.TICKET);

        simpleItem(ModItems.PARASITE);
        simpleItem(ModItems.LEDGBAR);

        simpleItem(ModItems.TALLOW);

        simpleItem(ModItems.PUPFISH_SPAWN_EGG);
        simpleItem(ModItems.SHELBFISH_SPAWN_EGG);

        simpleItem(ModItems.OWL_MASK);
        simpleItem(ModItems.OGRE_MASK);

        simpleBlockItemTexture(ModBlocks.GOLDEN_FLOWER);

    }
    private ItemModelBuilder simpleItem(RegistryObject<Item> item) {
        return withExistingParent(item.getId().getPath(),
                new ResourceLocation("item/generated")).texture("layer0",
                new ResourceLocation(Dreamscapes.MODID, "item/" + item.getId().getPath()));
    }

    private ItemModelBuilder simpleBlockItemTexture(RegistryObject<Block> item) {
        return withExistingParent(item.getId().getPath(),
                new ResourceLocation("item/generated")).texture("layer0",
                new ResourceLocation(Dreamscapes.MODID, "block/" + item.getId().getPath()));
    }
}
