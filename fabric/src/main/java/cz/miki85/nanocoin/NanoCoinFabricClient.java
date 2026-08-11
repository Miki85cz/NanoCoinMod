package cz.miki85.nanocoin;

import cz.miki85.nanocoin.network.FabricNetwork;
import cz.miki85.nanocoin.network.S2CSyncDataPacket;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;

public class NanoCoinFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        // Handle incoming sync packets from server
        ClientPlayNetworking.registerGlobalReceiver(FabricNetwork.SYNC_ID, (client, handler, buf, responseSender) -> {
            S2CSyncDataPacket packet = new S2CSyncDataPacket(buf);
            client.execute(packet::handle);
        });
    }
}