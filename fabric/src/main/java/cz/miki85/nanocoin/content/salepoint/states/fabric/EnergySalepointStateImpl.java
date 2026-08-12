package dev.ithundxr.createnanocoin.content.salepoint.states.fabric;

import dev.ithundxr.createnanocoin.compat.Mods;
import dev.ithundxr.createnanocoin.content.salepoint.containers.InvalidatableWrappingEnergyBuffer;
import dev.ithundxr.createnanocoin.content.salepoint.types.EnergyBuffer;

public class EnergySalepointStateImpl {
    public static InvalidatableWrappingEnergyBuffer createBufferWrapper(EnergyBuffer buffer) {
        return Mods.CREATEADDITION.runIfInstalled(
            () -> () -> CCACompat.createBufferWrapper(buffer)
        ).orElseGet(() -> new InvalidatableWrappingEnergyBuffer(buffer));
    }
}
