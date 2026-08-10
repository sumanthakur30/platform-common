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
    PATIENT_QUEUE,
    AUTO_PARTS,
    WORKSHOP,
    /** Optional paid Omnichannel add-on (Amazon/Flipkart/Shopify/Website). Not in default plans. */
    MARKETPLACE
}
