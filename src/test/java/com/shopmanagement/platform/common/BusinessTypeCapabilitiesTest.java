package com.shopmanagement.platform.common;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BusinessTypeCapabilitiesTest {

    @Test
    void pharmacy_hasDispenseAndTenantWideCatalog() {
        BusinessTypeCapabilityProfile p = BusinessTypeCapabilities.forBusinessType("PHARMACY");
        assertTrue(p.pharmacyDispense());
        assertTrue(p.tenantWideProductCatalog());
        assertFalse(p.pathLab());
    }

    @Test
    void pathLab_hidesRetailCatalog() {
        BusinessTypeCapabilityProfile p = BusinessTypeCapabilities.forBusinessType("PATH_LAB");
        assertTrue(p.pathLab());
        assertFalse(p.retailCatalog());
    }

    @Test
    void unknownRetail_defaultsSafely() {
        BusinessTypeCapabilityProfile p = BusinessTypeCapabilities.forBusinessType("GROCERY");
        assertTrue(p.retailCatalog());
        assertFalse(p.pharmacyDispense());
    }
}
