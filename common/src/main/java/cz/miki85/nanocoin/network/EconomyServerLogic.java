package cz.miki85.nanocoin.network;

import cz.miki85.nanocoin.Constants;
import cz.miki85.nanocoin.data.BankSavedData;
import cz.miki85.nanocoin.item.DebitCardItem;
import cz.miki85.nanocoin.item.MoneyBillItem;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.Arrays;

public class EconomyServerLogic {

    public static void handleDeposit(ServerPlayer player) {
        BankSavedData bank = BankSavedData.get(player.server);
        Inventory inv = player.getInventory();
        long totalDeposited = 0;

        for (int i = 0; i < inv.getContainerSize(); i++) {
            ItemStack stack = inv.getItem(i);
            if (stack.isEmpty()) continue;

            if (stack.getItem() instanceof MoneyBillItem bill) {
                totalDeposited += bill.getValue() * stack.getCount();
                inv.setItem(i, ItemStack.EMPTY);
            } else if (stack.getItem() instanceof DebitCardItem) {
                long cardBal = DebitCardItem.getBalance(stack);
                totalDeposited += cardBal;
                DebitCardItem.setBalance(stack, 0);
            }
        }

        if (totalDeposited > 0) {
            bank.setBalance(player.getUUID(), bank.getBalance(player.getUUID()) + totalDeposited);
        }
    }

    public static void handleRedeem(ServerPlayer player, long amount) {
        BankSavedData bank = BankSavedData.get(player.server);
        long currentBal = bank.getBalance(player.getUUID());

        if (amount <= 0 || currentBal < amount) return;

        long remainingToGive = amount;
        bank.setBalance(player.getUUID(), currentBal - amount);

        // Sort denominations descending
        long[] sortedDenoms = Arrays.stream(Constants.DENOMINATIONS).boxed()
                .sorted((a, b) -> Long.compare(b, a))
                .mapToLong(Long::longValue).toArray();

        for (long denom : sortedDenoms) {
            long count = remainingToGive / denom;
            if (count > 0) {
                Item billItem = BuiltInRegistries.ITEM.get(new ResourceLocation(Constants.MOD_ID, "money" + denom));
                int stacksToGive = (int) count;
                remainingToGive %= denom;

                while (stacksToGive > 0) {
                    int giveAmount = Math.min(stacksToGive, billItem.getMaxStackSize());
                    ItemStack billStack = new ItemStack(billItem, giveAmount);
                    if (!player.getInventory().add(billStack)) {
                        player.drop(billStack, false);
                    }
                    stacksToGive -= giveAmount;
                }
            }
        }
    }
}