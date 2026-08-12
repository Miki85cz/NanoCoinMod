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

package dev.ithundxr.createnanocoin.mixin.client;

import dev.ithundxr.createnanocoin.mixin_interfaces.IAdminModePlayer;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(LocalPlayer.class)
public class MixinLocalPlayer implements IAdminModePlayer {
    @Unique
    private boolean nanocoin$adminMode;

    @Override
    public boolean nanocoin$isAdminMode() {
        return nanocoin$adminMode;
    }

    @Override
    public void nanocoin$setAdminMode(boolean adminMode) {
        nanocoin$adminMode = adminMode;
    }
}
