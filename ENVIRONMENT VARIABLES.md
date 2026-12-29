# Environment Variables and Configuration

## Purpose
Reference runtime configuration: each variable, its purpose, whether it is required, and how it is managed safely.

## Principles
- Commit `.env.example` files with names and safe placeholders only.
- Never commit real credentials, tokens, private keys, or production connection strings.
- Separate development, staging, and production values.
- Validate required configuration at startup.
- Prefer an approved secret manager for sensitive values.
- Assume client-exposed values are public.

## Variable catalogue
| Variable | Required | Sensitive | Example / default | Purpose |
|---|---|---|---|---|
| `APP_ENV` | Yes | No | `development` | Runtime environment |
| `APP_PORT` | No | No | `3000` | Server port |
| `DATABASE_URL` | Yes | Yes | `<set-locally>` | Database connection |
| `LOG_LEVEL` | No | No | `info` | Logging verbosity |
| `AUTH_SECRET` | Yes | Yes | `<generate-securely>` | Authentication secret |

Replace this illustrative catalogue with actual project variables.

## Example file
```env
APP_ENV=development
APP_PORT=3000
DATABASE_URL=
LOG_LEVEL=debug
AUTH_SECRET=
```

## Validation and lifecycle
Document required-variable validation, type checks, safe defaults, and behavior when values are missing. Do not print secret values in logs.

For each secret, identify its approved storage location, access roles, rotation owner, and emergency revocation process.

## Adding or changing a variable
1. Define its purpose and whether it is secret.
2. Add a safe placeholder to the example file.
3. Add startup validation and tests.
4. Configure required environments.
5. Update this reference and deployment instructions.
6. Rotate or revoke old credentials when necessary.

See `DEBUGGING.md` for configuration troubleshooting.
