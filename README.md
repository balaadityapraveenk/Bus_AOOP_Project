# RoutePulse — Bus Reservations Management System (AOOP M1–M6)

Assignment #8 (*Manage routes, seats, reservations, and cancellations*) organized into **two independent, self-contained Java 21+ (JDK 26 compatible) versions** with zero external dependencies, sharing the same M1–M6 domain core and documentation pack.

## Folder Structure

| Folder | Description | How to Run |
|---|---|---|
| **[console-version/](console-version/)** | Pure **console-only** interactive menu app (zero HTTP / Web UI code) | `cd console-version; .\run.ps1 -JavaHome "C:\path\to\jdk-26"` |
| **[web-version/](web-version/)** | Embedded JDK `HttpServer` + REST JSON API + interactive **Web UI** (`http://127.0.0.1:8080`) | `cd web-version; .\run.ps1 -JavaHome "C:\path\to\jdk-26"` |
| **[docs/](docs/)** | Shared M1–M6 deliverables: invariants, contracts, metrics, HLD dossier, 12 ADRs, Mermaid UML, walkthrough & security | Open any `.md` file |

## Quick Commands (Windows PowerShell)

```powershell
# Console-only version (tests + interactive terminal menu)
cd .\console-version
.\test.ps1 -JavaHome "C:\path\to\jdk-26"
.\run.ps1  -JavaHome "C:\path\to\jdk-26"

# Web UI version (tests + HTTP server on http://127.0.0.1:8080)
cd ..\web-version
.\test.ps1 -JavaHome "C:\path\to\jdk-26"
.\run.ps1  -JavaHome "C:\path\to\jdk-26"
```

> Both versions also support `.\run.ps1 -Demo` for a quick automated M1–M6 showcase that exits cleanly. If `javac.exe` is already on your `PATH` or `JAVA_HOME` is set, omit `-JavaHome`.

## Shared Documentation (M1–M6 / CO1–CO6)
- [01-INVARIANTS-AND-CONTRACTS.md](docs/01-INVARIANTS-AND-CONTRACTS.md) — M1 sentence-first invariants, 5 doorways, `Money`, PECS, Annex C.4/C.5, M2 6-clause Javadoc contracts & LSP
- [02-DESIGN-METRICS-AND-PATTERNS.md](docs/02-DESIGN-METRICS-AND-PATTERNS.md) — M3 blast radius, coupling, cohesion, SOLID, pattern costs & reflection build guards
- [03-FAILURE-AND-CONCURRENCY.md](docs/03-FAILURE-AND-CONCURRENCY.md) — M4 failure taxonomy, timeout=unknown, idempotency, chaos, M5 3 safe states, write skew & Annex C.2
- [04-HLD-DOSSIER.md](docs/04-HLD-DOSSIER.md) — M6 bounded contexts, 50× capacity arithmetic, consistency matrix, degraded modes & SLOs
- [05-ADRS.md](docs/05-ADRS.md) — 12 ADRs with rejected alternatives and costs
- [06-UML-DIAGRAMS.md](docs/06-UML-DIAGRAMS.md) — Mermaid bounded-context, class, sequence & state diagrams
- [07-INTERVIEW-AND-WALKTHROUGH.md](docs/07-INTERVIEW-AND-WALKTHROUGH.md) — 10-minute walkthrough script & LLD/HLD mock Q&A
- [08-SECURITY-AND-OPS.md](docs/08-SECURITY-AND-OPS.md) — Annex E CI, security, data protection & cost
