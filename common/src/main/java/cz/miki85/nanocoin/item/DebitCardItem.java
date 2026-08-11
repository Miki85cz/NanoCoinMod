package cz.miki85.nanocoin.item;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class DebitCardItem extends Item {
    public static final String CARD_VALUE_KEY = "CardValue";

    public DebitCardItem(Properties properties) {
        super(properties.stacksTo(1));
    }

    public static long getBalance(ItemStack stack) {
        CompoundTag tag = stack.getTag();
        return (tag != null && tag.contains(CARD_VALUE_KEY)) ? tag.getLong(CARD_VALUE_KEY) : 0L;
    }

    public static void setBalance(ItemStack stack, long amount) {
        stack.getOrCreateTag().putLong(CARD_VALUE_KEY, Math.max(0, amount));
    }

    @Override
    public void appendHoverText(ItemStack stack, Level level, List<Component> tooltip, TooltipFlag isAdvanced) {
        long balance = getBalance(stack);
        String formatted = NumberFormat.getCurrencyInstance(Locale.US).format(balance);
        tooltip.add(Component.literal("§7Stored Balance: §a" + formatted));
        super.appendHoverText(stack, level, tooltip, isAdvanced);
    }
}