package net.tntmaster.dreamscapes.networking.packet;

import net.minecraft.client.Minecraft;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class ReturnFromDreamscapeS2CPacket {
    private final boolean respawnPoint;

    public ReturnFromDreamscapeS2CPacket(FriendlyByteBuf buf) {
        respawnPoint = buf.readBoolean();
    }

    public ReturnFromDreamscapeS2CPacket(boolean respawnPoint) {
        this.respawnPoint = respawnPoint;
    }

    public void toBytes(FriendlyByteBuf buf) {
        buf.writeBoolean(respawnPoint);
    }

    public boolean handle(Supplier<NetworkEvent.Context> supplier) {
        NetworkEvent.Context context = supplier.get();
        context.enqueueWork(() -> {
            Player pPlayer = Minecraft.getInstance().player;
            if (pPlayer != null)
                if (respawnPoint) {
                    pPlayer.sendSystemMessage(Component.literal("You wake up in your bed..."));
                }
            else {
                    pPlayer.sendSystemMessage(Component.literal("You wake up in a field..."));
                }
        });
        return true;
    }

}
