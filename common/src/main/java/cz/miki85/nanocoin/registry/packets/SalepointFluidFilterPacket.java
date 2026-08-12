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

package cz.miki85.nanocoin.registry.packets;

import cz.miki85.nanocoin.content.salepoint.SalepointConfigMenu;
import cz.miki85.nanocoin.content.salepoint.states.FluidSalepointState;
import cz.miki85.nanocoin.multiloader.C2SPacket;
import cz.miki85.nanocoin.multiloader.fluid.MultiloaderFluidStack;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;

public record SalepointFluidFilterPacket(MultiloaderFluidStack filter) implements C2SPacket {

    public SalepointFluidFilterPacket(FriendlyByteBuf buf) {
        this(MultiloaderFluidStack.readFromPacket(buf));
    }

    @Override
    public void write(FriendlyByteBuf buffer) {
        filter.writeToPacket(buffer);
    }

    @Override
    @SuppressWarnings("DataFlowIssue")
    public void handle(ServerPlayer sender) {
        if (sender.containerMenu instanceof SalepointConfigMenu salepointConfigMenu) {
            if (salepointConfigMenu.getSalepointState() instanceof FluidSalepointState fluidSalepointState) {
                fluidSalepointState.setFilter(filter, salepointConfigMenu.contentHolder.getLevel(), salepointConfigMenu.contentHolder.getBlockPos(), sender);
            }
        }
    }
}
