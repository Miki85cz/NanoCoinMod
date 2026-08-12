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

package cz.miki85.nanocoin.base.data;

import com.tterrag.registrate.builders.BlockBuilder;
import com.tterrag.registrate.builders.ItemBuilder;
import com.tterrag.registrate.util.nullness.NonNullUnaryOperator;
import dev.architectury.injectables.annotations.ExpectPlatform;
import cz.miki85.nanocoin.content.bank.BankTerminalBlock;
import cz.miki85.nanocoin.content.bank.blaze_banker.BlazeBankerBlock;
import cz.miki85.nanocoin.content.depositor.AbstractDepositorBlock;
import cz.miki85.nanocoin.content.salepoint.SalepointBlock;
import cz.miki85.nanocoin.content.vendor.VendorBlock;
import net.minecraft.world.item.BlockItem;

public class BuilderTransformers {
    @ExpectPlatform
    public static <B extends AbstractDepositorBlock<?>, P> NonNullUnaryOperator<BlockBuilder<B, P>> depositor(String material) {
        throw new AssertionError();
    }

    @ExpectPlatform
    public static <B extends BankTerminalBlock, P> NonNullUnaryOperator<BlockBuilder<B, P>> bankTerminal() {
        throw new AssertionError();
    }

    @ExpectPlatform
    public static <B extends BlazeBankerBlock, P> NonNullUnaryOperator<BlockBuilder<B, P>> blazeBanker() {
        throw new AssertionError();
    }

    @ExpectPlatform
    public static <B extends VendorBlock, P> NonNullUnaryOperator<BlockBuilder<B, P>> vendor(boolean creative) {
        throw new AssertionError();
    }

    @ExpectPlatform
    public static <I extends BlockItem, P> NonNullUnaryOperator<ItemBuilder<I, P>> vendorItem(boolean creative) {
        throw new AssertionError();
    }

    @ExpectPlatform
    public static <B extends SalepointBlock, P> NonNullUnaryOperator<BlockBuilder<B, P>> salepoint() {
        throw new AssertionError();
    }
}
