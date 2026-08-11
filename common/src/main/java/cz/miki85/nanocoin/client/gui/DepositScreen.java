package cz.miki85.nanocoin.client.gui;

import cz.miki85.nanocoin.Constants;
import cz.miki85.nanocoin.platform.Services;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;

public class DepositScreen extends Screen {
    private static final int REDEEM_COLUMNS = 4;
    private static final int REDEEM_ROWS = 4;
    private static final int SLOT_SIZE = 18;
    private static final int SLOT_SPACING_X = 38;
    private static final int SLOT_SPACING_Y = 28;

    private final long balance;
    private final Map<UUID, String> playerMap;
    private final List<ItemStack> redeemStacks = new ArrayList<>();
    private final List<Long> redeemValues = new ArrayList<>();
    private final List<SlotArea> redeemAreas = new ArrayList<>();
    private SlotArea depositArea;

    public DepositScreen(long balance, Map<UUID, String> playerMap) {
        super(Component.literal("Bank Deposit / Redeem"));
        this.balance = balance;
        this.playerMap = playerMap;

        for (long denom : Constants.DENOMINATIONS) {
            ItemStack stack = new ItemStack(BuiltInRegistries.ITEM.get(new ResourceLocation(Constants.MOD_ID, "money" + denom)));
            redeemStacks.add(stack);
            redeemValues.add(denom);
        }
    }

    @Override
    protected void init() {
        super.init();
        int centerX = this.width / 2;
        int centerY = this.height / 2;
        int panelLeft = centerX - 120;
        int panelTop = centerY - 90;

        this.depositArea = new SlotArea(panelLeft + 10, panelTop + 40, SLOT_SIZE, SLOT_SIZE);

        this.addRenderableWidget(Button.builder(Component.literal("Back"), b -> minecraft.setScreen(new BankScreen(balance, playerMap)))
                .bounds(centerX - 100, centerY + 90, 200, 20).build());
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (depositArea != null && depositArea.contains((int) mouseX, (int) mouseY)) {
            Services.PLATFORM.sendDepositC2S();
            return true;
        }

        int centerX = this.width / 2;
        int centerY = this.height / 2;
        int panelLeft = centerX - 120;
        int x = panelLeft + 6;
        int y = centerY - 90 + 44;

        int idx = 0;
        for (long denom : redeemValues) {
            int col = idx % REDEEM_COLUMNS;
            int row = idx / REDEEM_COLUMNS;
            int slotX = x + col * SLOT_SPACING_X;
            int slotY = y + row * SLOT_SPACING_Y;
            if (mouseX >= slotX && mouseX < slotX + SLOT_SIZE && mouseY >= slotY && mouseY < slotY + SLOT_SIZE) {
                long amount = denom * (Screen.hasShiftDown() ? 10L : 1L);
                if (balance >= amount) {
                    Services.PLATFORM.sendRedeemC2S(amount);
                }
                return true;
            }
            idx++;
        }

        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(graphics);

        int centerX = this.width / 2;
        int centerY = this.height / 2;
        int panelLeft = centerX - 120;
        int panelTop = centerY - 90;
        int panelRight = centerX + 120;
        int panelBottom = centerY + 90;

        graphics.fill(panelLeft, panelTop, panelRight, panelBottom, 0xBB000000);
        graphics.fill(panelLeft + 2, panelTop + 2, panelRight - 2, panelTop + 40, 0xDD222222);

        String formatted = NumberFormat.getCurrencyInstance(Locale.US).format(balance);
        graphics.drawCenteredString(this.font, "Bank Deposit / Redeem", centerX, panelTop + 8, 0xFFFFFF);
        graphics.drawCenteredString(this.font, "Account Balance: " + formatted, centerX, panelTop + 24, 0x55FF55);
        graphics.drawCenteredString(this.font, "Click the deposit slot to deposit money items from your inventory.", centerX, panelTop + 50, 0xFFFFFF);
        graphics.drawCenteredString(this.font, "Shift-click a redeem slot to redeem 10 at once.", centerX, panelTop + 62, 0xAAAAAA);

        int depositX = panelLeft + 10;
        int depositY = panelTop + 40;
        graphics.fill(depositX, depositY, depositX + SLOT_SIZE, depositY + SLOT_SIZE, 0xFF444444);
        graphics.drawString(this.font, Component.literal("Deposit"), depositX + SLOT_SIZE + 4, depositY + 4, 0xFFFFFF, false);

        int x = panelLeft + 6;
        int y = panelTop + 80;
        int idx = 0;
        for (ItemStack stack : redeemStacks) {
            int col = idx % REDEEM_COLUMNS;
            int row = idx / REDEEM_COLUMNS;
            int slotX = x + col * SLOT_SPACING_X;
            int slotY = y + row * SLOT_SPACING_Y;
            long denom = redeemValues.get(idx);
            boolean canRedeem = balance >= denom;

            graphics.fill(slotX, slotY, slotX + SLOT_SIZE, slotY + SLOT_SIZE, canRedeem ? 0xFF666666 : 0xFF333333);
            graphics.renderItem(stack, slotX + 1, slotY + 1);
            graphics.renderItemDecorations(this.font, stack, slotX + 1, slotY + 1, "");
            int labelColor = canRedeem ? 0xFFFFFF : 0x777777;
            graphics.drawString(this.font, Component.literal(NumberFormat.getCurrencyInstance(Locale.US).format(denom)), slotX, slotY + SLOT_SIZE + 10, labelColor, false);

            idx++;
        }

        super.render(graphics, mouseX, mouseY, partialTick);
    }

    private static class SlotArea {
        final int x;
        final int y;
        final int width;
        final int height;

        SlotArea(int x, int y, int width, int height) {
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
        }

        boolean contains(int px, int py) {
            return px >= x && px < x + width && py >= y && py < y + height;
        }
    }
}
