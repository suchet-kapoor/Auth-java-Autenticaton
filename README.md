# Auth-JAVA-Autentication
Spring Boot backend + Vite/React/TypeScript frontend.

## Prerequisites
- Java 21+ (project targets 21), Maven 3.10+
- Node.js 20+ and npm

## Run the backend (local dev, in-memory H2 DB — no external DB needed)
```bash
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```
The `dev` profile uses H2 in memory. For the real DB config (MySQL RDS / SQL
Server), the default profile reads `application.properties` / `application-local.properties`.

Health check: http://localhost:8080/api/health

## Run the frontend (dev server with proxy)
```bash
cd frontend
npm install
npm run dev
```
Opens at http://localhost:5173 — `/api/*` calls are proxied to the backend on
:8080 (see `frontend/vite.config.ts`), so no CORS setup is needed in dev.

## Production build
```bash
cd frontend && npm run build   # outputs to frontend/dist
```

## Git / workflow conventions
- **Branches** must be named `dev/<feature>` (e.g. `dev/add-login`). CI rejects other names.
- **Pull requests** target `main`. CI (`ci.yml`) runs on every PR: backend build, frontend build, and guards that fail if the PR does not target `main`, uses a non-conforming branch name, or contains merge commits (rebase/squash instead).
- **Docker image** is built and pushed **only from `main`** (`docker-build.yml`); PRs never trigger it.
- Direct pushes to `main` are a process constraint (CI cannot hard-block them on the free tier for private repos).