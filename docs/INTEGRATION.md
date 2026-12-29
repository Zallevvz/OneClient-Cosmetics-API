# Integration notes

## What the OneClient source currently tells us

The OneClient repository contains wardrobe logic in its Rust application. The wardrobe query layer calls the internal PolyPlus API client to fetch player cosmetics and outfit data. The launcher also passes a PolyPlus launch token and profile identifier into the launched game process.

Those implementation details are not, by themselves, a public third-party mod API contract. In particular, the launch token is a credential and must not be copied into config files, crash reports, debug output, or this repository.

## Required upstream contract

Before implementing a real adapter, confirm all of the following with the OneClient maintainers:

- Is there an officially supported IPC, local socket, plugin API, or documented HTTP endpoint for mods?
- Which fields may third-party mods read?
- How is the Minecraft player UUID bound to the authenticated OneClient account?
- What is the intended authorization model for equipped cosmetics?
- Are asset URLs public, signed, or short-lived?
- What are the compatibility and redistribution terms?

## Recommended bridge shape

Prefer a launcher-owned local IPC bridge. The launcher should keep credentials private and expose only a narrow, read-only response containing the authenticated Minecraft UUID and currently equipped, server-authorized cosmetic descriptors. The mod should not receive a bearer token.

If the upstream project does not offer a supported bridge, the fallback is to build an independent cosmetic system for users of this mod, with its own server and clearly separate assets. It must not impersonate OneClient cosmetics.
