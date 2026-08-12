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

package cz.miki85.nanocoin;

import cz.miki85.nanocoin.registry.NanoCoinPackets;
import cz.miki85.nanocoin.registry.NanoCoinPartialModels;
import cz.miki85.nanocoin.registry.NanoCoinPonderIndex;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class NanoCoinClient {

    public static final Map<UUID, String> bankAccountLabels = new HashMap<>();
    public static final Map<UUID, String> subAccountLabels = new HashMap<>();

    public static void init() {
        NanoCoinPackets.PACKETS.registerS2CListener();

        NanoCoinPonderIndex.register();

        NanoCoinPartialModels.init();
    }
}
