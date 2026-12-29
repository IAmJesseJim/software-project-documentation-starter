# API Reference

## 1. Purpose
This document defines the application's **programmatic interface**: base URLs, authentication expectations, conventions, endpoints, schemas, errors, pagination, and versioning.

## 2. API overview
- **Style:** [REST / GraphQL / RPC / mixed]
- **Base URL (local):** [e.g. http://localhost:3000/api/v1]
- **Base URL (production):** [URL]
- **Versioning:** [Path / header / schema]
- **Content type:** [e.g. application/json]
- **Authentication:** See `AUTHENTICATION & SECURITY.md`.

Never document live credentials, tokens, or private keys.

## 3. General conventions
Define naming, HTTP methods, status codes, date/time format, ID format, filtering, sorting, pagination, idempotency, rate limits, and request size limits.

Example response envelope (use consistently if adopted):
```json
{
  "data": { "id": "example-id" },
  "meta": { "requestId": "req_example" }
}
```

## 4. Endpoint catalogue
| Method | Path | Purpose | Access |
|---|---|---|---|
| POST | /auth/login | Authenticate a user | Public, rate-limited |
| GET | /users/me | Get current user | Authenticated |
| GET | /projects | List accessible projects | Authorized user |
| POST | /projects | Create a project | Authorized user |

## 5. Endpoint specification template
### `POST /api/v1/projects`
**Purpose:** Create a project.

**Authentication:** Required.

**Authorization:** Caller must have permission to create projects in the selected workspace.

**Request**
```json
{
  "name": "Website redesign"
}
```

**Success — `201 Created`**
```json
{
  "data": {
    "id": "prj_123",
    "name": "Website redesign"
  }
}
```

**Possible errors**
- `400` — malformed request
- `401` — missing or invalid authentication
- `403` — authenticated but not permitted
- `409` — conflicting state
- `422` — field validation failed
- `429` — rate limit exceeded
- `500` — unexpected server error

These are examples; document the actual behavior of each endpoint.

## 6. Validation and errors
Define field-level validation, stable error codes, safe messages, correlation/request IDs, and whether clients may retry.

## 7. Pagination, filtering, and sorting
Example query: `GET /projects?limit=20&cursor=abc&sort=-createdAt`.

Explain limits, cursor behavior, allowed filters, and stable ordering.

## 8. Webhooks and asynchronous operations
Document event names, payloads, signatures, retries, ordering, duplicate delivery, and verification.

## 9. API security
Specify authentication, authorization, CORS, CSRF where relevant, rate limiting, input validation, output filtering, and audit logging.

## 10. Deprecation and versioning policy
Explain compatibility windows, sunset notices, migration guides, and breaking-change approval.

## 11. Examples and tooling
Link to OpenAPI/Swagger specifications, Postman collections, generated clients, and sandbox environments.
