# OneClient Cosmetics API

A Fabric-side integration project for Minecraft **26.2**.

## Current status

This repository is the initial, buildable project scaffold. It does **not** unlock paid OneClient cosmetics, forge ownership, or bypass OneClient/PolyPlus checks.

The OneClient source currently shows wardrobe operations implemented inside its Rust application and authenticated through its internal PolyPlus client. I have not found a documented, supported public Java/Fabric API contract for third-party mods. A Fabric mod cannot safely assume it can call those internal Rust functions directly.

The integration will therefore be implemented against a documented/approved bridge if OneClient provides one. Until then, this project keeps the boundary explicit and does not extract, log, or persist launcher access tokens.

## Requirements

- Minecraft 26.2
- Fabric Loader 0.19.3+
- Fabric API 0.161.2+26.2
- Java 25
- Gradle 9.5.1+
- Fabric Loom 1.17+

## Build

If Gradle 9.5.1 is installed:

```bash
gradle build
```

The mod JAR will be in `build/libs/`.

## Project layout

- `src/main/java/dev/zallevvz/oneclientcosmetics/OneClientCosmetics.java` — Fabric entrypoint.
- `src/main/java/dev/zallevvz/oneclientcosmetics/api/` — neutral cosmetic data/provider contracts.
- `docs/INTEGRATION.md` — integration boundary and next steps.

## Planned milestones

1. Confirm a supported OneClient bridge/API and its redistribution/use terms.
2. Implement a bridge adapter without exposing account tokens to mods or logs.
3. Render cosmetics only from server-authorized equipped-cosmetic data.
4. Add graceful fallback when OneClient or the bridge is unavailable.
5. Add integration tests and a release workflow.

## Important

Cosmetic ownership and equip permissions must remain authoritative on the OneClient service. This project will not fake ownership, reproduce private API calls to evade access controls, or make paid cosmetics appear as owned.
