package cz.miki85.nanocoin.network;

import cz.miki85.nanocoin.client.gui.BankScreen;
import net.minecraft.client.Minecraft;
import net.minecraft.network.FriendlyByteBuf;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class S2CSyncDataPacket {
    private final long balance;
    private final Map<UUID, String> playerMap;

    public S2CSyncDataPacket(long balance, Map<UUID, String> playerMap) {
        this.balance = balance;
        this.playerMap = playerMap;
    }

    public S2CSyncDataPacket(FriendlyByteBuf buf) {
        this.balance = buf.readLong();
        int size = buf.readInt();
        this.playerMap = new HashMap<>();
        for (int i = 0; i < size; i++) {
            playerMap.put(buf.readUUID(), buf.readUtf());
        }
    }

    public void toBytes(FriendlyByteBuf buf) {
        buf.writeLong(balance);
        buf.writeInt(playerMap.size());
        playerMap.forEach((uuid, name) -> {
            buf.writeUUID(uuid);
            buf.writeUtf(name);
        });
    }

    public void handle() {
        Minecraft.getInstance().execute(() -> {
            // Opens or updates the GUI on the client side
            Minecraft.getInstance().setScreen(new BankScreen(balance, playerMap));
        });
    }
}