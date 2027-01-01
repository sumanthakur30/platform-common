package com.shopmanagement.platform.common;

/** Platform module codes — unioned with shop {@code enabled_modules}. */
public enum ModuleCode {
    PRODUCTS,
    INVENTORY,
    CUSTOMERS,
    BILLING,
    PURCHASE,
    SUPPLIERS,
    GST_REPORTS,
    BARCODE,
    BATCH,
    EXPIRY,
    CRM,
    ADVANCED_REPORTS,
    MULTI_OUTLET,
    API_ACCESS,
    AUDIT_LOGS,
    CUSTOM_BRANDING,
    WORKFLOW_ENGINE,
    PRESCRIPTION,
    DOCTORS,
    PATIENT_RECORDS,
    FOLLOW_UP,
    PHARMACY,
    LAB,
    /**
     * Optional clinic/hospital add-on: referring doctor may view connected/external Path Lab PDFs.
     * Not implied by {@code LAB} (lab-staff workspace). Configure on the POLYCLINIC/HOSPITAL plan.
     */
    DOCTOR_LAB_REPORTS,
    PATIENT_QUEUE,
    AUTO_PARTS,
    WORKSHOP,
    /** Optional paid Omnichannel add-on (Amazon/Flipkart/Shopify/Website). Not in default plans. */
    MARKETPLACE,
    /**
     * Chargeable Cashbook add-on: daily income, daily expense, and cash/bank day book.
     * Not implied by {@code BILLING}. Enable via Super Admin → Platform Subscription or per-shop opt-in.
     */
    CASHBOOK,
    /**
     * Chargeable Field Force add-on: promoters and salesmen for a shop.
     * Not included in default plans. Enable per shop, or via platform feature {@code FEATURE_FIELD_FORCE}.
     * Caps are {@code MAX_PROMOTERS}, {@code MAX_SALESMEN}, and {@code MAX_FIELD_USERS} (missing or -1 = unlimited).
     */
    FIELD_FORCE,
    /**
     * Hotel Management workspace. Implied for {@code HOTEL} tenants.
     * Day-to-day ops use hotel-ui; shop-management-ui remains Super Admin onboarding.
     */
    HOTEL
}
