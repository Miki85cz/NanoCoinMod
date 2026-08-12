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

package cz.miki85.nanocoin.registry;

import com.simibubi.create.foundation.data.CreateRegistrate;
import com.tterrag.registrate.builders.MenuBuilder;
import com.tterrag.registrate.util.entry.MenuEntry;
import com.tterrag.registrate.util.nullness.NonNullSupplier;
import cz.miki85.nanocoin.NanoCoin;
import cz.miki85.nanocoin.content.backend.trust_list.TrustListMenu;
import cz.miki85.nanocoin.content.backend.trust_list.TrustListScreen;
import cz.miki85.nanocoin.content.bank.SubAccountListMenu;
import cz.miki85.nanocoin.content.bank.SubAccountListScreen;
import cz.miki85.nanocoin.content.bank.blaze_banker.BlazeBankerMenu;
import cz.miki85.nanocoin.content.bank.blaze_banker.BlazeBankerScreen;
import cz.miki85.nanocoin.content.depositor.AndesiteDepositorMenu;
import cz.miki85.nanocoin.content.depositor.AndesiteDepositorScreen;
import cz.miki85.nanocoin.content.bank.BankMenu;
import cz.miki85.nanocoin.content.bank.BankScreen;
import cz.miki85.nanocoin.content.depositor.BrassDepositorMenu;
import cz.miki85.nanocoin.content.depositor.BrassDepositorScreen;
import cz.miki85.nanocoin.content.salepoint.SalepointConfigMenu;
import cz.miki85.nanocoin.content.salepoint.SalepointConfigScreen;
import cz.miki85.nanocoin.content.salepoint.SalepointPurchaseMenu;
import cz.miki85.nanocoin.content.salepoint.SalepointPurchaseScreen;
import cz.miki85.nanocoin.content.vendor.VendorMenu;
import cz.miki85.nanocoin.content.vendor.VendorScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.MenuAccess;
import net.minecraft.world.inventory.AbstractContainerMenu;

public class NanoCoinMenuTypes {
    private static final CreateRegistrate REGISTRATE = NanoCoin.registrate();

    public static final MenuEntry<AndesiteDepositorMenu> ANDESITE_DEPOSITOR = register(
        "andesite_depositor",
        AndesiteDepositorMenu::new,
        () -> AndesiteDepositorScreen::new
    );

    public static final MenuEntry<BrassDepositorMenu> BRASS_DEPOSITOR = register(
        "brass_depositor",
        BrassDepositorMenu::new,
        () -> BrassDepositorScreen::new
    );

    public static final MenuEntry<BankMenu> BANK = register(
        "bank",
        BankMenu::new,
        () -> BankScreen::new
    );

    public static final MenuEntry<TrustListMenu> TRUST_LIST = register(
        "trust_list",
        TrustListMenu::new,
        () -> TrustListScreen::new
    );

    public static final MenuEntry<BlazeBankerMenu> BLAZE_BANKER = register(
        "blaze_banker",
        BlazeBankerMenu::new,
        () -> BlazeBankerScreen::new
    );

    public static final MenuEntry<VendorMenu> VENDOR = register(
        "vendor",
        VendorMenu::new,
        () -> VendorScreen::new
    );

    public static final MenuEntry<SubAccountListMenu> SUB_ACCOUNT_LIST = register(
        "sub_account_list",
        SubAccountListMenu::new,
        () -> SubAccountListScreen::new
    );

    public static final MenuEntry<SalepointConfigMenu> SALEPOINT_CONFIG = register(
        "salepoint_config",
        SalepointConfigMenu::new,
        () -> SalepointConfigScreen::new
    );

    public static final MenuEntry<SalepointPurchaseMenu> SALEPOINT_PURCHASE = register(
        "salepoint_purchase",
        SalepointPurchaseMenu::new,
        () -> SalepointPurchaseScreen::new
    );

    private static <C extends AbstractContainerMenu, S extends Screen & MenuAccess<C>> MenuEntry<C> register(
        String name, MenuBuilder.ForgeMenuFactory<C> factory, NonNullSupplier<MenuBuilder.ScreenFactory<C, S>> screenFactory) {
        return REGISTRATE
            .menu(name, factory, screenFactory)
            .register();
    }

    @SuppressWarnings("EmptyMethod")
    public static void register() {}
}
