package cz.miki85.nanocoin.platform;

import cz.miki85.nanocoin.Constants;
import cz.miki85.nanocoin.platform.services.IPlatformHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import java.util.UUID;

public class FabricPlatformHelper implements IPlatformHelper {
    public static final ResourceLocation TRANSFER_ID = new ResourceLocation(Constants.MOD_ID, "transfer");
    public static final ResourceLocation DEPOSIT_ID = new ResourceLocation(Constants.MOD_ID, "deposit");
    public static final ResourceLocation REDEEM_ID = new ResourceLocation(Constants.MOD_ID, "redeem");

    @Override
    public void sendTransferC2S(UUID target, long amount) {
        FriendlyByteBuf buf = PacketByteBufs.create();
        buf.writeUUID(target);
        buf.writeLong(amount);
        ClientPlayNetworking.send(TRANSFER_ID, buf);
    }

    @Override
    public void sendDepositC2S() {
        ClientPlayNetworking.send(DEPOSIT_ID, PacketByteBufs.create());
    }

    @Override
    public void sendRedeemC2S(long amount) {
        FriendlyByteBuf buf = PacketByteBufs.create();
        buf.writeLong(amount);
        ClientPlayNetworking.send(REDEEM_ID, buf);
    }
}