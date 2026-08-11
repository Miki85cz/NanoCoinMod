package cz.miki85.nanocoin.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;

public class C2SRedeemPacket {
    private final long amount;

    public C2SRedeemPacket(long amount) {
        this.amount = amount;
    }

    public C2SRedeemPacket(FriendlyByteBuf buf) {
        this.amount = buf.readLong();
    }

    public void toBytes(FriendlyByteBuf buf) {
        buf.writeLong(amount);
    }

    public void handle(ServerPlayer sender) {
        if (sender != null) {
            EconomyServerLogic.handleRedeem(sender, amount);
        }
    }
}