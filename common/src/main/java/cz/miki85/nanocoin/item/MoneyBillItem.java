package cz.miki85.nanocoin.item;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class MoneyBillItem extends Item {
    private final long value;

    public MoneyBillItem(long value, Properties properties) {
        super(properties);
        this.value = value;
    }

    public long getValue() {
        return value;
    }

    @Override
    public void appendHoverText(ItemStack stack, Level level, List<Component> tooltip, TooltipFlag isAdvanced) {
        String formatted = NumberFormat.getCurrencyInstance(Locale.US).format(value);
        tooltip.add(Component.literal("§7Value: §a" + formatted));
        super.appendHoverText(stack, level, tooltip, isAdvanced);
    }
}