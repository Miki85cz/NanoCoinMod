package cz.miki85.nanocoin.client.gui;

import cz.miki85.nanocoin.platform.Services;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import java.text.NumberFormat;
import java.util.*;
import java.util.UUID;
import cz.miki85.nanocoin.Constants;

public class BankScreen extends Screen {
    private long currentBalance;
    private Map<UUID, String> playerMap;

    public BankScreen(long currentBalance, Map<UUID, String> playerMap) {
        super(Component.literal("Bank Account"));
        this.currentBalance = currentBalance;
        this.playerMap = playerMap;
    }

    public void updateData(long balance, Map<UUID, String> playerMap) {
        this.currentBalance = balance;
        this.playerMap = playerMap;
    }

    @Override
    protected void init() {
        int centerX = this.width / 2;
        int centerY = this.height / 2;

        // Deposit / Redeem
        this.addRenderableWidget(Button.builder(Component.literal("Deposit / Redeem"), b -> {
            this.minecraft.setScreen(new DepositScreen(currentBalance, playerMap));
        }).bounds(centerX - 100, centerY - 10, 200, 20).build());

        // Transfer
        this.addRenderableWidget(Button.builder(Component.literal("Transfer"), b -> {
            this.minecraft.setScreen(new TransferScreen(currentBalance, playerMap));
        }).bounds(centerX - 100, centerY + 20, 200, 20).build());
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(graphics);
        super.render(graphics, mouseX, mouseY, partialTick);

        int centerX = this.width / 2;
        String formatted = NumberFormat.getCurrencyInstance(Locale.US).format(currentBalance);
        graphics.drawCenteredString(this.font, "Account Balance: " + formatted, centerX, this.height / 2 - 40, 0x55FF55);
    }
}