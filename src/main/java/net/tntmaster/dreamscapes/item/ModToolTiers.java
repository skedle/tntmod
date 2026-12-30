package net.tntmaster.dreamscapes.item;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.common.ForgeTier;
import net.minecraftforge.common.TierSortingRegistry;
import net.tntmaster.dreamscapes.Dreamscapes;
import net.tntmaster.dreamscapes.util.ModTags;

import java.util.List;

public class ModToolTiers {
    public static final Tier WORLD_ESSENCE = TierSortingRegistry.registerTier(
            new ForgeTier(5,3000,2f,17f,20,
                    ModTags.Blocks.NEEDS_WORLD_ESSENCE_TOOL, () -> Ingredient.of(ModItems.WORLD_ESSENCE.get())),
            new ResourceLocation(Dreamscapes.MODID, "world_essence"), List.of(Tiers.NETHERITE), List.of());
}
