package cz.miki85.nanocoin;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Constants {
    public static final String MOD_ID = "nanocoin";
    public static final String MOD_NAME = "NanoCoin";
    public static final Logger LOG = LoggerFactory.getLogger(MOD_NAME);

    public static final long[] DENOMINATIONS = {
        1, 2, 5, 10, 20, 50, 100, 200, 500, 
        1000, 2000, 5000, 10000, 20000, 50000, 100000
    };
}