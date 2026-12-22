# DukaanOS

SaaS software for small shopkeepers and Instagram sellers.

DukaanOS helps a small business run the whole shop from one place: products and inventory, billing with GST invoices, UPI payments and udhaar/khata, orders from walk-in customers, Instagram and WhatsApp, customer dues, expenses, reports, and a shareable storefront catalog link for online sellers.

AI is built into the workflow: photo-to-product listings, receipt scanning, reorder predictions, customer reply drafts, and plain-English sales insights.

## Stack

- Backend: Java 25, Spring Boot 4.2.1, PostgreSQL, Redis, Docker
- Frontend: Next.js 16.5.2, React 19.2, TypeScript
- Daily habit: one small, meaningful commit every day

## Repository layout

- `backend/` - Spring Boot API
- `frontend/` - Next.js web app
- `docs/ROADMAP.md` - phased build plan
- `docker-compose.yml` - local PostgreSQL and Redis

## Run locally

Start the database and cache:

```bash
docker compose up -d
```

Start the backend:

```bash
cd backend
mvn spring-boot:run
```

Start the frontend:

```bash
cd frontend
npm install
npm run dev
```

## Commit style

Commit messages start with a plain verb and have no type prefix or colon.

Examples:

- Create DukaanOS monorepo scaffold
- Added product inventory API
- Create shop onboarding flow
