package net.tntmaster.dreamscapes.worldgen.dimension;

import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.dimension.BuiltinDimensionTypes;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.dimension.LevelStem;
import net.minecraft.world.level.levelgen.FlatLevelSource;
import net.minecraft.world.level.levelgen.flat.FlatLayerInfo;
import net.minecraft.world.level.levelgen.flat.FlatLevelGeneratorSettings;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.tntmaster.dreamscapes.Dreamscapes;

import java.util.Optional;
import java.util.OptionalLong;

public class ModDimensions {

    public static final ResourceKey<LevelStem> GUILT_KEY = ResourceKey.create(Registries.LEVEL_STEM,
            new ResourceLocation(Dreamscapes.MODID, "guilt"));

    public static final ResourceKey<LevelStem> STAGE_KEY = ResourceKey.create(Registries.LEVEL_STEM,
            new ResourceLocation(Dreamscapes.MODID, "stage"));

    public static final ResourceKey<LevelStem> MEMORY_KEY = ResourceKey.create(Registries.LEVEL_STEM,
            new ResourceLocation(Dreamscapes.MODID, "memory"));

    public static final ResourceKey<LevelStem> MARTYR_KEY = ResourceKey.create(Registries.LEVEL_STEM,
            new ResourceLocation(Dreamscapes.MODID, "martyr"));

    public static final ResourceKey<LevelStem> SKY_KEY = ResourceKey.create(Registries.LEVEL_STEM,
            new ResourceLocation(Dreamscapes.MODID, "sky"));

    public static final ResourceKey<Level> GUILT_LEVEL_KEY = ResourceKey.create(Registries.DIMENSION,
            new ResourceLocation(Dreamscapes.MODID, "guilt"));

    public static final ResourceKey<Level> STAGE_LEVEL_KEY = ResourceKey.create(Registries.DIMENSION,
            new ResourceLocation(Dreamscapes.MODID, "stage"));

    public static final ResourceKey<Level> MEMORY_LEVEL_KEY = ResourceKey.create(Registries.DIMENSION,
            new ResourceLocation(Dreamscapes.MODID, "memory"));

    public static final ResourceKey<Level> MARTYR_LEVEL_KEY = ResourceKey.create(Registries.DIMENSION,
            new ResourceLocation(Dreamscapes.MODID, "martyr"));

    public static final ResourceKey<Level> SKY_LEVEL_KEY = ResourceKey.create(Registries.DIMENSION,
            new ResourceLocation(Dreamscapes.MODID, "sky"));

    public static final ResourceKey<DimensionType> DREAMSCAPES_DIM_TYPE = ResourceKey.create(Registries.DIMENSION_TYPE,
            new ResourceLocation(Dreamscapes.MODID, "dreamscapesdim_type"));

    public static void bootstrapType(BootstapContext<DimensionType> context) {
        context.register(DREAMSCAPES_DIM_TYPE, new DimensionType(
                OptionalLong.of(12000), // fixedTime
                false, // hasSkylight
                false, // hasCeiling
                false, // ultraWarm
                false, // natural
                1.0, // coordinateScale
                true, // bedWorks
                false, // respawnAnchorWorks
                0, // minY
                256, // height
                256, // logicalHeight
                BlockTags.INFINIBURN_OVERWORLD, // infiniburn
                BuiltinDimensionTypes.OVERWORLD_EFFECTS, // effectsLocation
                1.0f, // ambientLight
                new DimensionType.MonsterSettings(false, false, ConstantInt.of(0), 0)));
    }

    public static void dreamscapeBootstrapStem(BootstapContext<LevelStem> context) {
        HolderGetter<Biome> biomeRegistry = context.lookup(Registries.BIOME);
        HolderGetter<DimensionType> dimTypes = context.lookup(Registries.DIMENSION_TYPE);
        HolderGetter<PlacedFeature> placedFeatureRegistry = context.lookup(Registries.PLACED_FEATURE);

        FlatLevelGeneratorSettings flatLevelGeneratorSettings = new FlatLevelGeneratorSettings(Optional.empty(), biomeRegistry.getOrThrow(Biomes.THE_VOID),
                FlatLevelGeneratorSettings.createLakesList(placedFeatureRegistry));

        flatLevelGeneratorSettings.getLayersInfo().add(new FlatLayerInfo(1, Blocks.AIR));

        FlatLevelSource voidLevelGenerator = new FlatLevelSource(flatLevelGeneratorSettings);

        LevelStem stem = new LevelStem(dimTypes.getOrThrow(ModDimensions.DREAMSCAPES_DIM_TYPE), voidLevelGenerator);

        context.register(GUILT_KEY, stem);
        context.register(STAGE_KEY, stem);
        context.register(MEMORY_KEY, stem);
        context.register(MARTYR_KEY, stem);
        context.register(SKY_KEY, stem);
    }
}