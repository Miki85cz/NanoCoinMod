package cz.miki85.nanocoin.init;

import java.util.Arrays;

public class ModItems {
    // Array sorted in descending order for efficient cash redemption/breakdown algorithms
    public static final long[] DENOMINATIONS = {
        100000, 50000, 20000, 10000, 5000, 2000, 1000, 
        500, 200, 100, 50, 20, 10, 5, 2, 1
    };

    /**
     * Converts a denomination value to its registry name.
     * Example: 100 -> "money100"
     */
    public static String getMoneyRegistryName(long denomination) {
        return "money" + denomination;
    }
}