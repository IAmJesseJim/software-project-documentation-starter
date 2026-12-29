# Model Context Protocol (MCP) Connection

## 1. Purpose
This document describes how this project connects to **Model Context Protocol (MCP)** servers and clients. MCP is a protocol for exposing tools, resources, and prompts to compatible AI applications. This document is relevant only if the project actually uses MCP.

## 2. MCP architecture
Document:
- MCP host/client application
- MCP server(s) and their responsibilities
- Transport used (for example, stdio or Streamable HTTP)
- Authentication and trust boundaries
- Tools, resources, and prompts exposed
- Data flow and approval requirements

Illustrative flow:
```mermaid
flowchart LR
  Host[AI Host] --> Client[MCP Client]
  Client <--> Server[MCP Server]
  Server --> Service[Approved Internal or External Service]
```

## 3. Server catalogue
| Server | Purpose | Transport | Environment |
|---|---|---|---|
| [server-name] | [Capability] | [stdio / Streamable HTTP] | [local / hosted] |

## 4. Configuration
Document the client-specific configuration location and required fields. Use placeholders only; do not commit credentials.

Illustrative configuration shape (exact schema depends on the MCP client):
```json
{
  "mcpServers": {
    "example-server": {
      "command": "node",
      "args": ["./servers/example/index.js"],
      "env": {
        "SERVICE_TOKEN": "${SERVICE_TOKEN}"
      }
    }
  }
}
```

Explain how environment variables are supplied securely and how to verify that the server starts and tools are discoverable. Never paste actual tokens or private keys into documentation.

## 5. Tools, resources, and prompts
For each exposed capability document:
- Name and purpose
- Input schema and validation
- Output shape
- Required permissions
- Side effects
- Error behavior
- Whether user confirmation is required

Example: `search_projects(query)` reads project metadata and returns authorized matching projects. It should not expose records outside the caller's access scope.

## 6. Security and trust
Treat tool arguments and returned content as untrusted. Apply least privilege, validate inputs, restrict filesystem/network access, protect secrets, and require explicit confirmation for destructive or externally visible actions.

## 7. Reliability and operations
Document timeouts, cancellation, retries, rate limits, logging, health checks, version compatibility, and server lifecycle management.

## 8. Testing
Test tool schemas, authorization, malformed input, unavailable dependencies, timeouts, error responses, and side-effect boundaries.

## 9. Troubleshooting
Include common connection, transport, process startup, authentication, schema, and client compatibility issues. Link to `DEBUGGING.md`.

## 10. References
Link to the official MCP specification and the documentation for the exact client/server SDK versions used by the project.
