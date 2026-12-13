package com.example.mygoal.data.seed

data class SeedTopic(val title: String, val subtopics: List<String> = emptyList(), val note: String = "")
data class SeedPhase(val title: String, val note: String, val topics: List<SeedTopic>)

/** A condensed version of the 18-month developer → DevOps roadmap, used for "Load Sample Roadmap". */
object SampleRoadmap {
    val phases: List<SeedPhase> = listOf(
        SeedPhase(
            title = "Foundations",
            note = "Months 1–3. Command line, Git, how the web works, HTML/CSS, JavaScript, TypeScript.\n\nMilestone: portfolio site + a vanilla TypeScript app, both deployed.",
            topics = listOf(
                SeedTopic("Command line & Linux basics", listOf("Navigation & files", "Pipes & redirection", "Permissions & processes", "SSH keys", "First shell script")),
                SeedTopic("Git & GitHub", listOf("Commits & staging", "Branches & merging", "Pull requests & reviews", "Resolving merge conflicts", ".gitignore & secrets")),
                SeedTopic("How the web works", listOf("DNS & domains", "HTTP methods & status codes", "HTTPS & TLS", "CORS", "Caching & CDNs")),
                SeedTopic("HTML & CSS", listOf("Semantic HTML", "Forms", "Flexbox", "Grid", "Responsive design & container queries")),
                SeedTopic("Accessibility", listOf("Keyboard navigation & focus", "Colour contrast", "Screen reader basics (NVDA)")),
                SeedTopic("JavaScript", listOf("Scope & closures", "Array methods", "Promises & async/await", "DOM & events")),
                SeedTopic("TypeScript", listOf("Unions & narrowing", "Generics", "Utility types", "satisfies & as const")),
                SeedTopic("Milestone: portfolio + TS app", listOf("Deploy both", "Lighthouse ≥ 90", "README with screenshots")),
            ),
        ),
        SeedPhase(
            title = "Front-end",
            note = "Months 4–6. React 19, Tailwind + shadcn/ui, forms, data fetching, testing. Start Java or C# basics.\n\nStart applying for internships / OJT at the end of this phase.",
            topics = listOf(
                SeedTopic("React 19", listOf("Components & props", "State & effects", "Custom hooks", "Actions & useActionState", "Suspense & error boundaries")),
                SeedTopic("Tailwind v4 + shadcn/ui", listOf("Utility-first basics", "Design tokens & dark mode", "Dialogs, tables, toasts")),
                SeedTopic("Forms & validation", listOf("React Hook Form", "Zod schemas", "Accessible errors")),
                SeedTopic("Data fetching & state", listOf("TanStack Query", "Zustand", "URL as state")),
                SeedTopic("Front-end testing", listOf("Vitest", "Testing Library", "Mocking APIs with MSW")),
                SeedTopic("Enterprise language basics", listOf("OOP", "Collections & generics", "Exceptions", "Unit tests")),
                SeedTopic("Milestone: React app for a local problem", listOf("20+ tests", "Works on a cheap Android phone", "Send first internship applications")),
            ),
        ),
        SeedPhase(
            title = "Back-end",
            note = "Months 7–9. Node + Hono, API design, PostgreSQL, auth, security, Docker, CI. Rebuild one module in Spring Boot or ASP.NET Core.",
            topics = listOf(
                SeedTopic("Node.js & Hono", listOf("Event loop & async I/O", "Routing & middleware", "Validation with Zod", "Structured logging")),
                SeedTopic("API design", listOf("REST resources & status codes", "Pagination & filtering", "OpenAPI docs", "Idempotency")),
                SeedTopic("PostgreSQL & SQL", listOf("Modelling & normalisation", "JOINs, CTEs, window functions", "Indexes & EXPLAIN", "Transactions")),
                SeedTopic("Auth", listOf("Password hashing", "Sessions & cookies", "JWT", "OAuth / OIDC", "RBAC")),
                SeedTopic("Security (OWASP Top 10)", listOf("Injection", "XSS & CSRF", "Broken access control", "Data Privacy Act basics")),
                SeedTopic("Docker & CI", listOf("Dockerfile & multi-stage builds", "Docker Compose", "GitHub Actions on every PR")),
                SeedTopic("Spring Boot / ASP.NET Core", listOf("Dependency injection", "REST controllers", "JPA / EF Core", "Integration tests")),
            ),
        ),
        SeedPhase(
            title = "Full-stack capstone",
            note = "Months 10–12. Build a real product for real Filipino users.\n\nIdeas: booking + GCash payment for a local business, POS for a cooperative, clinic appointments.",
            topics = listOf(
                SeedTopic("Next.js App Router", listOf("Server vs Client Components", "Server Actions", "Caching & revalidation", "Route handlers")),
                SeedTopic("Payments", listOf("PayMongo / Xendit test mode", "GCash & Maya flow", "Webhooks & idempotency")),
                SeedTopic("End-to-end testing", listOf("Playwright basics", "Critical flows in CI")),
                SeedTopic("Observability", listOf("Sentry", "Structured logs", "Uptime monitoring")),
                SeedTopic("Deployment", listOf("Preview deploys", "Custom domain & HTTPS", "Safe migrations", "Rollbacks")),
                SeedTopic("Milestone: capstone #1", listOf("Real users", "Real numbers", "Demo video", "Case-study README")),
            ),
        ),
        SeedPhase(
            title = "Differentiators",
            note = "Months 13–15. AI engineering, Python, cloud fundamentals, system design, community.",
            topics = listOf(
                SeedTopic("AI engineering", listOf("LLM API basics", "Streaming with the AI SDK", "Tool calling", "RAG with pgvector", "Evaluations", "MCP basics")),
                SeedTopic("Python essentials", listOf("Syntax & data structures", "Virtual envs with uv", "Automation scripts")),
                SeedTopic("Cloud fundamentals", listOf("IAM & least privilege", "Compute & storage", "Billing alerts", "Cloud Practitioner / AZ-900")),
                SeedTopic("System design", listOf("Scaling & load balancing", "Caching & CDNs", "Queues", "Design a URL shortener")),
                SeedTopic("Community", listOf("3–5 open-source PRs", "Attend 2 meetups", "Join a hackathon")),
            ),
        ),
        SeedPhase(
            title = "Job readiness",
            note = "Months 16–18. Polish, practise, apply.\n\nTarget: 10–20 tailored applications a week.",
            topics = listOf(
                SeedTopic("Portfolio polish", listOf("Architecture diagrams", "Demo videos", "Pinned GitHub repos")),
                SeedTopic("Resume & LinkedIn", listOf("One-page resume with metrics", "LinkedIn headline & featured")),
                SeedTopic("Interview prep", listOf("NeetCode 150", "SQL tests", "STAR stories", "Mock interviews")),
                SeedTopic("Applying", listOf("JobStreet / LinkedIn / Kalibrr", "Company career pages", "Follow up after 7–10 days")),
            ),
        ),
        SeedPhase(
            title = "DevOps path",
            note = "After landing your first developer job. Own your team's CI, then grow into DevOps / Cloud over 1–2 years.",
            topics = listOf(
                SeedTopic("Linux administration", listOf("systemd & journalctl", "Disks & LVM", "SSH hardening", "Bash scripting")),
                SeedTopic("Networking", listOf("Subnetting & CIDR", "DNS deep dive", "Load balancers & reverse proxies")),
                SeedTopic("CI/CD in depth", listOf("Reusable workflows", "OIDC to cloud", "Jenkins / Azure DevOps", "Blue/green & canary")),
                SeedTopic("Cloud in depth", listOf("VPC design", "ECS / EKS", "Cost control", "Solutions Architect Associate")),
                SeedTopic("Infrastructure as Code", listOf("Terraform state & modules", "Ansible", "Terraform Associate")),
                SeedTopic("Kubernetes", listOf("Workloads & services", "Helm", "RBAC & NetworkPolicies", "CKA")),
                SeedTopic("Observability & SRE", listOf("Prometheus & Grafana", "OpenTelemetry", "SLOs & error budgets", "Postmortems")),
            ),
        ),
    )
}
