package com.shopmanagement.platform.common;

import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/**
 * Registry of business-type capabilities for backend effective-config resolution.
 * Keep in sync with shop-management-ui {@code business-type-capabilities.ts}.
 */
public final class BusinessTypeCapabilities {

    private static final Set<String> MEDICAL_WORKFLOW = Set.of("POLYCLINIC", "CLINIC");
    private static final Set<String> PATH_LAB_TYPES = Set.of("PATH_LAB", "PATHOLOGY_LAB");
    private static final Set<String> AUTO_TYPES = Set.of(
            "AUTO_PARTS", "AUTO_WORKSHOP", "AUTO_SERVICE_CENTER", "AUTO_DEALER",
            "AUTO_PARTS_DISTRIBUTOR", "TYRE_BATTERY_SHOP", "AUTO_MULTIBRAND");

    private static final BusinessTypeCapabilityProfile DEFAULT_RETAIL = profile(
            "RETAIL", false, false, true, false, false, false, false, "RETAIL", false, false);

    private static final Map<String, BusinessTypeCapabilityProfile> PROFILES = Map.ofEntries(
            Map.entry("POLYCLINIC", profile("POLYCLINIC", true, false, false, true, true, true, true, null, false, false)),
            Map.entry("CLINIC", profile("CLINIC", true, false, false, true, true, true, true, "POLYCLINIC", false, false)),
            Map.entry("PATH_LAB", profile("PATH_LAB", false, true, false, false, true, true, false, null, false, false)),
            Map.entry("MEDICAL", profile("MEDICAL", false, false, true, true, true, true, true, "PHARMACY", false, false)),
            Map.entry("PHARMACY", profile("PHARMACY", false, false, true, true, true, true, true, "PHARMACY_CHAIN", false, false)),
            Map.entry("AUTO_PARTS", autoProfile("AUTO_PARTS", false)),
            Map.entry("AUTO_WORKSHOP", autoProfile("AUTO_WORKSHOP", true)),
            Map.entry("AUTO_SERVICE_CENTER", autoProfile("AUTO_SERVICE_CENTER", true)),
            Map.entry("AUTO_DEALER", autoProfile("AUTO_DEALER", true)),
            Map.entry("AUTO_PARTS_DISTRIBUTOR", autoProfile("AUTO_PARTS_DISTRIBUTOR", false)),
            Map.entry("TYRE_BATTERY_SHOP", autoProfile("TYRE_BATTERY_SHOP", false)),
            Map.entry("AUTO_MULTIBRAND", autoProfile("AUTO_MULTIBRAND", false)),
            Map.entry("HOTEL", hotelProfile("HOTEL")),
            Map.entry("HOTEL_MANAGEMENT", hotelProfile("HOTEL")));

    private BusinessTypeCapabilities() {
    }

    /**
     * Modules implied by business type regardless of subscription plan (OPD, lab, pharmacy, auto).
     * Unioned with plan + shop {@code enabled_modules} in effective-config.
     */
    public static Set<String> impliedModuleCodes(BusinessTypeCapabilityProfile profile) {
        Set<String> modules = new LinkedHashSet<>();
        if (profile.polyclinicOpd()) {
            modules.add("BILLING");
            modules.add("CUSTOMERS");
            modules.add("DOCTORS");
            modules.add("PATIENT_RECORDS");
            modules.add("PATIENT_QUEUE");
            modules.add("PRESCRIPTION");
            modules.add("PHARMACY");
        }
        if (profile.pathLab()) {
            modules.add("BILLING");
            modules.add("CUSTOMERS");
            modules.add("LAB");
            modules.add("PATIENT_RECORDS");
            modules.add("PATIENT_QUEUE");
        }
        if (profile.pharmacyDispense() && !profile.polyclinicOpd()) {
            modules.add("BILLING");
            modules.add("PRESCRIPTION");
            modules.add("PHARMACY");
        }
        if (profile.automobileModule()) {
            modules.add("AUTO_PARTS");
        }
        if (profile.automobileWorkshop()) {
            modules.add("WORKSHOP");
        }
        if (isHotelBusinessType(profile.businessType())) {
            modules.add("HOTEL");
            modules.add("BILLING");
            modules.add("CUSTOMERS");
        }
        return modules;
    }

    public static boolean isHotelBusinessType(String raw) {
        String bt = normalize(raw);
        return "HOTEL".equals(bt) || "HOTEL_MANAGEMENT".equals(bt);
    }

    public static BusinessTypeCapabilityProfile forBusinessType(String raw) {
        String bt = normalize(raw);
        if (bt.isEmpty()) {
            return DEFAULT_RETAIL;
        }
        BusinessTypeCapabilityProfile direct = PROFILES.get(bt);
        if (direct != null) {
            return direct;
        }
        if (MEDICAL_WORKFLOW.contains(bt)) {
            return PROFILES.get("POLYCLINIC");
        }
        if (PATH_LAB_TYPES.contains(bt)) {
            return PROFILES.get("PATH_LAB");
        }
        if (AUTO_TYPES.contains(bt)) {
            return autoProfile(bt, bt.contains("WORKSHOP") || bt.contains("SERVICE") || bt.contains("DEALER"));
        }
        if (isHotelBusinessType(bt)) {
            return hotelProfile("HOTEL");
        }
        return profile(bt, false, false, true, false, false, false, false, "RETAIL", false, false);
    }

    private static BusinessTypeCapabilityProfile hotelProfile(String businessType) {
        return profile(businessType, false, false, false, false, false, false, false, "HOTEL", false, false);
    }

    private static BusinessTypeCapabilityProfile autoProfile(String businessType, boolean workshop) {
        return profile(businessType, false, false, true, false, false, false, false, "AUTO_PARTS", true, workshop);
    }

    private static BusinessTypeCapabilityProfile profile(
            String businessType,
            boolean polyclinicOpd,
            boolean pathLab,
            boolean retailCatalog,
            boolean pharmacyDispense,
            boolean healthcarePatients,
            boolean tenantWideClinicalRecords,
            boolean tenantWideProductCatalog,
            String procurementProfile,
            boolean automobileModule,
            boolean automobileWorkshop) {
        return new BusinessTypeCapabilityProfile(
                businessType,
                polyclinicOpd,
                pathLab,
                retailCatalog,
                pharmacyDispense,
                healthcarePatients,
                tenantWideClinicalRecords,
                tenantWideProductCatalog,
                procurementProfile,
                automobileModule,
                automobileWorkshop);
    }

    private static String normalize(String value) {
        if (value == null || value.isBlank()) {
            return "";
        }
        return value.trim().toUpperCase(Locale.ROOT);
    }
}
