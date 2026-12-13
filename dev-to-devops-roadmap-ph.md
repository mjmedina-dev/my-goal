# From Student → Developer → DevOps Engineer
### A Philippine roadmap for 2026 and beyond

> Written for a graduating student in the Philippines.
> Tool versions, exam names, prices, and salaries are approximate as of late 2026. **Always verify on the official site before paying for anything.**

---

## How to use this file

- Every lesson is a checkbox `- [ ]`. Change it to `- [x]` only when you can **explain it to someone and use it in a project**, not just when you've watched a video about it.
- Each phase ends with a **milestone project** and a **"Done when"** list. Don't move on until it's met, or skip it on purpose and write down why.
- Items marked **(optional)** can be cut if you fall behind. Never cut the projects or the ongoing tracks.
- Put this file in a GitHub repo and tick boxes as you go. Your commit history becomes proof of consistency, which employers like.
- To read it nicely in VS Code, press `Ctrl+Shift+V`.

## Contents

- **Part 0:** Set-up and study system
- **Part 1:** The 18-month developer curriculum
  - Phase 1 · Months 1–3 · Foundations
  - Phase 2 · Months 4–6 · Front-end + enterprise language basics
  - Phase 3 · Months 7–9 · Back-end, data, and delivery
  - Phase 4 · Months 10–12 · Full-stack capstone
  - Phase 5 · Months 13–15 · Differentiators: AI, cloud, system design
  - Phase 6 · Months 16–18 · Job readiness
  - Ongoing tracks (all 18 months)
- **Part 2:** The DevOps path (after the 18 months)
- **Part 3:** Certifications
- **Part 4:** Becoming appealing to employers
- **Part 5:** How to actually finish all of this
- **Appendix A:** Resources
- **Appendix B:** Project idea bank (PH-flavoured)
- **Appendix C:** Weekly and monthly review templates

---

# Part 0: Set-up and study system

## 0.1 Your machine

- [ ] Install **WSL2 + Ubuntu LTS** and do all development inside it
- [ ] Windows Terminal + VS Code with the WSL extension (or Cursor)
- [ ] Node.js through a version manager (`fnm` or `nvm`), Git, Docker Desktop (WSL2 backend)
- [ ] A professional GitHub username, a real profile photo, two-factor auth turned on
- [ ] Apply for the **GitHub Student Developer Pack** (free tools, cloud credits, Copilot for students)
- [ ] Turn on **Microsoft Learn** and **AWS Skill Builder** accounts (both have free learning paths)
- [ ] Hardware note: **16 GB RAM** is strongly recommended once you run Docker and Kubernetes. 8 GB works for months 1–6.
- [ ] Brownout plan: power bank or UPS for your router, offline docs (DevDocs.io has an offline mode)

## 0.2 Your study system

- [ ] Create a `learning-log` repo with one Markdown file per week. Write 3–5 lines a day: *what I learned, what broke, how I fixed it.* This becomes interview material and blog material later.
- [ ] Set a fixed weekly schedule (template in Part 5)
- [ ] Start an **Anki** deck (spaced repetition) for commands, concepts, and interview questions
- [ ] Find one accountability partner or study group (classmate, Discord server, local community)

## 0.3 Rules for using AI while you learn

| Period | Rule |
|---|---|
| Months 1–6 | AI **explains**, you **type**. Ask "why does this work?" and "what's wrong with my code?", not "write it for me". |
| Months 7–18 | AI can write boilerplate and tests. You must be able to explain every line it writes. |
| Always | Review AI output the way a senior reviewer would: edge cases, security, tests. Interviews test you without AI. |

---

# Part 1: The 18-month developer curriculum

**Time assumption:** about 20–25 hours a week during school, more during breaks.
**Main stack:** TypeScript full stack (React, Node, PostgreSQL)
**Enterprise track:** Java + Spring Boot **or** C# + .NET. Choose after reading 30 job posts in your target city. Java is slightly more common in banks and fintech, .NET in Microsoft-heavy outsourcing firms.

---

## Phase 1 · Months 1–3 · Foundations

### Module 1.1: Command line and Linux basics
- [ ] What a shell is; Bash vs Zsh vs PowerShell
- [ ] Navigation: `pwd`, `ls`, `cd`, absolute vs relative paths, `~`
- [ ] Files: `touch`, `mkdir -p`, `cp`, `mv`, `rm`, `cat`, `less`, `head`, `tail -f`
- [ ] Searching: `find`, `grep`, `rg` (ripgrep)
- [ ] Pipes and redirection: `|`, `>`, `>>`, `2>`, `&&`, `||`
- [ ] Permissions: `chmod`, `chown`, users and groups, `sudo`
- [ ] Processes: `ps`, `top`/`htop`, `kill`, background jobs (`&`, `fg`, `bg`)
- [ ] Environment variables, `PATH`, `.bashrc` / `.zshrc`
- [ ] Installing software with `apt`
- [ ] SSH keys: generate one and add it to GitHub
- [ ] Your first shell script: variables, `if`, loops, arguments
- [ ] **Practice:** OverTheWire *Bandit* levels 0–15 (an early taste of DevOps)

### Module 1.2: Git and GitHub
- [ ] What version control solves; repository, commit, working tree, staging area
- [ ] `init`, `clone`, `status`, `add`, `commit`, `log`, `diff`
- [ ] Good commit messages (Conventional Commits: `feat:`, `fix:`, `docs:`)
- [ ] Branches: `switch`, `merge`; fast-forward vs merge commit
- [ ] Remotes: `push`, `pull`, `fetch`; `origin` vs `upstream`
- [ ] Resolving merge conflicts calmly
- [ ] `rebase` (and when *not* to), `stash`, `restore`, `revert`, `reset`, and which ones are safe
- [ ] `.gitignore`; never commit secrets (and what to do if you do)
- [ ] Pull requests, code review etiquette, draft PRs
- [ ] GitHub Issues, Projects (kanban), Releases, writing a README
- [ ] Branching strategies: GitHub Flow vs trunk-based vs Git Flow
- [ ] Forking and contributing to someone else's repo
- [ ] **Practice:** *Learn Git Branching* (interactive website)

### Module 1.3: How the web works
- [ ] The client–server model; what happens when you type a URL and press Enter
- [ ] DNS: domains, record types (A, AAAA, CNAME, MX, TXT), TTL
- [ ] IP addresses, ports, TCP vs UDP (concepts)
- [ ] HTTP: methods, status codes, headers, body, cookies
- [ ] HTTPS and TLS: certificates, why the padlock matters
- [ ] HTTP/1.1 vs HTTP/2 vs HTTP/3 (concepts)
- [ ] How browsers parse and render a page (overview)
- [ ] CORS: what it is and why you'll fight it
- [ ] Caching: `Cache-Control`, ETags, CDNs
- [ ] Inspect real requests with `curl -v` and the DevTools Network tab

### Module 1.4: HTML
- [ ] Document structure, `<head>`, charset, viewport meta tag
- [ ] Semantic elements: `header`, `nav`, `main`, `article`, `section`, `aside`, `footer`
- [ ] Text, lists, links, images (with meaningful `alt`), `figure`
- [ ] Tables (only for tabular data)
- [ ] Forms: input types, `label`, validation attributes, `fieldset`/`legend`
- [ ] `<button>` vs `<a>`, and when each one is correct
- [ ] Media: `video`, `audio`, `picture`, responsive images (`srcset`, `sizes`)
- [ ] `<dialog>`, `<details>`/`<summary>`
- [ ] SEO basics: `<title>`, meta description, Open Graph tags

