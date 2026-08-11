package cz.miki85.nanocoin.client.gui;

import cz.miki85.nanocoin.platform.Services;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.text.NumberFormat;
import java.util.*;
import java.util.UUID;

public class TransferScreen extends Screen {
    private static final int VISIBLE_PLAYERS = 8;

    private final long balance;
    private final Map<UUID, String> playerMap;
    private final List<UUID> playerUuids = new ArrayList<>();
    private final List<String> playerNames = new ArrayList<>();
    private EditBox amountInput;
    private int selectedPlayerIndex = 0;
    private int scrollOffset = 0;

    public TransferScreen(long balance, Map<UUID, String> playerMap) {
        super(Component.literal("Bank Transfer"));
        this.balance = balance;
        this.playerMap = playerMap;
        if (playerMap != null) {
            this.playerUuids.addAll(playerMap.keySet());
            this.playerNames.addAll(playerMap.values());
        }
        if (this.playerUuids.isEmpty()) {
            this.selectedPlayerIndex = -1;
        }
    }

    @Override
    protected void init() {
        int centerX = this.width / 2;
        int centerY = this.height / 2;

        this.amountInput = new EditBox(this.font, centerX - 100, centerY - 58, 200, 20, Component.literal("Amount"));
        this.amountInput.setFilter(s -> s.matches("\\d*"));
        this.addRenderableWidget(this.amountInput);

        // Scroll list controls
        this.addRenderableWidget(Button.builder(Component.literal("Up"), b -> {
            if (!playerUuids.isEmpty()) {
                scrollOffset = Math.max(0, scrollOffset - 1);
            }
        }).bounds(centerX - 100, centerY - 26, 45, 20).build());

        this.addRenderableWidget(Button.builder(Component.literal("Down"), b -> {
            if (!playerUuids.isEmpty()) {
                scrollOffset = Math.min(Math.max(0, playerUuids.size() - VISIBLE_PLAYERS), scrollOffset + 1);
            }
        }).bounds(centerX - 52, centerY - 26, 45, 20).build());

        this.addRenderableWidget(Button.builder(Component.literal("Prev"), b -> {
            if (!playerUuids.isEmpty()) {
                selectedPlayerIndex = Math.max(0, selectedPlayerIndex - 1);
                scrollOffset = Math.max(0, Math.min(scrollOffset, selectedPlayerIndex));
            }
        }).bounds(centerX + 4, centerY - 26, 45, 20).build());

        this.addRenderableWidget(Button.builder(Component.literal("Next"), b -> {
            if (!playerUuids.isEmpty()) {
                selectedPlayerIndex = Math.min(playerUuids.size() - 1, selectedPlayerIndex + 1);
                int maxOffset = Math.max(0, playerUuids.size() - VISIBLE_PLAYERS);
                scrollOffset = Math.min(maxOffset, Math.max(scrollOffset, selectedPlayerIndex - VISIBLE_PLAYERS + 1));
            }
        }).bounds(centerX + 52, centerY - 26, 45, 20).build());

        this.addRenderableWidget(Button.builder(Component.literal("Transfer"), b -> executeTransfer())
                .bounds(centerX - 100, centerY + 36, 60, 20).build());

        this.addRenderableWidget(Button.builder(Component.literal("Back"), b -> minecraft.setScreen(new BankScreen(balance, playerMap)))
                .bounds(centerX + 40, centerY + 36, 60, 20).build());
    }

    private String getSelectedName() {
        if (selectedPlayerIndex >= 0 && selectedPlayerIndex < playerUuids.size()) {
            return playerMap.get(playerUuids.get(selectedPlayerIndex));
        }
        return "Select Player";
    }

    private long getAmountInput() {
        try {
            return Long.parseLong(this.amountInput.getValue());
        } catch (NumberFormatException e) {
            return 0L;
        }
    }

    private void executeTransfer() {
        if (selectedPlayerIndex >= 0 && selectedPlayerIndex < playerUuids.size()) {
            long amt = getAmountInput();
            UUID target = playerUuids.get(selectedPlayerIndex);
            if (amt > 0) Services.PLATFORM.sendTransferC2S(target, amt);
        }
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
        graphics.fill(panelLeft + 2, panelTop + 2, panelRight - 2, panelTop + 24, 0xDD222222);

        String formatted = NumberFormat.getCurrencyInstance(Locale.US).format(balance);
        graphics.drawCenteredString(this.font, "Bank Transfer", centerX, panelTop + 8, 0xFFFFFF);
        graphics.drawCenteredString(this.font, "Account Balance: " + formatted, centerX, panelTop + 18, 0x55FF55);

        super.render(graphics, mouseX, mouseY, partialTick);

        graphics.drawString(this.font, Component.literal("Players:"), panelLeft + 6, centerY - 48, 0xFFFFFF, false);

        int listTop = centerY - 28;
        int listBottom = centerY + 2 + VISIBLE_PLAYERS * 12;
        graphics.fill(panelLeft + 4, listTop - 2, panelRight - 4, listBottom + 2, 0xAA000000);

        int end = Math.min(playerUuids.size(), scrollOffset + VISIBLE_PLAYERS);
        if (playerUuids.isEmpty()) {
            graphics.drawString(this.font, Component.literal("No players available."), panelLeft + 8, listTop + 4, 0xAAAAAA, false);
        } else {
            for (int i = scrollOffset; i < end; i++) {
                int lineY = listTop + 4 + (i - scrollOffset) * 12;
                int color = 0xFFFFFF;
                if (i == selectedPlayerIndex) {
                    graphics.fill(panelLeft + 6, lineY - 1, panelRight - 6, lineY + 11, 0x552266FF);
                    color = 0xFFFFA0;
                }
                graphics.drawString(this.font, Component.literal(playerMap.get(playerUuids.get(i))), panelLeft + 8, lineY, color, false);
            }
        }

        graphics.drawCenteredString(this.font, "Selected: " + getSelectedName(), centerX, centerY + 46, 0xFFFFFF);
    }
}
