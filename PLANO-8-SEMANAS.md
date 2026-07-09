# Plano de 8 semanas — Java + Verdex API

Objetivo: transformar o Verdex em case **full stack** (React + Spring Boot) para portfólio júnior.

---

## Semana 1 — Fundação (FEITO ✅)

**Meta:** API rodando com auth JWT, dashboard e transações.

- [x] Projeto Spring Boot (`verdex-api`)
- [x] Entidades: User, Account, Transaction
- [x] Seed com dados do `mockData.js`
- [x] POST `/api/auth/login` (modo portfólio)
- [x] GET `/api/dashboard`
- [x] GET `/api/transactions` + filtro por categoria
- [x] Swagger + CORS + testes básicos

**Estudo:**
- O que é REST, Controller, Service, Repository
- JWT: token, header Authorization
- Spring Security: filtro, rotas públicas vs protegidas

---

## Semana 2 — CRUD de transações (FEITO ✅)

**Meta:** criar e validar movimentações.

- [x] POST `/api/transactions` (entrada/saída)
- [ ] PUT `/api/transactions/{id}`
- [ ] DELETE `/api/transactions/{id}`
- [x] Validações (`@Valid`, valores positivos, categoria obrigatória)
- [x] Atualizar saldo da conta ao criar transação
- [x] Testes de service com `@SpringBootTest`

**Estudo:**
- DTOs de request vs entity
- `@Transactional`
- Exception handling (`@RestControllerAdvice`)

---

## Semana 3 — PIX e contatos (FEITO ✅)

**Meta:** endpoints do módulo PIX do front.

- [x] Entidade `PixContact`
- [x] GET `/api/pix/contacts`
- [x] POST `/api/pix/send` (simula envio, registra transação OUT)
- [ ] GET `/api/pix/receive` (dados para QR mock)
- [x] Regras: saldo insuficiente → erro 400

**Estudo:**
- Regras de negócio no Service (não no Controller)
- Status HTTP corretos (400, 404, 422)

---

## Semana 4 — Cartão e investimentos (FEITO ✅)

**Meta:** completar dados das telas Cartão e Investimentos.

- [x] Entidades `VirtualCard`, `InvestmentProduct`
- [x] GET `/api/card`
- [x] PATCH `/api/card/block` e `/api/card/unblock`
- [x] GET `/api/investments` (carteira + produtos)
- [x] Seed alinhado ao front

**Estudo:**
- Relacionamentos JPA (`@OneToOne`, `@OneToMany`)
- PATCH vs PUT

---

## Semana 5 — PostgreSQL + migrations (FEITO ✅)

**Meta:** sair do H2 e profissionalizar persistência.

- [x] Flyway
- [x] `docker-compose` + profile `prod`
- [x] Scripts de migration versionados (`V1__initial_schema.sql`)
- [x] README com passo a passo de deploy local

**Estudo:**
- Diferença H2 vs PostgreSQL
- Migrations e ambientes (dev/prod)

---

## Semana 6 — Testes e qualidade (EM ANDAMENTO)

**Meta:** cobertura mínima que impressiona em entrevista.

- [ ] Testes de integração com MockMvc (auth + dashboard + transactions)
- [x] Testes unitários de `TransactionService`
- [x] CI simples (GitHub Actions: `mvn test`)

**Estudo:**
- `@WebMvcTest` vs `@SpringBootTest`
- TDD básico (red → green → refactor)

---

## Semana 7 — Integração com front Verdex (FEITO ✅)

**Meta:** React consumindo API real.

- [x] Criar `src/lib/api.js` no front
- [x] Login guarda JWT no `localStorage`
- [x] Home e Extrato buscam `/api/dashboard` e `/api/transactions`
- [x] Fallback: flag `VITE_USE_MOCK=true` para desenvolvimento offline
- [x] Tratamento de loading e erro

**Estudo:**
- `fetch` / axios + interceptors
- CORS em produção (Vercel → API deployada)

---

## Semana 8 — Deploy e portfólio (EM ANDAMENTO)

**Meta:** API no ar + README de case study.

- [x] Arquivos de deploy (Dockerfile, render.yaml, DEPLOY-RENDER.md)
- [x] Health check `/api/health` + CORS configurável
- [x] Conversão `DATABASE_URL` (Render/Railway)
- [ ] Deploy API no Render (manual — seguir DEPLOY-RENDER.md)
- [ ] `VITE_API_URL` na Vercel
- [ ] Post LinkedIn: "Verdex agora é full stack"
- [ ] Atualizar currículo com Java/Spring Boot

**Estudo:**
- Como explicar o projeto em 2 minutos em entrevista

---

## Checklist de portfólio (final)

- [ ] API pública com Swagger
- [ ] Front consumindo back
- [ ] Testes passando no CI
- [ ] README com diagrama simples (front → API → DB)
- [ ] Repositório no GitHub com topics: `java`, `spring-boot`, `rest-api`, `fintech`

---

## Rotina semanal sugerida

| Dia | Atividade |
|-----|-----------|
| Seg–Sex (1h) | Implementar tarefas da semana |
| Sáb (2h) | Estudo teórico + documentar no README |
| Dom (1h) | Revisão + commit organizado |

**Regra:** 1 feature por vez, com commit claro. Ex.: `feat: add POST /api/transactions`
