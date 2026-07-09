# Verdex API

API REST do **Verdex** — back-end Java + Spring Boot para o portfólio fintech.

Front-end: [verdex](https://github.com/luandersonlemos/verdex) · Demo: [fintech-app-nine-tan.vercel.app](https://fintech-app-nine-tan.vercel.app)

## Stack

Java 17 · Spring Boot 3 · Spring Security · JWT · Spring Data JPA · H2 (dev) · PostgreSQL + Flyway (prod) · Swagger

## Pré-requisitos

1. **JDK 17+** — [Adoptium](https://adoptium.net/)
2. **Maven 3.9+** — ou use IntelliJ IDEA (importa o `pom.xml`)

## Como rodar (desenvolvimento — H2)

```powershell
cd verdex-api
.\iniciar.ps1
# ou: mvn spring-boot:run
```

| Recurso | URL |
|---------|-----|
| API | http://localhost:8080 |
| Swagger | http://localhost:8080/swagger-ui.html |
| H2 Console | http://localhost:8080/h2-console |

Profile `dev`: banco em memória (H2), dados recriados a cada start via seed.

## Como rodar (PostgreSQL local)

```powershell
# 1. Subir o banco
docker compose up -d

# 2. API com profile prod (Flyway cria as tabelas)
mvn spring-boot:run -Dspring-boot.run.profiles=prod
```

| Variável | Padrão local |
|----------|----------------|
| `DATABASE_URL` | `jdbc:postgresql://localhost:5432/verdex` |
| `DATABASE_USERNAME` | `verdex` |
| `DATABASE_PASSWORD` | `verdex` |
| `VERDEX_JWT_SECRET` | (ver `application.yml`) |

## Endpoints

| Método | Rota | Descrição |
|--------|------|-----------|
| POST | `/api/auth/login` | Login (modo portfólio: qualquer credencial) |
| GET | `/api/auth/me` | Usuário autenticado |
| GET | `/api/dashboard` | Saldo, entradas, saídas, meta |
| GET | `/api/transactions` | Lista de transações |
| GET | `/api/transactions?category=alimentacao` | Filtro por categoria |
| GET | `/api/transactions/{id}` | Detalhe da transação |
| POST | `/api/transactions` | Cria transação manual |
| GET | `/api/pix/contacts` | Contatos PIX recentes |
| POST | `/api/pix/send` | Envia PIX (cria transação OUT) |
| GET | `/api/card` | Cartão virtual |
| PATCH | `/api/card/block` | Bloqueia cartão |
| PATCH | `/api/card/unblock` | Desbloqueia cartão |
| GET | `/api/investments` | Carteira de investimentos |

### Exemplo — login

```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d "{\"email\":\"demo@verdex.app\",\"password\":\"123\"}"
```

### Exemplo — dashboard

```bash
curl http://localhost:8080/api/dashboard \
  -H "Authorization: Bearer SEU_TOKEN"
```

## Usuário demo (seed)

| Campo | Valor |
|-------|-------|
| E-mail | `ana.silva@email.com` |
| Senha (modo strict) | `123456` |
| Login portfólio | qualquer e-mail/senha |

## Arquitetura

```
React (Vercel)  →  Spring Boot API  →  H2 / PostgreSQL
     :5174              :8080
```

## Estrutura

```
src/main/java/com/luandersonlemos/verdex/
├── config/          # Security, CORS, JWT
├── controller/      # REST endpoints
├── domain/          # Entidades e enums
├── dto/             # Request/Response
├── repository/      # JPA
├── security/        # JWT filter
├── seed/            # Dados iniciais (mock do front)
└── service/         # Regras de negócio

src/main/resources/db/migration/   # Flyway (PostgreSQL)
```

## Deploy (produção)

Guia completo: [DEPLOY-RENDER.md](./DEPLOY-RENDER.md)

Resumo:

1. Push do `verdex-api` no GitHub
2. Render → Blueprint → `render.yaml`
3. Vercel → `VITE_API_URL=https://sua-api.onrender.com` → Redeploy

## Testes e CI

```bash
mvn test
```

GitHub Actions roda `mvn test` em cada push/PR (ver `.github/workflows/ci.yml`).

## Roadmap

Ver [PLANO-8-SEMANAS.md](./PLANO-8-SEMANAS.md).

## Autor

**Luanderson Lemos** — projeto de portfólio full stack (Verdex)
