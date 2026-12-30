package net.tntmaster.dreamscapes.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import net.tntmaster.dreamscapes.Dreamscapes;
import net.tntmaster.dreamscapes.block.ModBlocks;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Dreamscapes.MODID);

    public static final RegistryObject<CreativeModeTab> TNT_TAB = CREATIVE_MODE_TABS.register("tnt_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(Items.TNT))
                    .title(Component.translatable("creativetab.tnt_tab"))
                    .displayItems((pParameters, pOutput) -> {
                        pOutput.accept(ModItems.ROUGH_SAPPHIRE.get());
                        pOutput.accept(ModItems.CUT_SAPPHIRE.get());
                        pOutput.accept(ModItems.SAPPHIRE_LENS.get());
                        pOutput.accept(ModItems.WORLD_ESSENCE.get());
                        pOutput.accept(ModItems.MOON_ESSENCE.get());
                        pOutput.accept(ModItems.EMPTY_BOTTLE.get());
                        pOutput.accept(ModItems.CAMELLIA.get());
                        pOutput.accept(ModItems.RUNE1.get());
                        pOutput.accept(ModItems.TICKET.get());
                        pOutput.accept(ModItems.DRACHMA.get());

                        pOutput.accept(ModBlocks.SAPPHIRE_BLOCK.get());
                        pOutput.accept(ModBlocks.TAPE_PLAYER.get());
                        pOutput.accept(ModBlocks.GOLDEN_FLOWER.get());

                        pOutput.accept(ModBlocks.GUILT_PORTAL.get());
                        pOutput.accept(ModBlocks.STAGE_PORTAL.get());
                        pOutput.accept(ModBlocks.MEMORY_PORTAL.get());
                        pOutput.accept(ModBlocks.MARTYR_PORTAL.get());
                        pOutput.accept(ModBlocks.SKY_PORTAL.get());

                        pOutput.accept(ModItems.PARASITE.get());
                        pOutput.accept(ModItems.LEDGBAR.get());

                        pOutput.accept(ModItems.TALLOW.get());

                        pOutput.accept(ModItems.HOOK_SWORD.get());
                        pOutput.accept(ModItems.SILVERED_SWORD.get());
                        pOutput.accept(ModItems.AMETHYST_SWORD.get());
                        pOutput.accept(ModItems.PARASITE_SWORD.get());
                        pOutput.accept(ModItems.CLAW_SCYTHE.get());

                        pOutput.accept(ModItems.OGRE_MASK.get());
                        pOutput.accept(ModItems.OWL_MASK.get());

                        pOutput.accept(ModItems.PUPFISH_SPAWN_EGG.get());
                        pOutput.accept(ModItems.SHELBFISH_SPAWN_EGG.get());

                        pOutput.accept(ModItems.TEST_TAPE.get());
                        pOutput.accept(ModItems.TAPE_DISCO_GIRL.get());
                        pOutput.accept(ModItems.TAPE_BRAIN_DAMAGE.get());
                        pOutput.accept(ModItems.TAPE_SPEAR_OF_JUSTICE.get());

                    })
                    .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
