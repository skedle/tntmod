package net.tntmaster.dreamscapes.block;

import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FlowerPotBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.tntmaster.dreamscapes.Dreamscapes;
import net.tntmaster.dreamscapes.block.custom.JaronaFlowerBlock;
import net.tntmaster.dreamscapes.block.custom.JaronaFlowerPotBlock;
import net.tntmaster.dreamscapes.block.custom.ModPortalBlock;
import net.tntmaster.dreamscapes.block.custom.TapePlayerBlock;
import net.tntmaster.dreamscapes.item.ModItems;
import net.tntmaster.dreamscapes.worldgen.dimension.ModDimensions;

import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, Dreamscapes.MODID);

    public static final RegistryObject<Block> SAPPHIRE_BLOCK = registerBlock("sapphire_block",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK).sound(SoundType.AMETHYST)));

    public static final RegistryObject<Block> TAPE_PLAYER = registerBlock("tape_player",
            () -> new TapePlayerBlock(BlockBehaviour.Properties.copy(Blocks.JUKEBOX).sound(SoundType.METAL)));

    public static final RegistryObject<Block> GOLDEN_FLOWER = registerBlock("golden_flower",
            () -> new JaronaFlowerBlock(() -> MobEffects.LUCK, 1,
                    BlockBehaviour.Properties.copy(Blocks.CORNFLOWER).noCollission().noOcclusion()));

    public static final RegistryObject<Block> POTTED_GOLDEN_FLOWER = BLOCKS.register("potted_golden_flower",
            () -> new JaronaFlowerPotBlock(() -> (FlowerPotBlock) Blocks.FLOWER_POT, ModBlocks.GOLDEN_FLOWER,
                    BlockBehaviour.Properties.copy(Blocks.POTTED_CORNFLOWER).noOcclusion()));

    public static final RegistryObject<Block> GUILT_PORTAL = registerBlock("guilt_portal",
            () -> new ModPortalBlock(ModDimensions.GUILT_LEVEL_KEY, BlockBehaviour.Properties.copy(Blocks.BEDROCK).noLootTable().noOcclusion()));

    public static final RegistryObject<Block> STAGE_PORTAL = registerBlock("stage_portal",
            () -> new ModPortalBlock(ModDimensions.STAGE_LEVEL_KEY, BlockBehaviour.Properties.copy(Blocks.BEDROCK).noLootTable().noOcclusion()));

    public static final RegistryObject<Block> MEMORY_PORTAL = registerBlock("memory_portal",
            () -> new ModPortalBlock(ModDimensions.MEMORY_LEVEL_KEY, BlockBehaviour.Properties.copy(Blocks.BEDROCK).noLootTable().noOcclusion()));

    public static final RegistryObject<Block> MARTYR_PORTAL = registerBlock("martyr_portal",
            () -> new ModPortalBlock(ModDimensions.MARTYR_LEVEL_KEY, BlockBehaviour.Properties.copy(Blocks.BEDROCK).noLootTable().noOcclusion()));

    public static final RegistryObject<Block> SKY_PORTAL = registerBlock("sky_portal",
            () -> new ModPortalBlock(ModDimensions.SKY_LEVEL_KEY, BlockBehaviour.Properties.copy(Blocks.BEDROCK).noLootTable().noOcclusion()));

    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block) {
        RegistryObject<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> RegistryObject<Item> registerBlockItem(String name, RegistryObject<T> block) {
        return ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
