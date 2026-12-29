# OneClient Cosmetics API

A client-side Fabric integration layer for Minecraft **26.2**. The goal is to provide a clean boundary between Minecraft rendering code and an officially supported cosmetics source.

> **Current status: foundation / no OneClient bridge yet.** This project does not unlock paid cosmetics, forge ownership, or bypass OneClient/PolyPlus checks.

## What exists

- Fabric client mod entrypoint.
- A small public API for cosmetic metadata and equipped-cosmetic snapshots.
- Provider discovery through Java ServiceLoader.
- Defensive validation of cosmetic IDs, names, HTTPS asset URLs, and player snapshots.
- Graceful fallback when no provider is installed or a provider fails.
- GitHub Actions build and unit tests.

## What does not exist yet

- No working OneClient connection or official bridge.
- No cosmetic renderer or downloaded asset cache.
- No account login, token handling, or ownership emulation.
- No guarantee that OneClient exposes a third-party mod API.

The OneClient wardrobe implementation currently lives inside its Rust application and uses internal PolyPlus services. Internal launcher implementation details are not a supported Java/Fabric API. We will only add a OneClient adapter after its maintainers confirm a supported integration contract.

## Requirements

| Component | Version |
|---|---:|
| Minecraft | 26.2 |
| Java | 25 |
| Fabric Loader | 0.19.3+ |
| Fabric API | 0.161.2+26.2 |
| Fabric Loom | 1.20 |
| Gradle | 9.9 |

## Build

The GitHub Actions workflow builds the project and runs unit tests on every push to main, pull request, or manual workflow dispatch.

For a local build, install Java 25 and Gradle 9.9, then run:

    gradle clean build

The JAR is created in build/libs/. The sources JAR is also generated.

## Project structure

- OneClientCosmetics.java — Fabric entrypoint.
- api/CosmeticsApi.java — safe facade for querying the active provider.
- api/CosmeticsProvider.java — provider contract.
- api/CosmeticDescriptor.java — validated cosmetic metadata.
- docs/INTEGRATION.md — integration design and security boundary.
- src/test/ — API unit tests.

## Provider integration

A provider is discovered using Java ServiceLoader. An implementation must be packaged with a service declaration at:

    META-INF/services/dev.zallevvz.oneclientcosmetics.api.CosmeticsProvider

The file contains the fully qualified provider implementation class name. A provider must return only server-authorized equipped cosmetics for the requested Minecraft UUID. It must not treat client-supplied ownership claims as authorization.

## Roadmap

1. Confirm a supported OneClient bridge and its terms with the maintainers.
2. Implement a read-only adapter that never exposes launcher credentials to mods.
3. Add cosmetic asset loading with strict URL validation, size limits, caching, and timeouts.
4. Add rendering hooks only after the data contract and asset formats are confirmed.
5. Add integration tests against a documented bridge and publish versioned releases.

## Security

- Never log, store, or commit launcher access tokens.
- Never accept client-side claims as proof of ownership.
- Never load cosmetic assets from arbitrary HTTP or local file URLs.
- Keep OneClient cosmetics distinct from cosmetics belonging to any independent community service.

See SECURITY.md for reporting guidance.
