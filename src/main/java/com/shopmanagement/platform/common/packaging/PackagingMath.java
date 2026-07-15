package com.shopmanagement.platform.common.packaging;

/**
 * Converts between pack-level and base-unit quantities for pharmacy inventory.
 * Stock is always stored in base units; billing may be entered per pack or per base unit.
 */
public final class PackagingMath {

    private PackagingMath() {
    }

    public static int normalizeUnitsPerPack(Integer unitsPerPack) {
        if (unitsPerPack == null || unitsPerPack < 1) {
            return 1;
        }
        return unitsPerPack;
    }

    public static boolean isPackaged(Integer unitsPerPack) {
        return normalizeUnitsPerPack(unitsPerPack) > 1;
    }

    public static int toBaseQuantity(int saleQuantity, SaleUnit saleUnit, Integer unitsPerPack) {
        if (saleQuantity <= 0) {
            throw new IllegalArgumentException("saleQuantity must be greater than zero");
        }
        int upp = normalizeUnitsPerPack(unitsPerPack);
        if (saleUnit == null || saleUnit == SaleUnit.BASE || upp <= 1) {
            return saleQuantity;
        }
        long base = (long) saleQuantity * upp;
        if (base > Integer.MAX_VALUE) {
            throw new IllegalArgumentException("quantity exceeds maximum");
        }
        return (int) base;
    }

    public record PackBreakdown(int fullPacks, int looseBaseUnits, int totalBaseUnits) {
    }

    public static PackBreakdown fromBaseQuantity(int baseQuantity, Integer unitsPerPack) {
        int upp = normalizeUnitsPerPack(unitsPerPack);
        int total = Math.max(0, baseQuantity);
        if (upp <= 1) {
            return new PackBreakdown(0, total, total);
        }
        int packs = total / upp;
        int loose = total % upp;
        return new PackBreakdown(packs, loose, total);
    }

    public static double pricePerBaseUnit(double packPrice, Integer unitsPerPack) {
        int upp = normalizeUnitsPerPack(unitsPerPack);
        if (upp <= 1) {
            return packPrice;
        }
        return packPrice / upp;
    }

    public static double pricePerPack(double baseUnitPrice, Integer unitsPerPack) {
        int upp = normalizeUnitsPerPack(unitsPerPack);
        return baseUnitPrice * upp;
    }

    /** Quantity multiplier for billing (price × this). Falls back to base quantity for legacy rows. */
    public static double billingQuantity(Integer baseQuantity, Integer saleUnitQty) {
        if (saleUnitQty != null && saleUnitQty > 0) {
            return saleUnitQty;
        }
        return baseQuantity != null ? baseQuantity : 0;
    }
}
