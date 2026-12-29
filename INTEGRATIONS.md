# External Integrations

## 1. Purpose
This document is the inventory and operating guide for **third-party APIs, platforms, identity providers, payment services, messaging systems, storage providers, and other external dependencies**.

## 2. Integration inventory
| Provider | Purpose | Environment | Owner | Criticality |
|---|---|---|---|---|
| [Provider] | [Why it is used] | [Sandbox / production] | [Owner] | [High / medium / low] |

## 3. Per-integration specification
For each provider document:
- Business purpose and affected user journeys
- Official documentation and API version
- Account ownership and access process
- Sandbox and production configuration
- Authentication method and required scopes
- Data sent and received
- Webhooks/events and signature verification
- Rate limits, quotas, and pricing considerations
- Timeouts, retries, idempotency, and error mapping
- Monitoring, support contacts, and fallback behavior
- Data residency, privacy, and retention implications

## 4. Configuration and secrets
List environment variable names and their purpose, never secret values.

```env
PROVIDER_BASE_URL=
PROVIDER_CLIENT_ID=
PROVIDER_CLIENT_SECRET=
PROVIDER_WEBHOOK_SECRET=
```

Store credentials in an approved secret manager or protected environment configuration. Separate sandbox and production credentials.

## 5. Reliability patterns
Specify connection and response timeouts, bounded retries with backoff, circuit breakers where useful, idempotency keys, queueing, dead-letter handling, and graceful degradation.

Do not blindly retry non-idempotent operations such as charges or transfers.

## 6. Webhooks
Document endpoint paths, provider signature verification, replay protection, event deduplication, ordering assumptions, response timing, and retry handling. Treat webhook payloads as untrusted until verified.

## 7. Data mapping
Map provider fields to internal domain concepts. Document units, currencies, time zones, status translations, and handling of missing or unknown values.

## 8. Failure and reconciliation
Explain how to detect partial failures, reconcile provider and internal records, replay safe events, and escalate unresolved discrepancies.

## 9. Integration testing
Use provider sandboxes or mocks. Cover successful flows, invalid credentials, timeouts, duplicate events, rate limits, malformed payloads, and provider outages.

## 10. Change management
Track API version changes, deprecations, credential rotations, contract changes, and provider status notices.