### Module 1.5: CSS
- [ ] Selectors, specificity, cascade, inheritance
- [ ] Box model, `box-sizing: border-box`, margin collapse
- [ ] Units: `px`, `rem`, `em`, `%`, `vw`/`vh`, `dvh`, `ch`
- [ ] `display`, positioning (`relative`, `absolute`, `fixed`, `sticky`), `z-index`
- [ ] **Flexbox** (all of it)
- [ ] **Grid**: template areas, `repeat(auto-fit, minmax())`
- [ ] Responsive, mobile-first design; media queries
- [ ] Container queries
- [ ] Custom properties (CSS variables), theming, dark mode
- [ ] Modern selectors: `:has()`, `:is()`, `:where()`, native nesting
- [ ] Typography and fluid sizing with `clamp()`
- [ ] Transitions, animations, `prefers-reduced-motion`
- [ ] Cascade layers (`@layer`) and why Tailwind uses them
- [ ] **Practice:** rebuild 3 landing pages you like, for practice only (don't publish copies as your own work)

### Module 1.6: Accessibility (a11y)
- [ ] Why it matters: real users, and a hard requirement for many US, Australian, and EU clients (WCAG 2.2 AA)
- [ ] Semantic HTML first, ARIA second ("no ARIA is better than bad ARIA")
- [ ] Keyboard navigation, focus order, visible focus styles, skip links
- [ ] Colour contrast; never rely on colour alone
- [ ] Accessible forms: labels, error messages, required fields
- [ ] Screen reader basics using **NVDA** (free on Windows)
- [ ] Testing with Lighthouse and axe DevTools

### Module 1.7: JavaScript
- [ ] Values and types, `let`/`const`, operators, truthy/falsy
- [ ] Control flow and loops
- [ ] Functions: declarations, arrow functions, default and rest parameters
- [ ] Scope, hoisting, closures
- [ ] Objects, arrays, destructuring, spread
- [ ] Array methods: `map`, `filter`, `reduce`, `find`, `some`, `every`, `toSorted`
- [ ] Strings, template literals, `Intl` for dates and currency (format ₱ properly)
- [ ] `this`, classes, prototypes (concepts)
- [ ] ES modules: `import` / `export`
- [ ] Errors: `try/catch/finally`, custom error classes
- [ ] Async JS: the event loop, callbacks, Promises, `async/await`, `Promise.all`
- [ ] `fetch`, JSON, loading and error states
- [ ] The DOM: selecting elements, events, event delegation, creating elements
- [ ] Browser storage: `localStorage`, `sessionStorage`, cookies (overview)
- [ ] `Map`, `Set`, optional chaining `?.`, nullish coalescing `??`
- [ ] Debugging: breakpoints, `debugger`, `console.table`

### Module 1.8: TypeScript
- [ ] Why TypeScript; `tsc`, `tsconfig.json`, `strict` mode
- [ ] Primitive types, arrays, tuples, `any` vs `unknown` vs `never`
- [ ] Type aliases vs interfaces
- [ ] Union and intersection types, literal types
- [ ] Narrowing: `typeof`, `in`, `instanceof`, discriminated unions
- [ ] Typing functions: parameters, return types, overloads
- [ ] Generics: functions, types, constraints (`extends`)
- [ ] Utility types: `Partial`, `Required`, `Pick`, `Omit`, `Record`, `ReturnType`, `Awaited`
- [ ] `as const`, `satisfies`, `keyof`, `typeof`, indexed access types
- [ ] Mapped and conditional types (reading level)
- [ ] Types for third-party libraries (`@types/*`)
- [ ] Compile-time types vs runtime validation (why Zod exists)

### 🏁 Phase 1 milestone
**Portfolio site + a vanilla TypeScript app** (for example a personal budget tracker with ₱ formatting, `localStorage`, dark mode). No framework.

**Done when:**
- [ ] Both are deployed (GitHub Pages, Netlify, or Vercel)
- [ ] Lighthouse scores of 90 or more in every category
- [ ] Fully usable with a keyboard only
- [ ] README with screenshots, tech used, and "what I learned"
- [ ] 30+ meaningful commits

---

## Phase 2 · Months 4–6 · Front-end + enterprise language basics

### Module 2.1: Front-end tooling
- [ ] npm / pnpm, `package.json`, semantic versioning, lockfiles
- [ ] Vite: dev server, production build, env variables (`import.meta.env`)
- [ ] ESLint + Prettier, or Biome
- [ ] Chrome DevTools in depth: Elements, Network, Performance, Application, Lighthouse
- [ ] React DevTools: component tree, Profiler

### Module 2.2: React 19
- [ ] Thinking in components; JSX rules
- [ ] Props, `children`, composition over inheritance
- [ ] State with `useState`; state as a snapshot
- [ ] Rendering lists, `key`, conditional rendering
- [ ] Events; controlled vs uncontrolled inputs
- [ ] Lifting state up; a single source of truth
- [ ] `useEffect`, and read "You Might Not Need an Effect" on react.dev
- [ ] `useRef`, `useMemo`, `useCallback`, and how the React Compiler makes many of these unnecessary
- [ ] `useReducer` and Context
- [ ] Custom hooks
- [ ] Suspense, error boundaries, `lazy()`
- [ ] React 19 features: Actions, `useActionState`, `useOptimistic`, `useFormStatus`, `use`
- [ ] Server Components (concept now, in depth in Phase 4)

### Module 2.3: Routing
- [ ] Client-side routing concepts
- [ ] TanStack Router or React Router: nested routes, params, loaders, search params

### Module 2.4: Tailwind CSS v4 + shadcn/ui
- [ ] The utility-first mindset; Tailwind v4's CSS-first config (`@theme`)
- [ ] Responsive and state variants: `md:`, `hover:`, `focus-visible:`, `dark:`
- [ ] Design tokens: colour, spacing, and type scales
- [ ] `cn()` with `clsx` + `tailwind-merge`; variants with `cva`
- [ ] How shadcn/ui works (you own the component code) and the Radix primitives underneath
- [ ] Building forms, dialogs, data tables, and toasts with shadcn
- [ ] Charts with shadcn charts (built on Recharts)
- [ ] Icons with Lucide

### Module 2.5: Forms and validation
- [ ] React Hook Form: registering fields, field arrays, default values
- [ ] Zod: schemas, `z.infer`, custom error messages
- [ ] Accessible error display

### Module 2.6: Data fetching and state
- [ ] Server state vs client state (the key mental model)
- [ ] TanStack Query: queries, query keys, mutations, invalidation, optimistic updates, pagination, infinite scroll
- [ ] Zustand for client state; when plain Context is enough
- [ ] The URL as state (search params for filters and pagination)

### Module 2.7: Front-end testing
- [ ] The testing pyramid / testing trophy
- [ ] Vitest: tests, assertions, mocks, coverage
- [ ] React Testing Library: query by role, `user-event`
- [ ] Mocking APIs with MSW

### Module 2.8: Working with designs (Figma)
- [ ] Navigating files, frames, components, variants
- [ ] Dev Mode / inspect: spacing, colours, exporting assets
- [ ] Auto layout and how it maps to flexbox
- [ ] Making your own simple wireframe

### Module 2.9: Web performance
- [ ] Core Web Vitals: LCP, INP, CLS
- [ ] Code splitting, lazy loading, image optimisation
- [ ] Bundle analysis
- [ ] Test on throttled mobile data and a **cheap Android phone**. That's the reality for many Filipino users.

### Module 2.10: Enterprise language, part 1 (choose ONE)

**Java track**
- [ ] JDK (current LTS, 21 or 25), IntelliJ IDEA Community, Maven or Gradle
- [ ] Syntax, types, control flow
- [ ] OOP: classes, encapsulation, inheritance, polymorphism, interfaces, abstract classes
- [ ] Collections (`List`, `Map`, `Set`) and generics
- [ ] Exceptions: checked vs unchecked
- [ ] Lambdas, Streams, `Optional`
- [ ] Records, sealed classes, pattern matching
- [ ] JUnit 5 basics

**C# track**
- [ ] .NET SDK (current LTS), VS Code C# Dev Kit, Rider, or Visual Studio
- [ ] Syntax, types, nullable reference types
- [ ] OOP, interfaces, records
- [ ] Collections, generics, **LINQ**
- [ ] `async/await` in C#
- [ ] Exceptions
- [ ] xUnit basics

### 🏁 Phase 2 milestone
**A React app that solves a local problem** (barangay announcement board, school org membership tracker, commute helper), using a public or mock API. Plus **one console app** in Java or C# (for example an inventory CLI).

**Done when:**
- [ ] Deployed, with 20+ tests passing
- [ ] Lighthouse accessibility score of 100
- [ ] Works smoothly on a low-end Android phone
- [ ] README explains the architecture and decisions
- [ ] **You've started applying for internships / OJT**

---

## Phase 3 · Months 7–9 · Back-end, data, and delivery

### Module 3.1: Node.js
- [ ] What Node is; the event loop on the server; non-blocking I/O
- [ ] ES modules vs CommonJS (you'll see both)
- [ ] `fs`, `path`, streams, buffers (basics)
- [ ] Configuration with `.env`, validated with Zod at startup
- [ ] Error handling and keeping the process from crashing
- [ ] Running TypeScript on Node (`tsx`, Node's built-in type stripping)

### Module 3.2: HTTP APIs with Hono (and reading Express)
- [ ] Routing, middleware, the request/response lifecycle
- [ ] Validation middleware with Zod
- [ ] Centralised error handling with a consistent error format
- [ ] Structured logging (pino) and request IDs
- [ ] Express equivalents, so you can work in existing Express codebases
- [ ] File uploads: multipart, and presigned URLs to object storage
- [ ] Background jobs and queues (BullMQ), overview
- [ ] WebSockets / Server-Sent Events, basics

### Module 3.3: API design
- [ ] REST resources, HTTP verbs, correct status codes
- [ ] Pagination (offset vs cursor), filtering, sorting
- [ ] Idempotency and safe retries (critical for payments)
- [ ] API versioning
- [ ] OpenAPI specs and generated docs (Swagger UI or Scalar)
- [ ] tRPC (end-to-end types) and when to choose it
- [ ] GraphQL: concepts only **(optional)**
- [ ] API testing with Bruno or Postman; keep request collections in Git

### Module 3.4: PostgreSQL and SQL in depth
- [ ] Relational modelling, normalisation (1NF–3NF), when to denormalise
- [ ] ER diagrams
- [ ] DDL: tables, data types, constraints (PK, FK, UNIQUE, CHECK, NOT NULL)
- [ ] SELECT, WHERE, all JOIN types, GROUP BY, HAVING
- [ ] Subqueries, CTEs (`WITH`), window functions
- [ ] Indexes: B-tree, composite, partial; reading `EXPLAIN ANALYZE`
- [ ] Transactions, isolation levels, locking (basics)
- [ ] JSONB columns
- [ ] Full-text search basics
- [ ] Backup and restore with `pg_dump` / `pg_restore`
- [ ] Hosted Postgres: Neon or Supabase (free tiers)
- [ ] MySQL differences (very common in PH agencies); awareness of SQL Server and Oracle (banks, enterprise)

### Module 3.5: ORM with Drizzle (or Prisma)
- [ ] Schema definition, migrations, seed data
- [ ] Relations, queries, transactions
- [ ] Spotting and fixing N+1 queries
- [ ] When to drop down to raw SQL

### Module 3.6: Authentication and authorisation
- [ ] Password hashing (argon2 or bcrypt); never store plaintext
- [ ] Sessions and cookies (`HttpOnly`, `Secure`, `SameSite`)
- [ ] JWT: structure, pros and cons, refresh tokens
- [ ] OAuth 2.0 / OpenID Connect ("Sign in with Google")
- [ ] Authorisation: role-based access control (RBAC) and ownership checks
- [ ] MFA and passkeys (concepts)
- [ ] Build simple auth **by hand once** to learn it, then use Better Auth in real projects

### Module 3.7: Security (OWASP Top 10)
- [ ] Injection (SQL, command)
- [ ] Cross-site scripting (XSS), output encoding, Content Security Policy
- [ ] CSRF
- [ ] Broken access control (IDOR: changing `/orders/12` to `/orders/13`)
- [ ] Security misconfiguration; secrets management (`.env`, never in Git)
- [ ] Rate limiting and brute-force protection
- [ ] Vulnerable dependencies: `npm audit`, Dependabot
- [ ] **Data Privacy Act of 2012 (RA 10173)**: personal data, consent, breach notification (overview; PH interviewers ask about it)

### Module 3.8: Caching with Redis / Valkey
- [ ] Key–value basics and TTLs
- [ ] The cache-aside pattern and cache invalidation
- [ ] Rate limiting with Redis
- [ ] Storing sessions in Redis

### Module 3.9: Docker fundamentals
- [ ] Images vs containers; layers
- [ ] Writing a Dockerfile for a Node app; `.dockerignore`
- [ ] Multi-stage builds
- [ ] Volumes, networks, port mapping
- [ ] Docker Compose: app + Postgres + Redis with one command
- [ ] Pushing images to a registry (GitHub Container Registry)

### Module 3.10: CI with GitHub Actions
- [ ] Workflows, triggers, jobs, steps, runners
- [ ] Lint, type-check, and test on every pull request
- [ ] Dependency caching
- [ ] Secrets and environment variables
- [ ] Building and pushing a Docker image
- [ ] Branch protection and required status checks
- [ ] Dependabot or Renovate for dependency updates

### Module 3.11: Enterprise language, part 2: building an API

**Java: Spring Boot**
- [ ] Spring Initializr and project structure
- [ ] Dependency injection and beans
- [ ] REST controllers, DTOs, Bean Validation
- [ ] Spring Data JPA / Hibernate: entities, repositories, relationships
- [ ] Database migrations with Flyway or Liquibase
- [ ] Spring Security basics (JWT)
- [ ] Testing: JUnit, Mockito, `@SpringBootTest`, Testcontainers

**C#: ASP.NET Core**
- [ ] Web API with controllers and with minimal APIs
- [ ] Dependency injection and the middleware pipeline
- [ ] Entity Framework Core and migrations
- [ ] ASP.NET Core Identity / JWT authentication
- [ ] xUnit and integration tests

### 🏁 Phase 3 milestone
**A documented REST API** that will become the back end of your capstone (bookings, inventory, appointments), with auth, roles, PostgreSQL, Redis rate limiting, OpenAPI docs, Docker Compose, and CI. Plus **one module of it rebuilt** in Spring Boot or ASP.NET Core.

**Done when:**
- [ ] `docker compose up` starts everything
- [ ] Business logic has solid test coverage (aim for 70% or more)
- [ ] OpenAPI docs are live
- [ ] CI is green on every PR, and branch protection is on
- [ ] No secrets anywhere in the Git history
- [ ] You can explain the trade-offs between the Node and Java/C# versions

---

## Phase 4 · Months 10–12 · Full-stack capstone

### Module 4.1: Next.js (App Router)
- [ ] File-based routing, layouts, route groups, dynamic routes
- [ ] Server Components vs Client Components (`"use client"`)
- [ ] Fetching data in Server Components
- [ ] Server Actions with forms; revalidation
- [ ] The caching model (Cache Components / `use cache` in current versions), static vs dynamic rendering, streaming
- [ ] Route handlers (API routes) and middleware (called `proxy` in Next.js 16)
- [ ] Metadata and SEO, `next/image`, `next/font`
- [ ] Environment variables: server-only vs `NEXT_PUBLIC_`
- [ ] `loading.tsx`, `error.tsx`, `not-found.tsx`

### Module 4.2: Auth in a full-stack app
- [ ] Better Auth: email/password, Google OAuth, sessions
- [ ] Protecting pages, route handlers, and Server Actions
- [ ] Role-based UI **and** server-side checks (never trust the UI alone)
- [ ] Know the trade-offs of the alternatives: Clerk, Supabase Auth

### Module 4.3: Payments (PH-first)
- [ ] **PayMongo or Xendit** in test mode: checkout sessions / payment intents
- [ ] GCash, Maya, cards, QR Ph basics
- [ ] Webhooks: verifying signatures, idempotent handling
- [ ] Refunds, failed payments, reconciliation
- [ ] Stripe basics (for remote and international roles)
- [ ] Never store card data; PCI DSS awareness

### Module 4.4: Product essentials
- [ ] Transactional email (for example Resend) and templates
- [ ] SMS/OTP in PH: costs and providers (overview)
- [ ] Image and file uploads to object storage (S3, Cloudflare R2, Supabase Storage)
- [ ] Search, filtering, and pagination UI
- [ ] English/Filipino i18n basics **(optional)**
- [ ] Time zones (`Asia/Manila`), dates, currency

### Module 4.5: End-to-end testing
- [ ] Playwright: locators, fixtures, saved login state, traces
- [ ] Testing the critical flows: sign up → book → pay
- [ ] Running Playwright in CI
- [ ] Visual regression tests **(optional)**

### Module 4.6: App observability
- [ ] Structured logs
- [ ] Sentry: errors, source maps, releases, performance traces
- [ ] Uptime monitoring
- [ ] Product analytics basics (PostHog or Vercel Analytics)

### Module 4.7: Deployment
- [ ] Vercel: a preview deployment per PR, env variables, domains
- [ ] Render or Railway: deploying a Docker container + managed Postgres
- [ ] Custom domain, DNS records, HTTPS
- [ ] Running database migrations safely in production
- [ ] Rollbacks
- [ ] Dev, staging, and production environments

### Module 4.8: Working like a team
- [ ] Scrum: sprints, backlog, story points, standups, retrospectives
- [ ] Kanban
- [ ] **Jira** (the most common tool in PH companies) and Linear
- [ ] Writing user stories and acceptance criteria
- [ ] Good PR descriptions, giving and receiving code review
- [ ] Architecture Decision Records (ADRs)

### 🏁 Phase 4 milestone: Capstone #1
**A real product for real Filipino users.** Examples: booking + GCash payment for a local business, inventory/POS for a cooperative or sari-sari store, clinic appointments. If your school allows it, **make this your thesis/capstone too.**

**Done when:**
- [ ] Real people use it, and you have numbers (users, transactions, hours saved)
- [ ] Playwright end-to-end tests run in CI
- [ ] Sentry is set up and you've fixed at least one real production bug
- [ ] Custom domain, HTTPS, staging + production environments
- [ ] A 2-minute demo video
- [ ] The README reads like a case study: problem → solution → architecture → results → what's next
- [ ] You've chosen your **domain/niche** (fintech, health, education, logistics, AI products, …)

---

## Phase 5 · Months 13–15 · Differentiators: AI, cloud, system design

### Module 5.1: AI engineering
- [ ] How LLMs work at a practical level: tokens, context window, temperature
- [ ] Calling an LLM API (Claude, OpenAI, Gemini) from the server, with keys kept secret
- [ ] Prompting: system prompts, examples (few-shot), structured JSON output validated with Zod
- [ ] Streaming responses to the UI with the Vercel AI SDK
- [ ] Tool / function calling
- [ ] Embeddings and vector search with **pgvector**
- [ ] RAG: chunking, retrieval, reranking, citing sources
- [ ] Evaluations: test sets, quality scoring, regression tests for prompts
- [ ] Cost, latency, rate limits, response caching
- [ ] Safety: prompt injection, PII handling, Data Privacy Act implications
- [ ] **MCP (Model Context Protocol)**: what it is; build a simple MCP server
- [ ] Agents: loops, guardrails, and when **not** to use one
- [ ] Taglish / Filipino-language considerations

### Module 5.2: Python essentials
- [ ] Syntax, data structures, functions, modules
- [ ] Virtual environments, `uv` / `pip`
- [ ] Working with files, JSON, CSV
- [ ] Calling APIs with `httpx` / `requests`
- [ ] Automation scripts (you'll use this heavily in DevOps)
- [ ] FastAPI basics **(optional)**
- [ ] pandas basics **(optional)**

### Module 5.3: Cloud fundamentals (choose AWS or Azure)
- [ ] IaaS / PaaS / SaaS, regions, availability zones, the shared responsibility model
- [ ] IAM: users, roles, policies, least privilege
- [ ] Compute: EC2 / Virtual Machines, Lambda / Functions, containers (ECS / App Service)
- [ ] Storage: S3 / Blob Storage
- [ ] Managed databases: RDS / Azure SQL / Azure Database for PostgreSQL
- [ ] Networking intro: VPC / VNet, subnets, security groups
- [ ] Monitoring: CloudWatch / Azure Monitor
- [ ] **Billing alerts on day 1**; a forgotten resource can cost you thousands of pesos
- [ ] Deploy part of your capstone to the cloud
- [ ] Certification: AWS Cloud Practitioner **or** AZ-900

### Module 5.4: System design (junior level)
- [ ] Vertical vs horizontal scaling
- [ ] Load balancers and stateless services
- [ ] Caching layers and CDNs
- [ ] Database replication, read replicas, sharding (concepts)
- [ ] Queues and async processing
- [ ] Rate limiting
- [ ] Monolith vs microservices, and why to start with a monolith
- [ ] CAP theorem (concepts)
- [ ] Practise designing: a URL shortener, a chat app, a simplified e-wallet, a simplified ride-hailing dispatch

### Module 5.5: Angular crash course (only if targeting outsourcing firms or banks)
- [ ] Components, templates, signals
- [ ] Services and dependency injection
- [ ] Routing and reactive forms
- [ ] `HttpClient` and RxJS basics

### Module 5.6: Open source and community
- [ ] Find "good first issue" labels in tools you already use
- [ ] Start with docs fixes, bug reproductions, small fixes
- [ ] Goal: 3–5 merged PRs
- [ ] Attend meetups: DEVCON Philippines, GDG (Manila/Cebu/Davao), AWS User Group PH, ReactJS Philippines, PythonPH
- [ ] Join at least one hackathon

### 🏁 Phase 5 milestone: Capstone #2
**An AI-powered app for a PH niche**, partly deployed on AWS or Azure. Examples: a Taglish customer-support assistant for small businesses using RAG over their FAQs; a helper for barangay/LGU forms; a study assistant for board exam reviewees (LET, nursing, CPA).

**Done when:**
- [ ] It has an evaluation test set with measured quality
- [ ] You know the cost per request and have limits in place
- [ ] You tested it against prompt injection
- [ ] Part of it runs on AWS or Azure, with a budget alert
- [ ] Cloud fundamentals certification passed

---

## Phase 6 · Months 16–18 · Job readiness

### Module 6.1: Portfolio polish
- [ ] Two flagship projects, each with: live demo, demo video, architecture diagram, decisions and trade-offs, results with numbers
- [ ] Portfolio site updated, fast, and accessible
- [ ] Pin your best 4–6 GitHub repos; archive or label tutorial projects

### Module 6.2: Resume and LinkedIn
- [ ] Follow Part 4 (resume, LinkedIn, GitHub)

### Module 6.3: Interview preparation
- [ ] DSA patterns: arrays/strings, hash maps, two pointers, sliding window, stacks/queues, linked lists, trees, BFS/DFS, binary search, sorting, heaps, intro dynamic programming
- [ ] Work through **NeetCode 150** (or at least Blind 75)
- [ ] Timed practice on HackerRank and Codility (formats used by many PH companies)
- [ ] SQL tests (joins, group by, window functions)
- [ ] A 2-minute and a 10-minute walkthrough of each flagship project
- [ ] 6 behavioural stories using STAR (Situation, Task, Action, Result)
- [ ] Junior system design practice
- [ ] Take-home assignment practice (scope it, test it, document it)
- [ ] At least 5 mock interviews (friends, mentors, community, AI interviewer)

### Module 6.4: Applying
- [ ] Follow the application plan in Part 4.8

---

## Ongoing tracks (all 18 months)

### DSA + problem solving (30 minutes a day)
| Months | Focus |
|---|---|
| 1–3 | Big-O, arrays, strings, hash maps, recursion |
| 4–6 | Two pointers, sliding window, stacks, queues, sorting |
| 7–9 | Linked lists, binary search, trees, BFS/DFS |
| 10–12 | Heaps, graphs, backtracking |
| 13–15 | Intro dynamic programming, mixed review |
| 16–18 | Timed mock tests, company-style problems |

### SQL (once a week)
- [ ] One set of exercises on pgexercises.com, SQLBolt, or HackerRank SQL

### English communication (weekly)
- [ ] One short technical write-up per week (learning log → blog post once a month)
- [ ] Explain a concept out loud and record yourself once a week
- [ ] Practise writing async status updates: *what I did, what's next, what's blocking me*

---

# Part 2: The DevOps path (after the 18 months)

## 2.1 The honest truth about DevOps in the Philippines

- **DevOps is rarely a true entry-level job.** Most DevOps, cloud, and SRE engineers got there from (a) software development, (b) sysadmin, network, or IT support roles, or (c) cloud support roles.
- Your 18-month developer foundation is an **excellent** base. You'll understand what you're deploying, which many ops-only people don't.
- **Realistic timeline:** 1–2 years working as a developer while deliberately taking on DevOps tasks, then moving into a DevOps/Cloud role. Mid-level and remote roles typically come 3+ years in.
- **Job titles to search:** DevOps Engineer, Cloud Engineer, Site Reliability Engineer (SRE), Platform Engineer, Infrastructure Engineer, Cloud Operations Engineer, DevSecOps Engineer, Build & Release Engineer.
- **Who hires in PH:** cloud and infrastructure practices of outsourcing and consulting firms, AWS and Microsoft partner consultancies, banks and fintechs, telcos, e-commerce, and offshore/remote teams for foreign companies. DevOps is one of the better-paid remote paths for Filipinos once you have experience.

## 2.2 The bridge strategy (while you're working as a developer)

- [ ] Volunteer for CI/CD pipeline work, Dockerfiles, and deployments
- [ ] Become the person who owns your team's pipeline (GitHub Actions, Jenkins, or Azure DevOps)
- [ ] Write runbooks and fix flaky builds; nobody else wants to, and people notice
- [ ] Join the on-call rotation, or shadow it
- [ ] Ask to pair with the infra/DevOps team on tickets
- [ ] Run a homelab at home (see 2.5)
- [ ] **Internal transfer is usually the easiest route.** Tell your manager about your goal in your first 6 months.

## 2.3 DevOps curriculum

### Stage D1: Linux administration
- [ ] The filesystem hierarchy (`/etc`, `/var`, `/opt`, `/proc`, …)
- [ ] Users, groups, permissions in depth (umask, setuid, ACLs)
- [ ] Package managers: `apt` and `dnf` (the RHEL family is big in PH enterprise)
- [ ] systemd: services, unit files, `journalctl`, timers
- [ ] Processes, signals, resource limits
- [ ] Disks: partitions, mounting, LVM, `df`, `du`
- [ ] Logs: `/var/log`, logrotate
- [ ] Scheduling: cron and systemd timers
- [ ] SSH hardening: keys only, no root login, fail2ban
- [ ] Firewalls: ufw, firewalld, nftables/iptables basics
- [ ] Troubleshooting: `top`, `vmstat`, `iostat`, `free`, `ss`, `lsof`, `strace`
- [ ] SELinux basics
- [ ] Advanced Bash: functions, arrays, `set -euo pipefail`, `trap`, `getopts`, idempotent scripts
- [ ] Text processing: `awk`, `sed`, `jq`, `cut`, `sort`, `uniq`, `xargs`
- [ ] **Practice:** finish OverTheWire Bandit; do the Linux Upskill Challenge; set up a server from scratch on a VM or cloud free tier
- [ ] Certification option: **RHCSA** or **LFCS**

### Stage D2: Networking
- [ ] OSI and TCP/IP models
- [ ] IP addressing, **subnetting and CIDR** (be able to do it on paper)
- [ ] Routing, NAT, gateways
- [ ] DNS in depth: resolvers, authoritative servers, propagation, `dig`
- [ ] TCP handshake, ports, sockets
- [ ] TLS in depth: certificate chains, Let's Encrypt, mTLS
- [ ] Load balancing: L4 vs L7, health checks
- [ ] Reverse proxies: Nginx, Caddy, Traefik
- [ ] Firewalls, security groups, network ACLs
- [ ] VPNs, bastion hosts, private networking, WireGuard / Tailscale
- [ ] CDNs and the edge (Cloudflare)
- [ ] Troubleshooting: `ping`, `traceroute` / `mtr`, `curl -v`, `tcpdump`, `nc`
- [ ] Certification option **(optional)**: CompTIA Network+, or CCNA if you already did Cisco courses in school

### Stage D3: Scripting and programming for automation
- [ ] Python for ops: `subprocess`, `pathlib`, cloud SDKs (`boto3` / Azure SDK), CLI tools with `typer`
- [ ] Go basics: most cloud-native tools are written in Go; build a small CLI
- [ ] YAML in depth (and its traps), JSON, HCL basics
- [ ] Task runners: Make, Taskfile, or `just`

### Stage D4: Containers in depth
- [ ] How containers really work: namespaces, cgroups, OCI images
- [ ] Image optimisation: small and distroless base images, multi-stage builds, layer caching
- [ ] Container security: non-root users, read-only filesystems, scanning with Trivy or Grype
- [ ] Registries: GHCR, ECR, ACR, Docker Hub; tagging strategy (never just `latest`)
- [ ] Podman (common on RHEL)
- [ ] Docker networking and storage in depth
- [ ] Healthchecks, graceful shutdown, signals and PID 1

### Stage D5: CI/CD in depth
- [ ] Continuous integration vs continuous delivery vs continuous deployment
- [ ] GitHub Actions advanced: reusable workflows, composite actions, matrix builds, environments with approvals, **OIDC to the cloud (no long-lived keys)**, self-hosted runners
- [ ] GitLab CI: pipelines, stages, runners
- [ ] **Jenkins** (still very common in PH banks and enterprises): Jenkinsfile, agents, plugins
- [ ] **Azure DevOps Pipelines** (common in Microsoft-focused outsourcing firms)
- [ ] Artifact management, semantic versioning, automated changelogs
- [ ] Deployment strategies: rolling, blue/green, canary, feature flags
- [ ] Database migrations inside pipelines
- [ ] Monorepo CI basics (Turborepo / Nx)
- [ ] Pipeline security: pin action versions, least-privilege tokens, secret scanning

### Stage D6: Cloud in depth (AWS first, Azure second)

**AWS**
- [ ] IAM in depth: policies, roles, trust relationships, permission boundaries, IAM Identity Center, Organizations
- [ ] VPC design: public/private subnets, NAT gateways, route tables, VPC endpoints, peering, Transit Gateway
- [ ] EC2, Auto Scaling groups, launch templates, load balancers (ALB / NLB)
- [ ] Containers: ECS / Fargate, ECR, EKS
- [ ] Serverless: Lambda, API Gateway, EventBridge, SQS, SNS, Step Functions
- [ ] Storage: S3 (bucket policies, lifecycle rules, versioning), EBS, EFS
- [ ] Databases: RDS / Aurora, DynamoDB, ElastiCache
- [ ] DNS and edge: Route 53, CloudFront, ACM, WAF
- [ ] Observability: CloudWatch logs/metrics/alarms, X-Ray, CloudTrail
- [ ] Secrets and keys: Secrets Manager, Parameter Store, KMS
- [ ] The Well-Architected Framework (six pillars)
- [ ] Cost: Cost Explorer, budgets, Savings Plans, Spot instances, rightsizing
- [ ] Disaster recovery: backups, RTO/RPO, multi-AZ, multi-region

**Azure**
- [ ] Entra ID, RBAC, subscriptions, management groups
- [ ] VNets, NSGs, App Service, AKS, Functions, Azure SQL, Storage, Key Vault, Azure Monitor
- [ ] Make a table that maps each AWS service to its Azure equivalent

**GCP:** awareness only, unless your employer uses it.

### Stage D7: Infrastructure as Code (IaC)
- [ ] Why IaC; declarative vs imperative; configuration drift
- [ ] Terraform / OpenTofu: providers, resources, variables, outputs, data sources
- [ ] State: remote backends with locking; state commands; never edit state by hand
- [ ] Writing and versioning reusable modules
- [ ] Environments: workspaces vs directory-per-environment
- [ ] `plan` in CI, `apply` only after approval
- [ ] Testing and scanning IaC: `terraform validate`, `tflint`, Checkov / Trivy, Terratest (overview)
- [ ] **Ansible**: inventories, playbooks, roles, idempotency, Ansible Vault
- [ ] Packer for machine images (overview)
- [ ] Alternatives, for awareness: Pulumi, AWS CDK, Bicep (Azure)
- [ ] Certification: **HashiCorp Terraform Associate**

### Stage D8: Kubernetes
- [ ] Why Kubernetes exists, and when it's overkill
- [ ] Architecture: API server, etcd, scheduler, controller manager; kubelet, kube-proxy, container runtime
- [ ] Local clusters: kind, k3d/k3s, minikube
- [ ] `kubectl` fluency (you'll be timed on it in CKA/CKAD)
- [ ] Workloads: Pods, ReplicaSets, Deployments, StatefulSets, DaemonSets, Jobs, CronJobs
- [ ] Networking: Services (ClusterIP, NodePort, LoadBalancer), Ingress, Gateway API
- [ ] ConfigMaps and Secrets
- [ ] Liveness, readiness, and startup probes
- [ ] Resource requests and limits, QoS classes
- [ ] Autoscaling: HPA, VPA, Cluster Autoscaler / Karpenter
- [ ] Storage: PersistentVolumes, PVCs, StorageClasses
- [ ] Security: RBAC, ServiceAccounts, namespaces, NetworkPolicies
- [ ] Packaging: Helm (using and writing charts), Kustomize
- [ ] Managed Kubernetes: EKS / AKS
- [ ] Troubleshooting: `CrashLoopBackOff`, `ImagePullBackOff`, Pending pods; `describe`, `logs`, `events`, `exec`
- [ ] Operators and CRDs (concepts)
- [ ] Service mesh, Istio / Linkerd (awareness)
- [ ] **Practice:** do *Kubernetes the Hard Way* once
- [ ] Certifications: (KCNA) → **CKAD** → **CKA** → **CKS**

### Stage D9: GitOps and release engineering
- [ ] GitOps principles: Git as the source of truth, pull-based deployment
- [ ] **Argo CD**: Applications, sync policies, app-of-apps, ApplicationSets
- [ ] Flux (awareness)
- [ ] Progressive delivery: Argo Rollouts, automated canary analysis
- [ ] Promoting releases: dev → staging → production
- [ ] Secrets in GitOps: Sealed Secrets, External Secrets Operator, SOPS

### Stage D10: Observability and SRE
- [ ] Metrics, logs, traces (and profiles)
- [ ] Prometheus: metric types, PromQL, exporters, alerting rules, Alertmanager
- [ ] Grafana dashboards
- [ ] Logs: Loki, or ELK / OpenSearch
- [ ] Tracing: OpenTelemetry instrumentation, Tempo / Jaeger
- [ ] Commercial tools common in enterprise: Datadog, New Relic, Dynatrace
- [ ] **SLIs, SLOs, error budgets**
- [ ] Alerting philosophy: alert on user-facing symptoms, avoid alert fatigue
- [ ] On-call, incident response, severity levels, the incident commander role
- [ ] Blameless postmortems
- [ ] Runbooks
- [ ] Capacity planning and load testing (k6)
- [ ] Chaos engineering basics
- [ ] **Read:** the Google SRE book (free online)

### Stage D11: DevSecOps
- [ ] The "shift-left" mindset
- [ ] Secrets management: HashiCorp Vault, cloud secret managers
- [ ] Code scanning: SAST (CodeQL, Semgrep), dependency scanning (Dependabot, Snyk), DAST (OWASP ZAP)
- [ ] Container and IaC scanning (Trivy, Checkov)
- [ ] Software supply chain: SBOMs (Syft), signing (cosign / Sigstore), SLSA levels
- [ ] Policy as code: OPA / Gatekeeper, Kyverno
- [ ] Kubernetes security: Pod Security Standards, runtime security (Falco)
- [ ] Cloud security posture: GuardDuty, Security Hub, Microsoft Defender for Cloud
- [ ] PH and industry compliance: the Data Privacy Act, **BSP IT risk management circulars** (for banks and e-money issuers), PCI DSS (payments), ISO 27001 awareness

### Stage D12: Platform engineering, FinOps, and AI in ops
- [ ] Platform engineering: internal developer platforms, "golden paths", Backstage
- [ ] **DORA metrics**: deployment frequency, lead time for changes, change failure rate, time to restore
- [ ] FinOps: tagging, cost allocation, showback, rightsizing, OpenCost / Kubecost
- [ ] AI in ops: using AI agents and MCP servers for infrastructure **with guardrails** (read-only by default, never unrestricted production access), LLM-assisted incident triage
- [ ] Running AI workloads: GPUs on Kubernetes, model serving basics (awareness)

## 2.4 DevOps timeline (after the 18-month curriculum)

| Period | Study focus | Where you are at work |
|---|---|---|
| Year 1, first half | D1 Linux, D2 networking, D3 scripting | Junior developer; you own the team's CI pipeline |
| Year 1, second half | D4 containers, D5 CI/CD, D6 cloud → **AWS Solutions Architect Associate** or **AZ-104** | Developer with DevOps responsibilities |
| Year 2, first half | D7 Terraform → **Terraform Associate**; D8 Kubernetes → **CKA** | Apply for an internal transfer / junior DevOps / cloud engineer role |
| Year 2, second half | D9 GitOps, D10 observability, D11 DevSecOps | DevOps / cloud engineer |
| Year 3+ | D12, and specialise (SRE, platform, security) → **AWS DevOps Pro** / **AZ-400**, **CKS** | Mid-level; remote roles become realistic |

## 2.5 DevOps portfolio projects

1. **The Cloud Resume Challenge** (AWS or Azure version). Well known to recruiters, and it covers DNS, CDN, serverless, a database, IaC, and CI/CD in one project.
2. **A homelab:** an old laptop or mini PC running Proxmox or k3s. Self-host a few services, monitor them with Prometheus + Grafana, and access them remotely through Tailscale. Write up every outage.
3. **A full platform for your capstone app:** Terraform provisions the network + Kubernetes (EKS/AKS, or a cheaper k3s VM) + a managed database. GitHub Actions builds, scans, and signs images; Argo CD deploys them; Prometheus, Grafana, and Loki observe them. Add an SLO dashboard, runbooks, and a mock postmortem.
4. **Reusable Terraform modules** published on GitHub.
5. **A Helm chart** for your own app.
6. **Write-ups**, such as "How I cut my cloud bill by 60%" or "Postmortem: my homelab DNS outage".

> ⚠️ **Cost warning:** set budget alerts before you create anything. Run `terraform destroy` when you finish a session. Prefer free tiers, kind/k3s locally, and short-lived clusters. Managed Kubernetes and NAT gateways cost money every hour.

---

# Part 3: Certifications

## 3.1 How to think about certifications in the Philippines

- **They open doors here more than in many countries.** Outsourcing and consulting firms that are AWS or Microsoft partners need certified staff to keep their partner tier, so they value certs and **often pay for them.** Ask about cert sponsorship in interviews.
- **A cert never replaces a project.** Pair every cert with a project that uses what it covers, and link both on your resume.
- **Don't collect foundational certs.** Get one foundational cert, then move to associate level.
- **Ways to save money:**
  - Free or discounted vouchers at AWS and Microsoft events, community days, and online challenges
  - Student programmes (AWS Educate, Microsoft Learn Student Hub, GitHub Student Pack)
  - The Linux Foundation runs big sales (often around Cyber Monday) for CKA, CKAD, CKS, and LFCS
  - AWS usually gives a 50% discount voucher for your next exam after you pass one
  - Employer sponsorship (the best option)

## 3.2 Certification table

Prices are approximate USD list prices; some vendors have regional pricing. Verify before booking.

### During the developer curriculum
| Certification | When | Approx. cost | Valid for | Priority |
|---|---|---|---|---|
| AWS Certified Cloud Practitioner | Phase 5 | $100 | 3 years | ⭐ High (choose AWS **or** Azure) |
| Microsoft Azure Fundamentals (AZ-900) | Phase 5 | ~$99 (often lower regionally) | No expiry | ⭐ High for Microsoft-focused employers |
| AWS Certified AI Practitioner | Phase 5 | $100 | 3 years | Optional |
| AWS Certified Developer – Associate | After Phase 5 / first job | $150 | 3 years | Medium |
| Azure Developer Associate (AZ-204) | First job | ~$165 | 1 year (free renewal) | Medium, check it's still offered |
| Oracle Java SE Developer (OCP) | Java track, optional | ~$245 | — | Low–medium |
| GitHub Foundations / GitHub Actions | Anytime | ~$99 | 2–3 years | Low–medium |

### DevOps path
| Certification | Stage | Approx. cost | Valid for | Priority |
|---|---|---|---|---|
| Red Hat RHCSA | D1 | ~$500 (varies by country) | 3 years | Medium–high in RHEL shops |
| Linux Foundation LFCS | D1 | ~$445 | 2 years | Medium (alternative to RHCSA) |
| **AWS Solutions Architect – Associate** | D6 | $150 | 3 years | ⭐ Very high (most requested) |
| AWS CloudOps Engineer – Associate (formerly SysOps Administrator) | D6 | $150 | 3 years | Medium |
| **Azure Administrator (AZ-104)** | D6 | ~$165 | 1 year (free renewal) | ⭐ Very high for Microsoft shops |
| **HashiCorp Terraform Associate** | D7 | ~$70 | 2 years | ⭐ High |
| KCNA | D8 | ~$250 | 2 years | Low (skip if going straight to CKA) |
| CKAD | D8 | ~$445 | 2 years | Medium |
| **CKA** | D8 | ~$445 | 2 years | ⭐ High |
| CKS (requires an active CKA) | D11 | ~$445 | 2 years | Medium–high later |
| **AWS DevOps Engineer – Professional** | Year 3+ | $300 | 3 years | ⭐ High |
| **Azure DevOps Engineer Expert (AZ-400)** | Year 3+ | ~$165 | 1 year (free renewal) | ⭐ High for Microsoft shops |
| CompTIA Security+ | D11 | ~$400+ | 3 years | Medium for DevSecOps |
| Google Associate Cloud Engineer | If your employer uses GCP | ~$125 | 3 years | Situational |

**Skip or treat as low value:** generic "front-end developer" certificates from course platforms. They're fine for structure, but employers rarely weigh them.

## 3.3 Recommended order

**AWS-leaning:**
Cloud Practitioner → Solutions Architect Associate → Terraform Associate → CKA → AWS DevOps Pro → CKS

**Azure-leaning:**
AZ-900 → AZ-104 → Terraform Associate → CKA → AZ-400 → CKS

**Rule of thumb:** no more than one cert every 3–4 months, and each one tied to a project.

---

# Part 4: Becoming appealing to employers

## 4.1 What each type of PH employer screens for

| Employer type | What they look for |
|---|---|
| Outsourcing / consulting | Exam scores (aptitude, coding, SQL), communication, trainability, Java/.NET, certifications, openness to shifting schedules and client assignments |
| Local product / fintech | DSA, strong fundamentals, real projects, ownership, culture fit |
| Remote / foreign companies | Portfolio, **written English**, async communication, self-management, time-zone overlap, proof that you ship |

## 4.2 GitHub profile
- [ ] A profile README: who you are, what you build, your stack, links
- [ ] 4–6 pinned repos, each README with:
  - The problem it solves, and for whom
  - Live demo link + screenshots or a GIF
  - Tech stack **and why you chose it**
  - Architecture diagram
  - How to run it locally (one command, ideally `docker compose up`)
  - How it's tested
  - What you'd improve next
- [ ] Consistent real activity (don't fake green squares; reviewers can tell)
- [ ] Archive or clearly label tutorial-following projects

## 4.3 Portfolio site
- [ ] Fast, accessible, mobile-friendly (it *is* a work sample)
- [ ] 2–3 case studies, not 15 thumbnails
- [ ] Clear contact info and a downloadable resume
- [ ] Your own domain (cheap, and looks professional)

## 4.4 Resume
- [ ] **One page**, ATS-friendly: simple layout, no skill bars, no multi-column graphics
- [ ] **Local PH applications:** a photo is still common and sometimes expected. **Foreign/remote applications:** leave the photo off, along with age, religion, and civil status.
- [ ] Order: header (name, city, email, phone, GitHub, LinkedIn, portfolio) → summary (2 lines) → skills → projects → experience/OJT → education → certifications → awards/communities
- [ ] Bullet formula: **action verb + what you built + measurable result**
  - ❌ "Made a booking website using React and Node"
  - ✅ "Built a booking and GCash payment system for a local salon, used by 120 customers in 3 months, cutting no-shows by 30%"
- [ ] Group skills by category; list only what you can defend in an interview
- [ ] Tailor it to each job: mirror the keywords from the job description
- [ ] Export as PDF; name the file `Firstname-Lastname-Resume.pdf`

## 4.5 LinkedIn
- [ ] Headline formula: *Role + stack + niche*, e.g. "Full-Stack Developer · TypeScript, React, Node, AWS · Building fintech tools for PH SMEs"
- [ ] An About section that tells your story in 4–6 lines
- [ ] Featured section: your two flagship projects and your demo videos
- [ ] "Open to work" (visible to recruiters only, if you prefer)
- [ ] Post occasionally: project launches, what you learned, event takeaways
- [ ] Connect with PH tech recruiters, alumni from your school, and speakers you meet at events

## 4.6 Networking in the Philippines
- [ ] Communities: DEVCON Philippines, GDG chapters, AWS User Group Philippines, Azure/Microsoft communities, ReactJS Philippines, PythonPH, Kubernetes/CNCF community groups
- [ ] Go regularly, not once. People refer people they recognise.
- [ ] **Volunteer** at events; it's the easiest way to meet organisers and speakers
- [ ] Hackathons: school hackathons, community hackathons, NASA Space Apps Challenge (Philippine sites)
- [ ] After meeting someone: connect on LinkedIn the same day with a short personal note
- [ ] Ask for advice, not jobs. Referrals follow naturally.
- [ ] Give a short talk at a meetup by month 15 (lightning talks count); it's a big differentiator

## 4.7 OJT / internship strategy
- [ ] Choose an OJT company in the path you want (outsourcing, product, or startup), not just the nearest one
- [ ] Treat it as a 3-month job interview: be early, ask good questions, write things down
- [ ] Ask for real tickets, a code review buddy, and a chance to present your work
- [ ] Before it ends, ask directly about return offers or referrals
- [ ] Get a LinkedIn recommendation from your supervisor

## 4.8 The application plan
- [ ] Start internship applications around month 6; full-time applications around month 15–16
- [ ] Track every application in a spreadsheet: company, role, date, contact, status, follow-up date
- [ ] Apply on all three paths at once:
  - **Local:** JobStreet, LinkedIn, Kalibrr, company career pages (outsourcing firms often hire graduate batches around graduation season)
  - **Product/fintech:** company career pages, referrals from meetups
  - **Remote (stretch):** LinkedIn, offshore staffing firms, remote job boards
- [ ] Volume target: 10–20 tailored applications a week during active job hunting
- [ ] Follow up once after 7–10 days

## 4.9 The interview playbook
- [ ] **Before:** research the company and product, re-read the job description, prepare 3 questions to ask
- [ ] **Online exam:** practise the format beforehand (HackerRank / Codility, aptitude tests, SQL)
- [ ] **Technical interview:** think out loud, clarify the problem first, start simple, then optimise, test your own code
- [ ] **Project deep dive:** know every decision, trade-off, and bug story in your flagship projects
- [ ] **Behavioural:** 6 STAR stories (a conflict, a failure, a tight deadline, learning fast, helping a teammate, taking ownership)
- [ ] **After:** a short thank-you email within 24 hours

## 4.10 Offers and contracts (PH specifics)
- [ ] **Training bonds** are common at outsourcing firms. Read the amount and the duration before signing, and ask how it's computed if you leave early.
- [ ] **Probationary period:** up to 6 months under the Labor Code, then regularisation
- [ ] Compare the whole package, not just the base salary: **13th-month pay** (mandatory), HMO and how many dependents it covers, allowances, **night differential** (at least 10% for work between 10 PM and 6 AM), WFH/hybrid setup, training budget, cert sponsorship
- [ ] **Negotiating:** research ranges (JobStreet salary insights, community salary surveys, peers), give a range, and stay polite. Asking is normal and rarely costs you an offer.
- [ ] **Remote work for foreign companies:**
  - Know whether you're a contractor or an employee through an Employer of Record (EOR)
  - As a contractor you handle your own taxes: **register with the BIR** (many self-employed people with gross income under ₱3M qualify for the 8% income tax option; ask an accountant), and pay **SSS, PhilHealth, and Pag-IBIG** voluntarily
  - Receiving money: Wise, Payoneer, or your bank; compare fees
- [ ] 🚩 **Red flags:** no written contract; "pay to apply" or paid "training" fees; weeks of unpaid "trial" work; anyone asking for your bank or e-wallet login; very high pay for no experience via Telegram/Facebook (common job scams)

## 4.11 Soft skills that get you hired, kept, and promoted
- [ ] **Ask questions early.** Being stuck silently for a day is worse than asking a "basic" question after 30 minutes of trying.
- [ ] **Over-communicate in remote work:** post what you're doing, what's next, and what's blocking you, without being asked
- [ ] **Say "I don't know yet, I'll find out by …"** instead of guessing
- [ ] Give estimates, and update them early when they change
- [ ] Write things down: decisions, setup steps, gotchas. Documentation makes you visible.
- [ ] Be reliable: do what you said, when you said
- [ ] Take ownership of outcomes, not just tasks

## 4.12 Personal brand (light effort, big payoff)
- [ ] A blog (personal site, Hashnode, or dev.to): one post a month from your learning log
- [ ] A short lightning talk at a meetup
- [ ] Short demo videos of your projects (LinkedIn, YouTube)
- [ ] Be helpful in communities: answer questions you've recently figured out yourself

---

# Part 5: How to actually finish all of this

## 5.1 Weekly schedule templates

**During school (~20 hours/week)**
| Day | Time | Focus |
|---|---|---|
| Mon–Fri | 30 min | DSA/SQL warm-up |
| Mon–Fri | 1.5–2 hrs | Lesson + immediately apply it to the project |
| Saturday | 4–5 hrs | Deep project work |
| Sunday | 1 hr | Weekly review + plan next week, then **rest** |

**During breaks (~35 hours/week)**
| Block | Time | Focus |
|---|---|---|
| Morning | 30 min | DSA/SQL |
| Morning | 2 hrs | Learn (docs first, then videos) |
| Afternoon | 3 hrs | Build |
| End of day | 15 min | Commit, push, learning log |

## 5.2 Rules that keep you moving
- **80/20:** spend 80% of your time building, 20% consuming tutorials
- **Escaping tutorial hell:** after any tutorial, rebuild it without the tutorial, then add a feature it didn't have
- **The 30-minute rule:** stuck for 30 minutes → rubber-duck it, then ask (AI, community, mentor), showing what you've tried
- **Docs first:** official docs (react.dev, MDN, PostgreSQL docs) beat random videos
- **Spaced repetition:** 10 minutes of Anki a day keeps commands and concepts fresh
- **One project, many layers:** keep extending your flagship project instead of starting new ones

## 5.3 When you fall behind (you will; everyone does)
1. Cut **(optional)** items first
2. Shorten module depth, not projects
3. Never cut: the flagship projects, DSA practice, Git, SQL, testing
4. Push the timeline by a month rather than skipping fundamentals

## 5.4 Protecting your health
- [ ] One full rest day a week
- [ ] Sleep 7+ hours; tired learning doesn't stick
- [ ] Move your body daily (walk, sports, gym)
- [ ] Stop comparing yourself with highlight reels on social media; compare with *you* from 3 months ago
- [ ] If you're burning out, take a week off. The plan survives a week.

## 5.5 Money-smart learning
- [ ] Use free resources first (Appendix A)
- [ ] Wait for sales on paid courses (Udemy courses regularly drop to a few hundred pesos)
- [ ] Budget for 1–2 certs a year, and prefer employer sponsorship
- [ ] Never leave cloud resources running; set budget alerts on every cloud account

---

# Appendix A: Resources

## Free (start here)
| Topic | Resource |
|---|---|
| Full roadmap structure | roadmap.sh (Frontend, Backend, DevOps roadmaps) |
| Full-stack course | **Full Stack Open** (University of Helsinki): React, Node, testing, TypeScript, CI/CD, containers, PostgreSQL |
| Web fundamentals | The Odin Project, MDN Web Docs, web.dev |
| JavaScript | javascript.info |
| TypeScript | TypeScript Handbook, Total TypeScript free tutorials |
| React | react.dev (the official docs and tutorials) |
| Command line | MIT *The Missing Semester* |
| Git | Learn Git Branching, Pro Git book |
| SQL | SQLBolt, pgexercises.com, *Use The Index, Luke* |
| DSA | NeetCode (roadmap + videos), LeetCode, HackerRank |
| Java | dev.java, Spring Academy, official Spring guides |
| C# / .NET | Microsoft Learn |
| Python | Official Python tutorial, Exercism |
| Go | A Tour of Go, Go by Example |
| AI engineering | Official docs and cookbooks from LLM providers, Vercel AI SDK docs |
| Linux | Linux Upskill Challenge, OverTheWire Bandit |
| Cloud | AWS Skill Builder (free tier), Microsoft Learn, AWS Educate |
| Kubernetes | Kubernetes docs and tutorials, *Kubernetes the Hard Way* |
| DevOps project | The Cloud Resume Challenge |
| SRE | Google SRE books (free at sre.google) |
| YouTube | freeCodeCamp, TechWorld with Nana, Fireship (quick overviews) |
| Offline docs | DevDocs.io |

## Paid (worth it, buy on sale)
| Topic | Resource |
|---|---|
| CSS | Josh W. Comeau, *CSS for JavaScript Developers* |
| AWS certs | Adrian Cantrill's courses; Stephane Maarek's Udemy courses; Tutorials Dojo practice exams |
| Azure certs | John Savill (free YouTube) + Udemy practice exams |
| Kubernetes / DevOps | KodeKloud (hands-on labs; CKA/CKAD prep) |
| Terraform | Udemy courses + HashiCorp's free tutorials |

## Books
- *The Pragmatic Programmer*: habits of good developers
- *Designing Data-Intensive Applications*: the database and distributed systems classic (read in years 2–3)
- *System Design Interview* (Alex Xu): interview-focused system design
- *The Phoenix Project* (a novel) → *The DevOps Handbook* → *Accelerate*: the DevOps trilogy
- *Site Reliability Engineering* (Google, free online)

---

# Appendix B: Project idea bank (PH-flavoured)

**Front-end / Phase 1–2**
- Personal budget tracker with ₱ formatting and charts
- Barangay or school org announcement board
- Commute helper (routes, fare estimate, offline-friendly)
- Typhoon / weather preparedness checklist app (PAGASA-style info, offline-first)

**Full-stack / Phase 3–4**
- Booking + GCash/Maya payment for salons, barbershops, clinics, or tutors
- Inventory + POS for a sari-sari store or cooperative (works on cheap Android phones, handles weak signal)
- Carinderia daily menu + pre-order system
- Boarding house / dorm rent and utilities tracker for landlords
- Event ticketing for school orgs with QR check-in

**AI / Phase 5**
- Taglish customer-support assistant using an SME's own FAQ (RAG)
- Board exam reviewer assistant with quizzes and explanations (LET, nursing, CPA, engineering)
- Government/LGU form helper that explains requirements step by step
- Resume and job-post matcher for PH fresh grads

**DevOps / Part 2**
- Cloud Resume Challenge
- Homelab with k3s + Prometheus/Grafana + Tailscale
- Your capstone on Terraform + Kubernetes + Argo CD + full observability
- A cost dashboard that tracks your own cloud spend

---

# Appendix C: Review templates

## Weekly review (Sunday, 30–60 minutes)
```
Week of: ____
Lessons completed:
Project progress (with commit/PR links):
DSA problems solved: __ / target __
What was hard:
What I'll do differently:
Next week's 3 priorities:
1.
2.
3.
Hours studied: __
Energy level (1–5): __
```

## Monthly review
```
Month __ of 18
Phase milestone on track? (yes / behind by __ weeks)
Lessons ticked this month: __
Applications sent (from month 6): __   Interviews: __
New people met in the community: __
Blog post / write-up published? (link)
One thing I'm proud of:
One thing to cut or change:
```

## Quarterly reset (end of every phase)
```
Did I meet the "Done when" list? Which items are missing?
Is my niche/target path still right? (outsourcing / product / remote / DevOps)
Do 30 current job posts still match what I'm learning? What changed?
What's my plan for the next 3 months?
```

---

> **Final note:** you don't need to master everything on this list to get hired. You need to be **clearly good at the core** (TypeScript full stack + SQL + Git + testing), **have proof** (real projects with real users), and **show you can learn** (certs, write-ups, community). Everything else gets layered on through your career, and DevOps is a natural next step for a developer who already understands what's being deployed.
>
> Laban! 💪
