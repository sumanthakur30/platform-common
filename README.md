# platform-common

Shared platform types for [SugamFlow](https://github.com/sumanthakur30): module codes, plan entitlements, business capability profiles, and `@RequiresModule` / `@RequiresFeature` annotations.

**Maven coordinates:** `com.shopmanagement:platform-common:0.0.1-SNAPSHOT`

## Used by

- `security-common`
- `shop-service`, `product-service`, `stock-service`, `order-service`

## Build (local Maven repo)

Requires **Java 17** and Maven 3.9+.

```bash
git clone https://github.com/sumanthakur30/platform-common.git
cd platform-common
mvn -B install -DskipTests
```

Installs the JAR to `~/.m2/repository/com/shopmanagement/platform-common/0.0.1-SNAPSHOT/`.

## Main types

| Type | Purpose |
|------|---------|
| `ModuleCode` | Platform module identifiers |
| `FeatureCode` | Feature flag codes |
| `PlanCode` / `PlanEntitlements` | Subscription plan capabilities |
| `BusinessTypeCapabilities` | Business-type capability registry |
| `@RequiresModule` / `@RequiresFeature` | Declarative endpoint gating |

## Build order (shared libs)

1. **platform-common** (this repo)
2. [catalog-common](https://github.com/sumanthakur30/catalog-common) (product/order only)
3. [security-common](https://github.com/sumanthakur30/security-common)

## SugamFlow monorepo

In the full SugamFlow tree, this module lives next to microservices and is built by `docker/Dockerfile.common-libs` before service images.
