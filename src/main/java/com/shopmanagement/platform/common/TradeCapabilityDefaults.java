package com.shopmanagement.platform.common;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/**
 * Derives Marg-parity capability packs and pharmacy compliance mode from business type
 * when shop columns are unset. POLYCLINIC never auto-enables STRICT or WHOLESALE.
 */
public final class TradeCapabilityDefaults {

    public static final String PACK_CLINIC = "CLINIC";
    public static final String PACK_RETAIL_RX = "RETAIL_RX";
    public static final String PACK_WHOLESALE = "WHOLESALE";
    public static final String PACK_FINANCE_LITE = "FINANCE_LITE";
    public static final String PACK_COMPLIANCE_IN = "COMPLIANCE_IN";
    public static final String PACK_MFG = "MFG";
    /** Path lab IQC / NABL / reagent / CC settlement surfaces. */
    public static final String PACK_LAB_QUALITY = "LAB_QUALITY";
    /** Path lab CC / franchise / home-collection GPS network. */
    public static final String PACK_LAB_NETWORK = "LAB_NETWORK";
    /** Path lab microbiology + histopathology specialty. */
    public static final String PACK_LAB_SPECIALTY = "LAB_SPECIALTY";
    /** Path lab AI draft + FHIR export + ABHA link surfaces. */
    public static final String PACK_LAB_ECOSYSTEM = "LAB_ECOSYSTEM";

    public static final String COMPLIANCE_OFF = "OFF";
    public static final String COMPLIANCE_SOFT = "SOFT";
    public static final String COMPLIANCE_STRICT = "STRICT";

    private TradeCapabilityDefaults() {
    }

    public static List<String> defaultPacksForBusinessType(String businessType) {
        String bt = normalize(businessType);
        Set<String> packs = new LinkedHashSet<>();
        if ("POLYCLINIC".equals(bt) || "CLINIC".equals(bt)) {
            packs.add(PACK_CLINIC);
            packs.add(PACK_RETAIL_RX);
        } else if ("PHARMACY".equals(bt) || "MEDICAL".equals(bt) || "RETAIL_PHARMACY".equals(bt)) {
            packs.add(PACK_RETAIL_RX);
        } else if ("WHOLESALE".equals(bt) || "DISTRIBUTOR".equals(bt)
                || "AUTO_PARTS_DISTRIBUTOR".equals(bt) || bt.contains("DISTRIBUT")) {
            packs.add(PACK_WHOLESALE);
            packs.add(PACK_RETAIL_RX);
            packs.add(PACK_FINANCE_LITE);
            packs.add(PACK_COMPLIANCE_IN);
        } else if ("MANUFACTURER".equals(bt) || "MFG".equals(bt)) {
            packs.add(PACK_MFG);
            packs.add(PACK_FINANCE_LITE);
        } else if ("PATH_LAB".equals(bt) || "PATHOLOGY_LAB".equals(bt) || "DIAGNOSTIC_LAB".equals(bt)) {
            packs.add(PACK_CLINIC);
            packs.add(PACK_LAB_QUALITY);
            packs.add(PACK_LAB_NETWORK);
            packs.add(PACK_LAB_SPECIALTY);
            packs.add(PACK_LAB_ECOSYSTEM);
        }
        return List.copyOf(packs);
    }

    /**
     * POLYCLINIC/CLINIC default OFF so clinical dispense is never blocked by schedule gates.
     * Standalone pharmacy defaults STRICT for Marg-like chemist compliance.
     */
    public static String defaultComplianceModeForBusinessType(String businessType) {
        String bt = normalize(businessType);
        if ("POLYCLINIC".equals(bt) || "CLINIC".equals(bt) || "PATH_LAB".equals(bt)
                || "PATHOLOGY_LAB".equals(bt) || "DIAGNOSTIC_LAB".equals(bt)) {
            return COMPLIANCE_OFF;
        }
        if ("PHARMACY".equals(bt) || "MEDICAL".equals(bt) || "RETAIL_PHARMACY".equals(bt)
                || "WHOLESALE".equals(bt) || "DISTRIBUTOR".equals(bt)
                || "AUTO_PARTS_DISTRIBUTOR".equals(bt) || bt.contains("DISTRIBUT")) {
            return COMPLIANCE_STRICT;
        }
        return COMPLIANCE_OFF;
    }

    public static String normalizeComplianceMode(String raw, String businessType) {
        if (raw == null || raw.isBlank()) {
            return defaultComplianceModeForBusinessType(businessType);
        }
        String mode = raw.trim().toUpperCase(Locale.ROOT);
        if (COMPLIANCE_OFF.equals(mode) || COMPLIANCE_SOFT.equals(mode) || COMPLIANCE_STRICT.equals(mode)) {
            return mode;
        }
        return defaultComplianceModeForBusinessType(businessType);
    }

    public static List<String> resolvePacks(String storedJsonOrCsv, String businessType) {
        List<String> parsed = parsePacks(storedJsonOrCsv);
        if (!parsed.isEmpty()) {
            return parsed;
        }
        return defaultPacksForBusinessType(businessType);
    }

    public static boolean hasPack(List<String> packs, String pack) {
        if (packs == null || pack == null) {
            return false;
        }
        String want = pack.trim().toUpperCase(Locale.ROOT);
        for (String p : packs) {
            if (p != null && want.equals(p.trim().toUpperCase(Locale.ROOT))) {
                return true;
            }
        }
        return false;
    }

    private static List<String> parsePacks(String raw) {
        if (raw == null || raw.isBlank()) {
            return List.of();
        }
        String trimmed = raw.trim();
        List<String> out = new ArrayList<>();
        if (trimmed.startsWith("[")) {
            // Lightweight JSON array parse: ["CLINIC","RETAIL_RX"]
            String inner = trimmed.substring(1, trimmed.endsWith("]") ? trimmed.length() - 1 : trimmed.length());
            for (String part : inner.split(",")) {
                String token = part.trim().replace("\"", "").replace("'", "");
                if (!token.isEmpty()) {
                    out.add(token.toUpperCase(Locale.ROOT));
                }
            }
            return List.copyOf(out);
        }
        for (String part : trimmed.split("[,;\\s]+")) {
            if (!part.isBlank()) {
                out.add(part.trim().toUpperCase(Locale.ROOT));
            }
        }
        return List.copyOf(out);
    }

    private static String normalize(String raw) {
        return raw == null ? "" : raw.trim().toUpperCase(Locale.ROOT);
    }
}
