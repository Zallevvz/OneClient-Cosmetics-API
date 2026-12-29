# Integration architecture

## Current upstream boundary

The OneClient wardrobe implementation is part of its Rust application and uses internal PolyPlus services. The launcher also has internal launch-time authentication plumbing. These are implementation details, not a public third-party Java/Fabric contract.

A Minecraft mod must not scrape private launcher state, copy bearer credentials, reverse engineer authorization checks to evade them, or present a cosmetic as owned without upstream authorization.

## Required upstream contract

Before implementing a OneClient provider, obtain maintainer confirmation for:

- An officially supported IPC, local socket, plugin API, or documented HTTP endpoint.
- Which cosmetic fields third-party clients may read.
- How the authenticated Minecraft UUID is bound to the OneClient account.
- How equipped-cosmetic authorization is represented and verified.
- Whether asset URLs are public, signed, or short-lived.
- Rate limits, compatibility guarantees, and redistribution terms.

## Preferred bridge

Prefer a launcher-owned, read-only IPC bridge. The launcher should retain all credentials and expose only a minimal response, for example:

- authenticated Minecraft UUID;
- cosmetic ID and display name;
- cosmetic slot;
- an approved HTTPS asset URL or stable asset identifier;
- response schema version and expiry.

The mod should never receive a bearer token. The bridge should validate the active account and return only cosmetics already authorized by the OneClient service.

## Provider contract in this repository

CosmeticsProvider is the adapter boundary. Implementations are discovered through Java ServiceLoader. CosmeticsApi exposes a safe facade and degrades to NOT_INSTALLED when no provider is present.

Provider implementations must:

1. Bind every response to the requested Minecraft UUID.
2. Return only server-authorized equipped cosmetics.
3. Treat network, parsing, and bridge failures as unavailable data, not as permission to guess.
4. Validate response sizes and schema versions.
5. Never log credentials or signed URLs.
6. Avoid blocking the Minecraft render thread; fetch and refresh data asynchronously in the eventual adapter.

## Rendering and assets

Rendering is intentionally not implemented yet. Asset format, model transforms, animation rules, and rendering hooks must be based on a confirmed upstream contract rather than guessed. When asset loading is added, it must use HTTPS only, bounded downloads, timeouts, a cache directory, and safe image decoding.

## Independent fallback

If OneClient does not offer a supported bridge, the project may implement a separate community cosmetics provider with its own server, assets, and clear branding. It must not impersonate OneClient or claim that community cosmetics are OneClient-owned.
