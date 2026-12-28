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

- One view per class in `pages`, annotated with `@Route`.
- Use Vaadin components; do not write custom HTML/JS unless required.
- Do not write comments in code, except `// TODO:`.
- Do not concatenate strings with `+`.
- Do not hard-code values that a contract or configuration provides.
- Prefer the simplest solution that works.
- Style components with CSS classes defined in `src/main/resources/META-INF/resources/styles.css`; use Aura variables (e.g. `--aura-accent-color`) for colors.
- Views use `MainLayout` (`@Route(value = ..., layout = MainLayout.class)`).
- Run the local environment from `docker-compose.yml` on minimal `-alpine` images, each with `mem_limit`, a healthcheck and env vars with defaults.
- Build the image from the prebuilt production `bootJar` in the root `Dockerfile`.
- Keep `docker-compose.yml` independent of other projects: point every `*_SERVICE_URL` at the single `mas-backend-mock` service (`nginx:alpine` serving `test/mocks/responses`).
- Add a contract-compliant `test/mocks/responses/<api path>.json` for every endpoint the frontend uses.

## Key commands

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
