package cz.miki85.nanocoin;

import cz.miki85.nanocoin.data.BankSavedData;
import cz.miki85.nanocoin.item.DebitCardItem;
import cz.miki85.nanocoin.item.MoneyBillItem;
import cz.miki85.nanocoin.network.FabricNetwork;
import cz.miki85.nanocoin.network.S2CSyncDataPacket;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.commands.Commands;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.server.level.ServerPlayer;
import cz.miki85.nanocoin.network.FabricNetwork;

public class NanoCoinFabric implements ModInitializer {
    
    @Override
    public void onInitialize() {
        // Register Items
        for (long denom : Constants.DENOMINATIONS) {
            Registry.register(BuiltInRegistries.ITEM, new ResourceLocation(Constants.MOD_ID, "money" + denom),
                    new MoneyBillItem(denom, new Item.Properties()));
        }
        Registry.register(BuiltInRegistries.ITEM, new ResourceLocation(Constants.MOD_ID, "debit_card"),
                new DebitCardItem(new Item.Properties()));

        // Register Server-Side Network Receivers
        FabricNetwork.registerServerReceivers();

        // Player Join Event
        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
            BankSavedData bank = BankSavedData.get(server);
            bank.registerPlayer(handler.player.getUUID(), handler.player.getGameProfile().getName());
        });

        // Register /bank command to open bank UI
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(Commands.literal("bank").executes((CommandContext<CommandSourceStack> ctx) -> {
                try {
                    ServerPlayer player = ctx.getSource().getPlayerOrException();
                    BankSavedData bank = BankSavedData.get(player.server);
                    S2CSyncDataPacket packet = new S2CSyncDataPacket(
                        bank.getBalance(player.getUUID()),
                        bank.getPlayerNames()
                    );
                    FriendlyByteBuf buf = PacketByteBufs.create();
                    packet.toBytes(buf);
                    ServerPlayNetworking.send(player, FabricNetwork.SYNC_ID, buf);
                } catch (Exception ignored) {}
                return 1;
            }));
        });
    }
}