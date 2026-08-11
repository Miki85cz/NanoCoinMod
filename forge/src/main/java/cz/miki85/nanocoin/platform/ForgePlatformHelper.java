package cz.miki85.nanocoin.platform;

import cz.miki85.nanocoin.network.C2SDepositPacket;
import cz.miki85.nanocoin.network.C2SRedeemPacket;
import cz.miki85.nanocoin.network.C2STransferPacket;
import cz.miki85.nanocoin.network.ForgeNetwork;
import cz.miki85.nanocoin.platform.services.IPlatformHelper;
import java.util.UUID;

public class ForgePlatformHelper implements IPlatformHelper {
    @Override
    public void sendTransferC2S(UUID target, long amount) {
        ForgeNetwork.CHANNEL.sendToServer(new C2STransferPacket(target, amount));
    }

    @Override
    public void sendDepositC2S() {
        ForgeNetwork.CHANNEL.sendToServer(new C2SDepositPacket());
    }

    @Override
    public void sendRedeemC2S(long amount) {
        ForgeNetwork.CHANNEL.sendToServer(new C2SRedeemPacket(amount));
    }
}