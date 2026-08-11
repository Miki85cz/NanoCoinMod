package cz.miki85.nanocoin.platform.services;

import java.util.UUID;

public interface IPlatformHelper {
    void sendTransferC2S(UUID target, long amount);
    void sendDepositC2S();
    void sendRedeemC2S(long amount);
}