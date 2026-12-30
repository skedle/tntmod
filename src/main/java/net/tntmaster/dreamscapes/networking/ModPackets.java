package net.tntmaster.dreamscapes.networking;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkDirection;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.simple.SimpleChannel;
import net.tntmaster.dreamscapes.Dreamscapes;
import net.tntmaster.dreamscapes.networking.packet.ExampleC2SPacket;
import net.tntmaster.dreamscapes.networking.packet.PlayTapeS2CPacket;
import net.tntmaster.dreamscapes.networking.packet.ReturnFromDreamscapeS2CPacket;
import net.tntmaster.dreamscapes.networking.packet.StopTapeS2CPacket;

public class ModPackets {
    private static SimpleChannel INSTANCE;

    private static int packetId = 0;
    private static int id() {
        return packetId++;
    }

    public static void register() {
        SimpleChannel net = NetworkRegistry.ChannelBuilder
                .named(new ResourceLocation(Dreamscapes.MODID, "messages"))
                .networkProtocolVersion(() -> "1.0")
                .clientAcceptedVersions(s -> true)
                .serverAcceptedVersions(s -> true)
                .simpleChannel();

        INSTANCE = net;

        net.messageBuilder(ExampleC2SPacket.class, id(), NetworkDirection.PLAY_TO_SERVER)
                .decoder(ExampleC2SPacket::new)
                .encoder(ExampleC2SPacket::toBytes)
                .consumerMainThread(ExampleC2SPacket::handle)
                .add();

        net.messageBuilder(PlayTapeS2CPacket.class, id(), NetworkDirection.PLAY_TO_CLIENT)
                .decoder(PlayTapeS2CPacket::new)
                .encoder(PlayTapeS2CPacket::toBytes)
                .consumerMainThread(PlayTapeS2CPacket::handle)
                .add();

        net.messageBuilder(StopTapeS2CPacket.class, id(), NetworkDirection.PLAY_TO_CLIENT)
                .decoder(StopTapeS2CPacket::new)
                .encoder(StopTapeS2CPacket::toBytes)
                .consumerMainThread(StopTapeS2CPacket::handle)
                .add();

        net.messageBuilder(ReturnFromDreamscapeS2CPacket.class, id(), NetworkDirection.PLAY_TO_CLIENT)
                .decoder(ReturnFromDreamscapeS2CPacket::new)
                .encoder(ReturnFromDreamscapeS2CPacket::toBytes)
                .consumerMainThread(ReturnFromDreamscapeS2CPacket::handle)
                .add();
    }
    public static <MSG> void sendToServer(MSG message) {
        INSTANCE.sendToServer(message);
    }

    public static <MSG> void sendToPlayer(MSG message, ServerPlayer player) {
        INSTANCE.send(PacketDistributor.PLAYER.with(() -> player), message);
    }
}


