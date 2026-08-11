package cz.miki85.nanocoin.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;

public class C2SDepositPacket {
    public C2SDepositPacket() {}

    public C2SDepositPacket(FriendlyByteBuf buf) {}

    public void toBytes(FriendlyByteBuf buf) {}

    public void handle(ServerPlayer sender) {
        if (sender != null) {
            EconomyServerLogic.handleDeposit(sender);
        }
    }
}