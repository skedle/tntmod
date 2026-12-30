package net.tntmaster.dreamscapes.worldgen.portal;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraftforge.common.util.ITeleporter;
import net.tntmaster.dreamscapes.block.ModBlocks;
import net.tntmaster.dreamscapes.block.custom.ModPortalBlock;
import net.tntmaster.dreamscapes.networking.ModPackets;
import net.tntmaster.dreamscapes.networking.packet.ReturnFromDreamscapeS2CPacket;
import net.tntmaster.dreamscapes.worldgen.dimension.ModDimensions;

import java.util.function.Function;

public class ModTeleporter implements ITeleporter {
    public static boolean insideDimension = true;
    ResourceKey<Level> pDim;

    public ModTeleporter(ResourceKey<Level> pDim, boolean insideDim) {
        this.pDim = pDim;
        insideDimension = insideDim;
    }

    @Override
    public Entity placeEntity(Entity entity, ServerLevel currentWorld, ServerLevel destinationWorld,
                              float yaw, Function<Boolean, Entity> repositionEntity) {
        entity = repositionEntity.apply(false);

        BlockPos dimPos = new BlockPos(0,64,0);
        if(insideDimension) {
            if (!(destinationWorld.getBlockState(dimPos).getBlock() instanceof ModPortalBlock)) {
                if (pDim == ModDimensions.GUILT_LEVEL_KEY){
                    destinationWorld.setBlock(dimPos, ModBlocks.GUILT_PORTAL.get().defaultBlockState(), 3);
                }
                else if (pDim == ModDimensions.STAGE_LEVEL_KEY) {
                    destinationWorld.setBlock(dimPos, ModBlocks.STAGE_PORTAL.get().defaultBlockState(), 3);
                }
                else if (pDim == ModDimensions.MEMORY_LEVEL_KEY) {
                    destinationWorld.setBlock(dimPos, ModBlocks.MEMORY_PORTAL.get().defaultBlockState(), 3);
                }
                else if (pDim == ModDimensions.MARTYR_LEVEL_KEY) {
                    destinationWorld.setBlock(dimPos, ModBlocks.MARTYR_PORTAL.get().defaultBlockState(), 3);
                }
                else {
                    destinationWorld.setBlock(dimPos, ModBlocks.SKY_PORTAL.get().defaultBlockState(), 3);
                }
            }
            entity.teleportTo(dimPos.getCenter().x, dimPos.getCenter().y+1, dimPos.getCenter().z);
        }
        else {
            ServerPlayer pPlayer = (ServerPlayer) entity;
            if (pPlayer.getRespawnPosition() == null){
                entity.teleportTo(destinationWorld.getSharedSpawnPos().getCenter().x, destinationWorld.getSharedSpawnPos().getCenter().y, destinationWorld.getSharedSpawnPos().getCenter().z);
                ModPackets.sendToPlayer(new ReturnFromDreamscapeS2CPacket(false), pPlayer);
            }
            else {
                entity.teleportTo(pPlayer.getRespawnPosition().getCenter().x, pPlayer.getRespawnPosition().getCenter().y, pPlayer.getRespawnPosition().getCenter().z);
                ModPackets.sendToPlayer(new ReturnFromDreamscapeS2CPacket(true), pPlayer);
            }
        }
        return entity;
    }

}
