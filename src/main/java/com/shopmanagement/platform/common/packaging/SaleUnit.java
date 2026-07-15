package com.shopmanagement.platform.common.packaging;

/**
 * Unit the cashier enters at billing time. {@link #PACK} is the purchasable pack (strip, bottle, box);
 * {@link #BASE} is the smallest dispensable unit (tablet, capsule, ml).
 */
public enum SaleUnit {
    PACK,
    BASE;

    public static SaleUnit parse(String raw) {
        if (raw == null || raw.isBlank()) {
            return BASE;
        }
        String u = raw.trim().toUpperCase();
        if ("PACK".equals(u) || "STRIP".equals(u)) {
            return PACK;
        }
        return BASE;
    }
}
