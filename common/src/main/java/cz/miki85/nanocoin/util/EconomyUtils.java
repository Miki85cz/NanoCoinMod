package cz.miki85.nanocoin.util;

import cz.miki85.nanocoin.init.ModItems;
import cz.miki85.nanocoin.item.DebitCardItem;
import cz.miki85.nanocoin.item.MoneyBillItem;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

import java.util.HashMap;
import java.util.Map;

public class EconomyUtils {

    /**
     * Scans player inventory for any money bills or debit cards and returns total digital value.
     */
    public static long calculateInventoryValue(Player player) {
        long total = 0;
        for (ItemStack stack : player.getInventory().items) {
            if (stack.getItem() instanceof MoneyBillItem bill) {
                total += bill.getValue() * stack.getCount();
            } else if (stack.getItem() instanceof DebitCardItem) {
                total += DebitCardItem.getBalance(stack);
            }
        }
        return total;
    }

    /**
     * Breakdown requested redeem amount into denomination counts.
     * Example: 350 -> {300: 0, 200: 1, 100: 1, 50: 1}
     */
    public static Map<Long, Integer> breakdownAmountToBills(long amount) {
        Map<Long, Integer> billCounts = new HashMap<>();
        long remaining = amount;

        for (long denomination : ModItems.DENOMINATIONS) {
            if (remaining <= 0) break;
            
            int count = (int) (remaining / denomination);
            if (count > 0) {
                billCounts.put(denomination, count);
                remaining %= denomination;
            }
        }
        return billCounts;
    }
}