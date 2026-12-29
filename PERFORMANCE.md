# Performance and Optimization

## Purpose
Define performance expectations, measurement methods, budgets, optimization practices, and regression controls.

## Performance goals
Set targets based on real journeys and expected workload.

| Area | Metric | Target | Measurement |
|---|---|---|---|
| Web experience | Largest Contentful Paint | [Target] | [Tool] |
| API | p95 response time | [Target] | [APM/load test] |
| Database | Critical query latency | [Target] | [Monitoring] |
| Background jobs | Queue delay | [Target] | [Metrics] |

Do not adopt example targets without validating product needs and measurement conditions.

## Workload assumptions
Document concurrent users, requests per second, data volume, traffic patterns, file sizes, geography, and growth assumptions.

## Optimization areas
- Frontend: bundle size, code splitting, caching, images, lazy loading, rendering.
- Backend: algorithms, connection pooling, caching, concurrency, pagination, background jobs.
- Database: query plans, indexes, N+1 prevention, transaction duration, connection limits.
- Network: payload sizes, compression, request count, and external dependency latency.

## Caching
For each cache document data, key design, TTL, invalidation, consistency, capacity, eviction, and fallback behavior.

## Load testing and profiling
Define representative workloads, ramp-up, duration, test data, success criteria, and safe environments. Never load-test production without explicit approval and safeguards. Measure before optimizing.

## Regression prevention
Add automated budgets where useful, track trends, and investigate meaningful regressions. Include performance checks in release readiness.

## Optimization record
| Date | Area | Baseline | Change | Result |
|---|---|---|---|---|
| [Date] | [Area] | [Measurement] | [Optimization] | [Measurement] |
