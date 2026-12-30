package net.tntmaster.dreamscapes.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.tntmaster.dreamscapes.Dreamscapes;
import net.tntmaster.dreamscapes.item.ModItems;
import net.tntmaster.dreamscapes.util.ModTags;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModItemTagGenerator extends ItemTagsProvider {
    public ModItemTagGenerator(PackOutput pOutput, CompletableFuture<HolderLookup.Provider> pLookupProvider, CompletableFuture<TagLookup<Block>> pBlockTags, @Nullable ExistingFileHelper existingFileHelper) {
        super(pOutput, pLookupProvider, pBlockTags, Dreamscapes.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider pProvider) {


        this.tag(ModTags.Items.TAPE_ITEM)
                .add(ModItems.TEST_TAPE.get())
                .add(ModItems.TAPE_BRAIN_DAMAGE.get())
                .add(ModItems.TAPE_DISCO_GIRL.get())
                .add(ModItems.TAPE_SPEAR_OF_JUSTICE.get());


    }

}
