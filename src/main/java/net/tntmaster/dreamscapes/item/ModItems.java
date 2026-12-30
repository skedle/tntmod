package net.tntmaster.dreamscapes.item;

import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.SwordItem;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.tntmaster.dreamscapes.Dreamscapes;
import net.tntmaster.dreamscapes.entity.ModEntities;
import net.tntmaster.dreamscapes.item.custom.FuelItem;
import net.tntmaster.dreamscapes.item.custom.LedgBarItem;
import net.tntmaster.dreamscapes.item.custom.ModItemTeleporter;
import net.tntmaster.dreamscapes.item.custom.TapeItem;
import net.tntmaster.dreamscapes.sound.ModSounds;
import net.tntmaster.dreamscapes.worldgen.dimension.ModDimensions;

public class ModItems {
    // Items

    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, Dreamscapes.MODID);

    public static final RegistryObject<Item> ROUGH_SAPPHIRE = ITEMS.register("rough_sapphire",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> CUT_SAPPHIRE = ITEMS.register("cut_sapphire",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> SAPPHIRE_LENS = ITEMS.register("sapphire_lens",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> WORLD_ESSENCE = ITEMS.register("world_essence",
            () -> new Item(new Item.Properties().rarity(Rarity.RARE)));

    public static final RegistryObject<Item> MOON_ESSENCE = ITEMS.register("moon_essence",
            () -> new Item(new Item.Properties().rarity(Rarity.RARE)));

    public static final RegistryObject<Item> EMPTY_BOTTLE = ITEMS.register("empty_bottle",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> CAMELLIA = ITEMS.register("camellia",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> RUNE1 = ITEMS.register("rune1",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> TICKET = ITEMS.register("ticket",
            () -> new Item(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC)));

    // --------------------------------------------------------------------------------------------------------------------------------
    // Food

    public static final RegistryObject<Item> PARASITE = ITEMS.register("parasite",
            () -> new Item(new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON).food(ModFoods.PARASITE)));

    public static final RegistryObject<Item> LEDGBAR = ITEMS.register("ledgbar",
            () -> new LedgBarItem(new Item.Properties().rarity(Rarity.RARE).food(ModFoods.LEDGBAR)));

    // --------------------------------------------------------------------------------------------------------------------------------
    // Fuel

    public static final RegistryObject<Item> TALLOW = ITEMS.register("tallow",
            () -> new FuelItem(new Item.Properties().rarity(Rarity.RARE), 12800));

    // --------------------------------------------------------------------------------------------------------------------------------
    // Tools 'n' Weapons

    public static final RegistryObject<Item> HOOK_SWORD = ITEMS.register("hook_sword",
            () -> new SwordItem(ModToolTiers.WORLD_ESSENCE, 0,-2, new Item.Properties().rarity(Rarity.EPIC)));

    public static final RegistryObject<Item> SILVERED_SWORD = ITEMS.register("silvered_sword",
            () -> new SwordItem(ModToolTiers.WORLD_ESSENCE, 0,-2, new Item.Properties().rarity(Rarity.EPIC)));

    public static final RegistryObject<Item> AMETHYST_SWORD = ITEMS.register("amethyst_sword",
            () -> new SwordItem(ModToolTiers.WORLD_ESSENCE, 0,-2, new Item.Properties().rarity(Rarity.EPIC)));

    public static final RegistryObject<Item> PARASITE_SWORD = ITEMS.register("parasite_sword",
            () -> new SwordItem(ModToolTiers.WORLD_ESSENCE, 0,-2, new Item.Properties().rarity(Rarity.EPIC)));

    public static final RegistryObject<Item> CLAW_SCYTHE = ITEMS.register("claw_scythe",
            () -> new SwordItem(ModToolTiers.WORLD_ESSENCE, 0,-2, new Item.Properties().rarity(Rarity.EPIC)));

    // --------------------------------------------------------------------------------------------------------------------------------
    // Armor

    public static final RegistryObject<Item> OGRE_MASK = ITEMS.register("ogre_mask",
            () -> new ArmorItem(ModArmorMaterials.OGRE_MASK, ArmorItem.Type.HELMET, new Item.Properties().rarity(Rarity.RARE)));

    public static final RegistryObject<Item> OWL_MASK = ITEMS.register("owl_mask",
            () -> new ArmorItem(ModArmorMaterials.OWL_MASK, ArmorItem.Type.HELMET, new Item.Properties().rarity(Rarity.RARE)));

    // --------------------------------------------------------------------------------------------------------------------------------
    // Spawn Eggs

    public static final RegistryObject<Item> PUPFISH_SPAWN_EGG = ITEMS.register("pupfish_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.PUPFISH, 0xffffff, 0xffffff, new Item.Properties()));

    public static final RegistryObject<Item> SHELBFISH_SPAWN_EGG = ITEMS.register("shelbfish_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.SHELBFISH, 0xffffff, 0xffffff, new Item.Properties()));

    // --------------------------------------------------------------------------------------------------------------------------------
    // Tapes

    public static final RegistryObject<Item> TAPE_DISCO_GIRL = ITEMS.register("tape_disco_girl",
            () -> new TapeItem(ModSounds.DISCO_GIRL, new Item.Properties().stacksTo(1).rarity(Rarity.RARE), 2900));

    public static final RegistryObject<Item> TEST_TAPE = ITEMS.register("test_tape",
            () -> new TapeItem(ModSounds.LEMONS, new Item.Properties().stacksTo(1).rarity(Rarity.RARE), 560));

    public static final RegistryObject<Item> TAPE_BRAIN_DAMAGE = ITEMS.register("tape_brain_damage",
            () -> new TapeItem(ModSounds.BRAIN_DAMAGE, new Item.Properties().stacksTo(1).rarity(Rarity.RARE), 4660));

    public static final RegistryObject<Item> TAPE_SPEAR_OF_JUSTICE = ITEMS.register("tape_spear_of_justice",
            () -> new TapeItem(ModSounds.SPEAR_OF_JUSTICE, new Item.Properties().stacksTo(1).rarity(Rarity.RARE), 2340));

    // --------------------------------------------------------------------------------------------------------------------------------
    // Portal Items

    // unfinished item
    public static final RegistryObject<Item> DRACHMA = ITEMS.register("drachma",
            () -> new ModItemTeleporter(ModDimensions.MEMORY_LEVEL_KEY, new Item.Properties().stacksTo(1).rarity(Rarity.RARE)));

    public static void  register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }

}
