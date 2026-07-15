package com.shopmanagement.platform.common.packaging;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class PackagingMathTest {

    @Test
    void toBaseQuantity_packMultiplies() {
        assertEquals(13, PackagingMath.toBaseQuantity(1, SaleUnit.PACK, 10)
                + PackagingMath.toBaseQuantity(3, SaleUnit.BASE, 10));
    }

    @Test
    void fromBaseQuantity_splitsPacksAndLoose() {
        PackagingMath.PackBreakdown b = PackagingMath.fromBaseQuantity(975, 10);
        assertEquals(97, b.fullPacks());
        assertEquals(5, b.looseBaseUnits());
        assertEquals(975, b.totalBaseUnits());
    }

    @Test
    void priceConversion_roundTrip() {
        double pack = 20.0;
        double base = PackagingMath.pricePerBaseUnit(pack, 10);
        assertEquals(2.0, base, 0.0001);
        assertEquals(pack, PackagingMath.pricePerPack(base, 10), 0.0001);
    }

    @Test
    void rejectsNonPositiveSaleQuantity() {
        assertThrows(IllegalArgumentException.class,
                () -> PackagingMath.toBaseQuantity(0, SaleUnit.BASE, 10));
    }
}
