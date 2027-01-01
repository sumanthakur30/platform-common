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

    @Test
    void impliedModules_polyclinic_includesOpdCodes() {
        var modules = BusinessTypeCapabilities.impliedModuleCodes(
                BusinessTypeCapabilities.forBusinessType("POLYCLINIC"));
        assertTrue(modules.contains("BILLING"));
        assertTrue(modules.contains("CUSTOMERS"));
        assertTrue(modules.contains("DOCTORS"));
        assertTrue(modules.contains("PATIENT_QUEUE"));
        assertTrue(modules.contains("PHARMACY"));
    }

    @Test
    void impliedModules_pathLab_includesBilling() {
        var modules = BusinessTypeCapabilities.impliedModuleCodes(
                BusinessTypeCapabilities.forBusinessType("PATH_LAB"));
        assertTrue(modules.contains("BILLING"));
        assertTrue(modules.contains("LAB"));
    }

    @Test
    void impliedModules_autoParts_includesAutoPartsCode() {
        var modules = BusinessTypeCapabilities.impliedModuleCodes(
                BusinessTypeCapabilities.forBusinessType("AUTO_PARTS"));
        assertTrue(modules.contains("AUTO_PARTS"));
        assertFalse(modules.contains("DOCTORS"));
    }

    @Test
    void hotel_isNotRetailCatalog() {
        BusinessTypeCapabilityProfile p = BusinessTypeCapabilities.forBusinessType("HOTEL");
        assertFalse(p.retailCatalog());
        assertFalse(p.pathLab());
        var modules = BusinessTypeCapabilities.impliedModuleCodes(p);
        assertTrue(modules.contains("HOTEL"));
        assertFalse(modules.contains("DOCTORS"));
    }

    @Test
    void hotelManagementAlias_resolvesToHotel() {
        BusinessTypeCapabilityProfile p = BusinessTypeCapabilities.forBusinessType("HOTEL_MANAGEMENT");
        assertFalse(p.retailCatalog());
        assertTrue(BusinessTypeCapabilities.isHotelBusinessType("HOTEL_MANAGEMENT"));
    }
}
