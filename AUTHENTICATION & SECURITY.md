# Authentication and Security

## 1. Purpose
This document records how the application **identifies users, controls access, protects data, and responds to security risks**. It should describe implemented controls and approved policies, not aspirational claims.

## 2. Security principles
- Least privilege and deny by default.
- Verify identity and authorization on trusted server-side boundaries.
- Minimize collection and retention of sensitive data.
- Use secure defaults and defense in depth.
- Keep secrets out of source control and logs.
- Make security-relevant actions auditable.

## 3. Authentication
Document supported methods, such as password-based login, passkeys, single sign-on, or external identity providers.

For each method specify:
- Enrollment and identity verification
- Credential storage and hashing approach
- Login, logout, session expiry, and revocation
- Password reset and account recovery
- Multi-factor authentication policy
- Brute-force protection and rate limits

Never store plaintext passwords. Use a modern, purpose-built password hashing algorithm and current configuration guidance.

## 4. Authorization
Describe roles, permissions, resource ownership, tenant/workspace boundaries, and policy enforcement. Explain whether the model is RBAC, ABAC, or a combination.

Example:
| Role | Read own data | Manage team | Manage platform |
|---|---:|---:|---:|
| Member | Yes | No | No |
| Team admin | Yes | Yes | No |
| Platform admin | As authorized | Yes | Yes |

This is illustrative; define actual permissions and avoid relying on UI hiding as access control.

## 5. Session and token management
Document cookie flags (`HttpOnly`, `Secure`, and appropriate `SameSite`), token audience/issuer/expiry, refresh rotation, revocation, CSRF protections, and storage rules appropriate to the client type.

## 6. Application security controls
Address:
- Input validation and output encoding
- SQL injection and parameterized queries
- XSS, CSRF, and clickjacking
- CORS policy
- SSRF and file-upload validation
- Rate limiting and abuse prevention
- Dependency and supply-chain scanning
- Secure headers and TLS
- Error handling without information leakage

## 7. Data protection
Classify data, define encryption in transit and at rest, key management, retention, deletion, backups, exports, and access auditing. Identify applicable privacy and regulatory obligations.

## 8. Secrets management
Use approved secret managers or protected environment configuration. Rotate exposed credentials immediately. Provide a safe `.env.example` with names but no real values.

## 9. Logging and incident response
Define security events to log, sensitive data to exclude, alert ownership, incident severity, containment, investigation, notification, and recovery procedures.

## 10. Threat model
| Asset | Threat | Mitigation |
|---|---|---|
| User accounts | Credential stuffing | Rate limits, MFA, anomaly detection |
| Tenant data | Cross-tenant access | Server-side tenant authorization and tests |
| API | Injection | Validation and parameterized queries |

## 11. Security testing and release gates
Specify dependency scans, static analysis, dynamic testing, permission tests, secret scanning, penetration testing where appropriate, and remediation expectations.

## 12. Security contacts and reporting
Provide a monitored security contact or responsible disclosure process. Do not publish private incident details in this repository.
