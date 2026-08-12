/*
 * NanoCoin
 * Copyright (c) 2023-2024 The Railways Team
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Lesser General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
 * GNU Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with this program. If not, see <https://www.gnu.org/licenses/>.
 */

package dev.ithundxr.createnanocoin.content.depositor;

import com.simibubi.create.compat.computercraft.AbstractComputerBehaviour;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import com.simibubi.create.foundation.utility.Components;
import com.simibubi.create.foundation.utility.Couple;
import com.simibubi.create.foundation.utility.Lang;
import dev.ithundxr.createnanocoin.compat.computercraft.ComputerCraftProxy;
import dev.ithundxr.createnanocoin.config.NanoCoinConfig;
import dev.ithundxr.createnanocoin.content.backend.Coin;
import dev.ithundxr.createnanocoin.content.backend.behaviours.SliderStylePriceBehaviour;
import dev.ithundxr.createnanocoin.content.backend.trust_list.TrustListMenu;
import dev.ithundxr.createnanocoin.content.coins.MergingCoinBag;
import dev.ithundxr.createnanocoin.registry.NanoCoinBlocks;
import dev.ithundxr.createnanocoin.registry.NanoCoinMenuTypes;
import dev.ithundxr.createnanocoin.util.TextUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class BrassDepositorBlockEntity extends AbstractDepositorBlockEntity implements MenuProvider {

    private SliderStylePriceBehaviour price;
    public AbstractComputerBehaviour computerBehaviour;

    public BrassDepositorBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    @Override
    public void addBehaviours(List<BlockEntityBehaviour> behaviours) {
        price = new SliderStylePriceBehaviour(this, this::addCoin, this::getCoinCount);
        behaviours.add(computerBehaviour = ComputerCraftProxy.behaviour(this));
        behaviours.add(price);
    }

    public int getCoinCount(Coin coin) {
        return this.inventory.getDiscrete(coin);
    }

    @Override
    public @NotNull Component getDisplayName() {
        return Components.translatable("block.nanocoin.brass_depositor");
    }

    @Nullable
    @Override
    public AbstractContainerMenu createMenu(int i, @NotNull Inventory inventory, @NotNull Player player) {
        if (!isTrusted(player))
            return null;
        return new BrassDepositorMenu(NanoCoinMenuTypes.BRASS_DEPOSITOR.get(), i, inventory, this);
    }

    public int getTotalPrice() {
        return price.getTotalPrice();
    }

    public int getPrice(Coin coin) {
        return price.getPrice(coin);
    }

    public void setPrice(Coin coin, int price) {
        this.price.setPrice(coin, price);
    }

    public void disableClientPriceRead() {
        price.disableClientRead();
    }

    public void addCoins(int totalPrice) {
        MergingCoinBag coinBag = new MergingCoinBag(totalPrice);

        for (int i = Coin.values().length - 1; i >= 0; i--) {
            Coin coin = Coin.values()[i];
            int count = coinBag.get(coin).getFirst();
            if (count > 0) {
                coinBag.subtract(coin, count);
                addCoin(coin, count);
            }
        }
    }

    @Override
    public boolean addToTooltip(List<Component> tooltip, boolean isPlayerSneaking) {
        Couple<Integer> referenceAndSpurs = NanoCoinConfig.common().referenceCoin.get().convert(price.getTotalPrice());
        int cogs = referenceAndSpurs.getFirst();
        int spurs = referenceAndSpurs.getSecond();
        MutableComponent balanceLabel = Components.translatable("block.nanocoin.brass_depositor.tooltip.price",
            TextUtils.formatInt(cogs), NanoCoinConfig.common().referenceCoin.get().getName(cogs), spurs);
        Lang.builder()
            .add(balanceLabel.withStyle(Coin.closest(price.getTotalPrice()).rarity.color))
            .forGoggles(tooltip);

        for (MutableComponent component : price.getCondensedPriceBreakdown()) {
            Lang.builder()
                .add(component)
                .forGoggles(tooltip);
        }
        return true;
    }

    @Override
    public void openTrustListMenu(ServerPlayer player) {
        TrustListMenu.openMenu(this, player, NanoCoinBlocks.BRASS_DEPOSITOR.asStack());
    }
}
