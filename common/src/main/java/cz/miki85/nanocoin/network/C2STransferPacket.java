package cz.miki85.nanocoin.network;

import cz.miki85.nanocoin.data.BankSavedData;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import java.util.UUID;

public class C2STransferPacket {
    private final UUID target;
    private final long amount;

    public C2STransferPacket(UUID target, long amount) {
        this.target = target;
        this.amount = amount;
    }

    public C2STransferPacket(FriendlyByteBuf buf) {
        this.target = buf.readUUID();
        this.amount = buf.readLong();
    }

    public void toBytes(FriendlyByteBuf buf) {
        buf.writeUUID(target);
        buf.writeLong(amount);
    }

    public void handle(ServerPlayer sender) {
        if (sender != null) {
            BankSavedData bank = BankSavedData.get(sender.server);
            bank.transfer(sender.getUUID(), target, amount);
            // Optionally send updated S2CSyncDataPacket to both players here
        }
    }
}