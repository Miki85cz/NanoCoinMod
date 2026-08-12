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

package cz.miki85.nanocoin.registry.forge;

import cz.miki85.nanocoin.NanoCoin;
import cz.miki85.nanocoin.registry.NanoCoinCreativeModeTabs;

import static cz.miki85.nanocoin.registry.forge.NanoCoinCreativeModeTabsRegistrateDisplayItemsGeneratorImpl.getTabObject;

public class NanoCoinCreativeModeTabsTabsImpl {
    public static void use(NanoCoinCreativeModeTabs.Tabs tab) {
        NanoCoin.registrate().setCreativeTab(getTabObject(tab.getKey()));
    }
}
