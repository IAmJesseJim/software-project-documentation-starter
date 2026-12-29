# Debugging and Troubleshooting

## 1. Purpose
This document provides a consistent approach to **diagnosing, reproducing, resolving, and preventing defects**. It should help developers investigate issues without guesswork or unsafe changes.

## 2. Debugging principles
- Reproduce before changing code.
- Identify the smallest failing case.
- Read the full error and relevant logs.
- Form and test one hypothesis at a time.
- Fix the root cause, not only the symptom.
- Add a regression test when practical.
- Avoid exposing secrets or personal data in diagnostic output.

## 3. Standard investigation workflow
1. Capture the exact error, timestamp, environment, and affected version.
2. Determine scope: one user, one tenant, one service, or all users.
3. Reproduce with safe test data.
4. Check recent deployments, configuration changes, migrations, and provider incidents.
5. Inspect correlated logs, metrics, traces, and request IDs.
6. Form a hypothesis and run a targeted test.
7. Apply the smallest safe fix.
8. Verify the fix and run regression tests.
9. Document the cause, resolution, and prevention.

## 4. Useful diagnostic information
Capture:
- Application version / commit
- Environment and runtime versions
- Operating system and browser/device
- Request or correlation ID
- Relevant sanitized logs
- Reproduction steps
- Expected and actual results
- Frequency and business impact

Never include passwords, access tokens, private keys, payment card data, or unnecessary personal information.

## 5. Common issue categories
### Application startup
Check required environment variables, dependency versions, port conflicts, file permissions, and startup logs.

### Database connection
Check hostname, port, database name, network access, TLS settings, credentials source, connection limits, and migration state.

### API failures
Check method/path, request schema, authentication, authorization, rate limits, server logs, and provider responses.

### Frontend issues
Check browser console, network requests, source maps, cache, build output, responsive state, and client/server contract mismatch.

### Integration failures
Check provider status, credential expiry, scopes, quotas, signature verification, timeouts, and idempotency behavior.

### Performance issues
Measure before optimizing. Inspect slow queries, N+1 requests, payload sizes, CPU/memory, queue depth, cache hit rate, and external latency.

## 6. Safe diagnostic commands
Use project-approved commands. Examples:
```bash
git status
git log -n 5 --oneline
# Add the project's documented health-check and log commands here.
```
Avoid running destructive commands against shared or production environments without explicit approval and a recovery plan.

## 7. Incident record template
```markdown
## Incident: [Short title]
- Date/time:
- Environment:
- Severity:
- Affected users/services:
- Detection method:
- Symptoms:
- Timeline:
- Root cause:
- Resolution:
- Follow-up actions:
- Owner:
```

## 8. Escalation
Define who owns each service, when to page or notify them, and how to escalate security, privacy, payment, or data-loss incidents.

## 9. Prevention and knowledge sharing
Turn recurring issues into automated tests, alerts, runbook improvements, safer defaults, or architecture changes. Link known issues to tracked tickets.
