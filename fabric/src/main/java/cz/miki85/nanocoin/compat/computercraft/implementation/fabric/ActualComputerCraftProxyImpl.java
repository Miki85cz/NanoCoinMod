/*
 * NanoCoin
 * Copyright (c) 2024 The Railways Team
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

package cz.miki85.nanocoin.compat.computercraft.implementation.fabric;

import com.google.common.collect.ImmutableMap;
import dan200.computercraft.api.detail.VanillaDetailRegistries;
import dan200.computercraft.api.peripheral.PeripheralLookup;
import cz.miki85.nanocoin.compat.computercraft.ComputerCraftProxy;
import cz.miki85.nanocoin.compat.computercraft.implementation.ComputerBehaviour;
import cz.miki85.nanocoin.compat.computercraft.implementation.peripherals.BankTerminalPeripheral;
import cz.miki85.nanocoin.content.bank.AuthorizedCardItem;
import cz.miki85.nanocoin.content.bank.CardItem;
import cz.miki85.nanocoin.content.bank.IDCardItem;
import cz.miki85.nanocoin.registry.NanoCoinBlocks;
import cz.miki85.nanocoin.registry.NanoCoinTags;
import cz.miki85.nanocoin.util.Utils;
import net.minecraft.core.registries.Registries;
import org.jetbrains.annotations.Nullable;

import java.util.Map;
import java.util.UUID;

public class ActualComputerCraftProxyImpl {
    public static void registerWithDependency() {
        /* Comment if computercraft.implementation is not in the source set */
        ComputerCraftProxy.computerFactory = ComputerBehaviour::new;

        PeripheralLookup.get().registerFallback((level, blockPos, blockState, blockEntity, direction) -> ComputerBehaviour.peripheralProvider(level, blockPos));

        Utils.runOnceRegistered(Registries.BLOCK, () -> {
            PeripheralLookup.get().registerForBlocks(
                (world, pos, state, blockEntity, context) -> BankTerminalPeripheral.INSTANCE,
                NanoCoinBlocks.BANK_TERMINAL.get()
            );
        });

        VanillaDetailRegistries.ITEM_STACK.addProvider((detailMap, stack) -> {
            Map<Object, @Nullable Object> cardDetails = null;
            if (NanoCoinTags.AllItemTags.CARDS.matches(stack)) {
                UUID accountID = CardItem.get(stack);
                if (accountID != null) {
                    cardDetails = Map.of(
                        "AccountID", accountID.toString()
                    );
                }
            } else if (NanoCoinTags.AllItemTags.AUTHORIZED_CARDS.matches(stack)) {
                AuthorizedCardItem.AuthorizationPair authorizationPair = AuthorizedCardItem.get(stack);
                if (authorizationPair != null) {
                    UUID accountID = authorizationPair.accountID();
                    UUID authorizationID = authorizationPair.authorizationID();
                    cardDetails = Map.of(
                        "AccountID", accountID.toString(),
                        "AuthorizationID", authorizationID.toString()
                    );
                }
            } else if (NanoCoinTags.AllItemTags.ID_CARDS.matches(stack)) {
                UUID id = IDCardItem.get(stack);
                if (id != null) {
                    cardDetails = Map.of(
                        "ID", id.toString()
                    );
                }
            }

            if (cardDetails != null)
                detailMap.put("nanocoin", ImmutableMap.of("card", cardDetails));
        });
    }
}
