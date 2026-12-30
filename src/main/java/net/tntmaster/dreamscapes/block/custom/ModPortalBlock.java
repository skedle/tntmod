package net.tntmaster.dreamscapes.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.tntmaster.dreamscapes.worldgen.dimension.ModDimensions;
import net.tntmaster.dreamscapes.worldgen.portal.ModTeleporter;
import org.jetbrains.annotations.NotNull;

public class ModPortalBlock extends Block {
    @NotNull
    ResourceKey<Level> pDim;

    public ModPortalBlock(ResourceKey<Level> pDim, Properties pProperties) {
        super(pProperties);
        this.pDim = pDim;
    }

    @Override
    public InteractionResult use(BlockState pState, Level pLevel, BlockPos pPos, Player pPlayer, InteractionHand pHand, BlockHitResult pHit) {
        if (pPlayer.canChangeDimensions()) {
            handleModPortal(pPlayer);
            return InteractionResult.SUCCESS;
        } else {
            return InteractionResult.CONSUME;
        }
    }

    private void handleModPortal(Entity player) {
        if (player.level() instanceof ServerLevel serverlevel) {
            MinecraftServer minecraftserver = serverlevel.getServer();
            ResourceKey<Level> resourceKey;

            if (pDim == ModDimensions.GUILT_LEVEL_KEY) {
                resourceKey = player.level().dimension() == pDim ? Level.OVERWORLD : ModDimensions.GUILT_LEVEL_KEY;
            }
            else if (pDim == ModDimensions.STAGE_LEVEL_KEY) {
                resourceKey = player.level().dimension() == pDim ? Level.OVERWORLD : ModDimensions.STAGE_LEVEL_KEY;
            }
            else if (pDim == ModDimensions.MEMORY_LEVEL_KEY) {
                resourceKey = player.level().dimension() == pDim ? Level.OVERWORLD : ModDimensions.MEMORY_LEVEL_KEY;
            }
            else if (pDim == ModDimensions.MARTYR_LEVEL_KEY) {
                resourceKey = player.level().dimension() == pDim ? Level.OVERWORLD : ModDimensions.MARTYR_LEVEL_KEY;
            }
            else {
                resourceKey = player.level().dimension() == pDim ? Level.OVERWORLD : ModDimensions.SKY_LEVEL_KEY;
            }

            ServerLevel portalDimension = minecraftserver.getLevel(resourceKey);
            if (portalDimension != null && !player.isPassenger()) {
                if(resourceKey == Level.OVERWORLD) {
                    player.changeDimension(portalDimension, new ModTeleporter(resourceKey, false));
                }
                else {
                    player.changeDimension(portalDimension, new ModTeleporter(resourceKey, true));
                }
            }
        }
    }
}
