package com.shopmanagement.platform.common;

/** Feature toggle keys (plan, ai_features JSON, or admin override). */
public enum FeatureCode {
    COPILOT,
    DEMAND_FORECAST,
    BUNDLES_CROSS_SELL,
    PRESCRIPTION_OCR,
    STOCK_ANOMALIES,
    WHATSAPP,
    SMS,
    ANALYTICS,
    /** Path lab rule-assisted report interpretation drafts (human review required). */
    LAB_SMART_REPORT,
    /** FHIR R4 DiagnosticReport / Observation export for released reports. */
    LAB_FHIR_EXPORT,
    /** ABHA ID link + consent stub for lab patients. */
    LAB_ABHA_LINK,
    /** OpenAI-compatible LLM drafts (falls back to rule engine). */
    LAB_LLM_DRAFT,
    /** Push FHIR bundles to registered subscription callbacks on release. */
    LAB_FHIR_PUSH,
    /** OCR / paste Rx text → suggested lab panels. */
    LAB_RX_OCR
}
