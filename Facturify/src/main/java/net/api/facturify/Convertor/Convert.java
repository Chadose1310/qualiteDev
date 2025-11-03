package net.api.facturify.Convertor;

import java.math.BigDecimal;

public class Convert {
    public static int toCents(BigDecimal amount) {
        return amount
                .multiply(BigDecimal.valueOf(100))
                .intValue();
    }

}
