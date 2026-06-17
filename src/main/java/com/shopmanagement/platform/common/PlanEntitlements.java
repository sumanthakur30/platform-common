package com.shopmanagement.platform.common;

import java.util.Collections;
import java.util.EnumSet;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/** Static plan → module/feature entitlements (DB plan_definitions overrides when present). */
public final class PlanEntitlements {

    private static final Map<PlanCode, Set<ModuleCode>> MODULES = Map.of(
            PlanCode.STARTER, enumSet(
                    ModuleCode.PRODUCTS, ModuleCode.INVENTORY, ModuleCode.CUSTOMERS, ModuleCode.BILLING),
            PlanCode.STANDARD, enumSet(
                    ModuleCode.PRODUCTS, ModuleCode.INVENTORY, ModuleCode.CUSTOMERS, ModuleCode.BILLING,
                    ModuleCode.PURCHASE, ModuleCode.SUPPLIERS, ModuleCode.GST_REPORTS, ModuleCode.BARCODE),
            PlanCode.BASIC, enumSet(
                    ModuleCode.PRODUCTS, ModuleCode.INVENTORY, ModuleCode.CUSTOMERS, ModuleCode.BILLING,
                    ModuleCode.PURCHASE, ModuleCode.SUPPLIERS, ModuleCode.GST_REPORTS, ModuleCode.BARCODE),
            PlanCode.PROFESSIONAL, enumSet(
                    ModuleCode.PRODUCTS, ModuleCode.INVENTORY, ModuleCode.CUSTOMERS, ModuleCode.BILLING,
                    ModuleCode.PURCHASE, ModuleCode.SUPPLIERS, ModuleCode.GST_REPORTS, ModuleCode.BARCODE,
                    ModuleCode.BATCH, ModuleCode.EXPIRY, ModuleCode.CRM, ModuleCode.ADVANCED_REPORTS),
            PlanCode.ENTERPRISE, enumSet(
                    ModuleCode.PRODUCTS, ModuleCode.INVENTORY, ModuleCode.CUSTOMERS, ModuleCode.BILLING,
                    ModuleCode.PURCHASE, ModuleCode.SUPPLIERS, ModuleCode.GST_REPORTS, ModuleCode.BARCODE,
                    ModuleCode.BATCH, ModuleCode.EXPIRY, ModuleCode.CRM, ModuleCode.ADVANCED_REPORTS,
                    ModuleCode.MULTI_OUTLET, ModuleCode.API_ACCESS, ModuleCode.AUDIT_LOGS,
                    ModuleCode.CUSTOM_BRANDING, ModuleCode.WORKFLOW_ENGINE));

    private PlanEntitlements() {
    }

    public static Set<ModuleCode> modulesForPlan(String planCodeRaw) {
        PlanCode plan = parsePlan(planCodeRaw);
        if (plan == null) {
            return MODULES.get(PlanCode.STANDARD);
        }
        return MODULES.getOrDefault(plan, MODULES.get(PlanCode.STANDARD));
    }

    public static PlanCode parsePlan(String raw) {
        if (raw == null || raw.isBlank()) {
            return null;
        }
        String normalized = raw.trim().toUpperCase(Locale.ROOT);
        try {
            return PlanCode.valueOf(normalized);
        } catch (IllegalArgumentException ex) {
            return null;
        }
    }

    public static Set<String> moduleCodesForPlan(String planCodeRaw) {
        Set<String> out = new LinkedHashSet<>();
        for (ModuleCode code : modulesForPlan(planCodeRaw)) {
            out.add(code.name());
        }
        return Collections.unmodifiableSet(out);
    }

    @SafeVarargs
    private static Set<ModuleCode> enumSet(ModuleCode... values) {
        return Collections.unmodifiableSet(EnumSet.copyOf(Set.of(values)));
    }
}
