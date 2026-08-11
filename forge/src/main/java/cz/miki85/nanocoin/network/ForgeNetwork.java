package cz.miki85.nanocoin.network;

import cz.miki85.nanocoin.Constants;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.simple.SimpleChannel;

import java.util.function.Supplier;

public class ForgeNetwork {
    private static final String PROTOCOL_VERSION = "1";
    public static final SimpleChannel CHANNEL = NetworkRegistry.newSimpleChannel(
            new ResourceLocation(Constants.MOD_ID, "main"),
            () -> PROTOCOL_VERSION,
            PROTOCOL_VERSION::equals,
            PROTOCOL_VERSION::equals
    );

    public static void registerPackets() {
        int id = 0;

        CHANNEL.messageBuilder(C2STransferPacket.class, id++)
                .decoder(C2STransferPacket::new).encoder(C2STransferPacket::toBytes)
                .consumerMainThread((packet, ctxSupplier) -> {
                    NetworkEvent.Context ctx = ctxSupplier.get();
                    packet.handle(ctx.getSender());
                    ctx.setPacketHandled(true);
                }).add();

        CHANNEL.messageBuilder(S2CSyncDataPacket.class, id++)
                .decoder(S2CSyncDataPacket::new).encoder(S2CSyncDataPacket::toBytes)
                .consumerMainThread((packet, ctxSupplier) -> {
                    NetworkEvent.Context ctx = ctxSupplier.get();
                    packet.handle();
                    ctx.setPacketHandled(true);
                }).add();

        CHANNEL.messageBuilder(C2SDepositPacket.class, id++)
                .decoder(C2SDepositPacket::new).encoder(C2SDepositPacket::toBytes)
                .consumerMainThread((packet, ctxSupplier) -> {
                    NetworkEvent.Context ctx = ctxSupplier.get();
                    packet.handle(ctx.getSender());
                    ctx.setPacketHandled(true);
                }).add();

        CHANNEL.messageBuilder(C2SRedeemPacket.class, id++)
                .decoder(C2SRedeemPacket::new).encoder(C2SRedeemPacket::toBytes)
                .consumerMainThread((packet, ctxSupplier) -> {
                    NetworkEvent.Context ctx = ctxSupplier.get();
                    packet.handle(ctx.getSender());
                    ctx.setPacketHandled(true);
                }).add();
    }
}