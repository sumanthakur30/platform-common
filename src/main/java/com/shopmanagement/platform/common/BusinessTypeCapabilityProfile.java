package com.shopmanagement.platform.common;

/** Business-type capability profile — mirrors Angular {@code business-type-capabilities.ts}. */
public record BusinessTypeCapabilityProfile(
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
}
