package cz.miki85.nanocoin.content.salepoint.states.fabric;

import cz.miki85.nanocoin.compat.Mods;
import cz.miki85.nanocoin.content.salepoint.containers.InvalidatableWrappingEnergyBuffer;
import cz.miki85.nanocoin.content.salepoint.types.EnergyBuffer;

public class EnergySalepointStateImpl {
    public static InvalidatableWrappingEnergyBuffer createBufferWrapper(EnergyBuffer buffer) {
        return Mods.CREATEADDITION.runIfInstalled(
            () -> () -> CCACompat.createBufferWrapper(buffer)
        ).orElseGet(() -> new InvalidatableWrappingEnergyBuffer(buffer));
    }
}
