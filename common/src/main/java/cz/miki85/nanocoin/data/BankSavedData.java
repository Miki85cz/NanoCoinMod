package cz.miki85.nanocoin.data;

import cz.miki85.nanocoin.Constants;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.saveddata.SavedData;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class BankSavedData extends SavedData {
    private final Map<UUID, Long> balances = new HashMap<>();
    private final Map<UUID, String> playerNames = new HashMap<>();

    public static BankSavedData get(MinecraftServer server) {
        ServerLevel overworld = server.getLevel(ServerLevel.OVERWORLD);
        return overworld.getDataStorage().computeIfAbsent(
            BankSavedData::load,
            BankSavedData::new,
            Constants.MOD_ID + "_bank_data"
        );
    }

    public void registerPlayer(UUID uuid, String name) {
        playerNames.put(uuid, name);
        balances.putIfAbsent(uuid, 0L);
        setDirty();
    }

    public long getBalance(UUID uuid) {
        return balances.getOrDefault(uuid, 0L);
    }

    public void setBalance(UUID uuid, long amount) {
        balances.put(uuid, Math.max(0, amount));
        setDirty();
    }

    public boolean transfer(UUID from, UUID to, long amount) {
        if (amount <= 0) return false;
        long senderBal = getBalance(from);
        if (senderBal < amount) return false;

        // Do not allow transfers to players who were never registered (never joined)
        if (!playerNames.containsKey(to)) return false;

        setBalance(from, senderBal - amount);
        setBalance(to, getBalance(to) + amount);
        return true;
    }

    public Map<UUID, String> getPlayerNames() {
        return Map.copyOf(playerNames);
    }

    public static BankSavedData load(CompoundTag nbt) {
        BankSavedData data = new BankSavedData();
        
        ListTag playerList = nbt.getList("Players", Tag.TAG_COMPOUND);
        for (int i = 0; i < playerList.size(); i++) {
            CompoundTag entry = playerList.getCompound(i);
            UUID uuid = entry.getUUID("UUID");
            String name = entry.getString("Name");
            long balance = entry.getLong("Balance");

            data.playerNames.put(uuid, name);
            data.balances.put(uuid, balance);
        }
        return data;
    }

    @Override
    public CompoundTag save(CompoundTag nbt) {
        ListTag playerList = new ListTag();
        for (Map.Entry<UUID, String> entry : playerNames.entrySet()) {
            UUID uuid = entry.getKey();
            CompoundTag playerNbt = new CompoundTag();
            playerNbt.putUUID("UUID", uuid);
            playerNbt.putString("Name", entry.getValue());
            playerNbt.putLong("Balance", balances.getOrDefault(uuid, 0L));
            playerList.add(playerNbt);
        }
        nbt.put("Players", playerList);
        return nbt;
    }
}