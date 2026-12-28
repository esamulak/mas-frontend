# mas-frontend

## What it is

Web frontend (UI) for the MAS application.

## Tech stack

- Java 25
- Gradle
- Spring Boot 4.1.1
- Vaadin 25.3.0 (Flow, Aura theme)

## Project structure

```
src/main/java/pl/es8it/mas/frontend/
├── Application.java                          # Spring Boot entry point, app shell config
├── client/                                   # REST clients of MAS services (contract DTOs)
├── layouts/                                  # Vaadin router layouts shared by views
└── pages/                                    # Vaadin views (@Route)
src/main/resources/application.yaml           # application configuration
test/                                         # local testing only, never in the jar or image
└── mocks/
    ├── nginx.conf                            # config of the shared mock of all MAS services
    └── responses/
        └── <api path>.json                   # GET <api path> response
```

## Code style

- Prefer the simplest solution that works.
- No comments, except `// TODO:`.
- No string concatenation with `+`.
- No hard-coded values that a contract or configuration provides.
- Vaadin components only; custom HTML/JS only when required.

## Commands

```bash
./gradlew build
./gradlew bootRun
./gradlew bootJar -Pvaadin.productionMode=true && docker compose up -d --build
docker compose down
```

## Workflow

Stop only where a step says so; otherwise continue automatically.

1. Implement the change.
2. Ensure `./gradlew build` passes.
3. Propose a commit message; after approval, commit.
4. Add every repeating pattern to this file.

## Git

- Commit messages follow `[<ticket>] <short description>`, e.g. `[INC-1] align Gradle wrapper version to 9.8.0`.
- Never commit without an approved commit message.
- Never push.

## Do not touch

- `src/main/frontend/generated/`
- `vite.generated.ts`
