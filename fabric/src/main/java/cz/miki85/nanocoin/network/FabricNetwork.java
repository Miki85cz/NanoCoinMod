package cz.miki85.nanocoin.network;

import cz.miki85.nanocoin.Constants;
import cz.miki85.nanocoin.platform.FabricPlatformHelper;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.resources.ResourceLocation;

public class FabricNetwork {
    public static final ResourceLocation SYNC_ID = new ResourceLocation(Constants.MOD_ID, "sync");

    public static void registerServerReceivers() {
        ServerPlayNetworking.registerGlobalReceiver(FabricPlatformHelper.TRANSFER_ID, (server, player, handler, buf, responseSender) -> {
            C2STransferPacket packet = new C2STransferPacket(buf);
            server.execute(() -> packet.handle(player));
        });

        ServerPlayNetworking.registerGlobalReceiver(FabricPlatformHelper.DEPOSIT_ID, (server, player, handler, buf, responseSender) -> {
            C2SDepositPacket packet = new C2SDepositPacket(buf);
            server.execute(() -> packet.handle(player));
        });

        ServerPlayNetworking.registerGlobalReceiver(FabricPlatformHelper.REDEEM_ID, (server, player, handler, buf, responseSender) -> {
            C2SRedeemPacket packet = new C2SRedeemPacket(buf);
            server.execute(() -> packet.handle(player));
        });
    }
}