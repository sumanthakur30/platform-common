package com.shopmanagement.platform.common;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

class TradeCapabilityDefaultsTest {

    @Test
    void polyclinicDefaults_softClinicPacks_complianceOff() {
        List<String> packs = TradeCapabilityDefaults.defaultPacksForBusinessType("POLYCLINIC");
        assertTrue(TradeCapabilityDefaults.hasPack(packs, "CLINIC"));
        assertTrue(TradeCapabilityDefaults.hasPack(packs, "RETAIL_RX"));
        assertFalse(TradeCapabilityDefaults.hasPack(packs, "WHOLESALE"));
        assertEquals("OFF", TradeCapabilityDefaults.defaultComplianceModeForBusinessType("POLYCLINIC"));
    }

    @Test
    void pharmacyDefaults_strictRetailRx() {
        List<String> packs = TradeCapabilityDefaults.defaultPacksForBusinessType("PHARMACY");
        assertTrue(TradeCapabilityDefaults.hasPack(packs, "RETAIL_RX"));
        assertFalse(TradeCapabilityDefaults.hasPack(packs, "CLINIC"));
        assertEquals("STRICT", TradeCapabilityDefaults.defaultComplianceModeForBusinessType("PHARMACY"));
    }

    @Test
    void wholesaleDefaults_includeFinanceAndCompliance() {
        List<String> packs = TradeCapabilityDefaults.defaultPacksForBusinessType("WHOLESALE");
        assertTrue(TradeCapabilityDefaults.hasPack(packs, "WHOLESALE"));
        assertTrue(TradeCapabilityDefaults.hasPack(packs, "FINANCE_LITE"));
        assertTrue(TradeCapabilityDefaults.hasPack(packs, "COMPLIANCE_IN"));
    }

    @Test
    void autoPartsDistributorDefaults_includeWholesalePack() {
        List<String> packs = TradeCapabilityDefaults.defaultPacksForBusinessType("AUTO_PARTS_DISTRIBUTOR");
        assertTrue(TradeCapabilityDefaults.hasPack(packs, "WHOLESALE"));
        assertTrue(TradeCapabilityDefaults.hasPack(packs, "RETAIL_RX"));
        assertEquals("STRICT", TradeCapabilityDefaults.defaultComplianceModeForBusinessType("AUTO_PARTS_DISTRIBUTOR"));
    }

    @Test
    void pathLabDefaults_includeClinicAndLabQuality() {
        List<String> packs = TradeCapabilityDefaults.defaultPacksForBusinessType("PATH_LAB");
        assertTrue(TradeCapabilityDefaults.hasPack(packs, "CLINIC"));
        assertTrue(TradeCapabilityDefaults.hasPack(packs, "LAB_QUALITY"));
        assertTrue(TradeCapabilityDefaults.hasPack(packs, "LAB_NETWORK"));
        assertTrue(TradeCapabilityDefaults.hasPack(packs, "LAB_SPECIALTY"));
        assertTrue(TradeCapabilityDefaults.hasPack(packs, "LAB_ECOSYSTEM"));
        assertEquals("OFF", TradeCapabilityDefaults.defaultComplianceModeForBusinessType("PATH_LAB"));
    }

    @Test
    void storedPacksOverrideDefaults() {
        List<String> packs = TradeCapabilityDefaults.resolvePacks("[\"CLINIC\"]", "PHARMACY");
        assertEquals(List.of("CLINIC"), packs);
        assertFalse(TradeCapabilityDefaults.hasPack(packs, "RETAIL_RX"));
    }

    @Test
    void invalidComplianceFallsBack() {
        assertEquals("OFF", TradeCapabilityDefaults.normalizeComplianceMode("NOPE", "POLYCLINIC"));
        assertEquals("SOFT", TradeCapabilityDefaults.normalizeComplianceMode("soft", "POLYCLINIC"));
    }
}
