# Security policy

## Scope

This project is an integration layer for cosmetic metadata. It must not be used to bypass purchases, forge ownership, extract launcher credentials, or evade upstream authorization.

## Reporting a vulnerability

Please do not publish exploitable details in a public issue. Contact the repository maintainer privately through the contact information on the GitHub profile and include:

- affected version or commit;
- impact and conditions required to reproduce;
- a minimal proof of concept, if safe to share.

## Credential handling

Never include access tokens, session cookies, signed private URLs, or account data in issues, logs, screenshots, test fixtures, or commits. If a credential is accidentally exposed, revoke it immediately through its issuing service.

## Design requirements

- Upstream services remain authoritative for ownership and equipped state.
- Provider failures must fail closed (no cosmetic data), not assume permission.
- Asset downloads must use HTTPS, bounded response sizes, and timeouts.
- Do not execute downloaded assets or deserialize untrusted Java objects.
