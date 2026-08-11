package cz.miki85.nanocoin;

import cz.miki85.nanocoin.data.BankSavedData;
import cz.miki85.nanocoin.item.DebitCardItem;
import cz.miki85.nanocoin.item.MoneyBillItem;
import cz.miki85.nanocoin.network.ForgeNetwork;
import cz.miki85.nanocoin.network.S2CSyncDataPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.commands.Commands;
import net.minecraft.world.item.Item;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod(Constants.MOD_ID)
public class NanoCoinForge {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, Constants.MOD_ID);

    public NanoCoinForge() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        
        // Register Items dynamically
        for (long denom : Constants.DENOMINATIONS) {
            ITEMS.register("money" + denom, () -> new MoneyBillItem(denom, new Item.Properties()));
        }
        ITEMS.register("debit_card", () -> new DebitCardItem(new Item.Properties()));

        ITEMS.register(modEventBus);
        modEventBus.addListener(this::setup);
        
        MinecraftForge.EVENT_BUS.addListener(this::onPlayerJoin);
        MinecraftForge.EVENT_BUS.addListener(this::onRegisterCommands);
    }

    private void setup(final FMLCommonSetupEvent event) {
        ForgeNetwork.registerPackets();
    }

    private void onPlayerJoin(PlayerEvent.PlayerLoggedInEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            BankSavedData bank = BankSavedData.get(player.server);
            bank.registerPlayer(player.getUUID(), player.getGameProfile().getName());
        }
    }

    private void onRegisterCommands(RegisterCommandsEvent event) {
        event.getDispatcher().register(
                Commands.literal("bank").executes(ctx -> {
                    try {
                        ServerPlayer player = ctx.getSource().getPlayerOrException();
                        BankSavedData bank = BankSavedData.get(player.server);
                        S2CSyncDataPacket packet = new S2CSyncDataPacket(
                                bank.getBalance(player.getUUID()),
                                bank.getPlayerNames()
                        );
                        ForgeNetwork.CHANNEL.send(PacketDistributor.PLAYER.with(() -> player), packet);
                    } catch (Exception ignored) {}
                    return 1;
                })
        );
    }
}