# Deploy da API Verdex no Render

Guia passo a passo para colocar a API no ar e conectar o front na Vercel.

## Pré-requisitos

- Conta no [GitHub](https://github.com)
- Conta no [Render](https://render.com) (plano free)
- Conta na [Vercel](https://vercel.com) (front já deployado)

---

## Parte 1 — Subir o código no GitHub

No PowerShell:

```powershell
cd "C:\Users\luand\OneDrive\Área de Trabalho\verdex-api"

git init
git add .
git commit -m "feat: API Verdex pronta para deploy no Render"

gh repo create verdex-api --public --source=. --remote=origin --push
```

Se o repositório já existir, use:

```powershell
git remote add origin https://github.com/luandersonlemos/verdex-api.git
git branch -M main
git push -u origin main
```

---

## Parte 2 — Deploy no Render (Blueprint)

1. Acesse [dashboard.render.com](https://dashboard.render.com)
2. **New** → **Blueprint**
3. Conecte o repositório `luandersonlemos/verdex-api`
4. O Render detecta o arquivo `render.yaml` e cria:
   - **PostgreSQL** (`verdex-db`)
   - **Web Service** (`verdex-api`) via Docker
5. Clique em **Apply**

Aguarde o build (5–10 min na primeira vez). Quando ficar **Live**, copie a URL:

```
https://verdex-api.onrender.com
```

(ou o nome que o Render gerar)

### Testar a API

```powershell
curl https://SUA-URL.onrender.com/api/health
```

Resposta esperada: `{"status":"UP","service":"verdex-api"}`

Swagger: `https://SUA-URL.onrender.com/swagger-ui.html`

> **Nota:** no plano free o serviço “dorme” após ~15 min sem uso. A primeira requisição pode demorar ~30–60 s.

---

## Parte 3 — Conectar o front (Vercel)

1. Acesse [vercel.com](https://vercel.com) → projeto **verdex**
2. **Settings** → **Environment Variables**
3. Adicione:

| Nome | Valor |
|------|-------|
| `VITE_API_URL` | `https://SUA-URL.onrender.com` |
| `VITE_USE_MOCK` | `false` |
| `VITE_API_FALLBACK_MOCK` | `true` |

4. **Deployments** → último deploy → **⋯** → **Redeploy**

### Testar o app completo

1. Abra [fintech-app-nine-tan.vercel.app](https://fintech-app-nine-tan.vercel.app)
2. Faça login (qualquer e-mail/senha)
3. A barra de status deve ficar **verde** (API conectada)

---

## Variáveis de ambiente (Render)

O `render.yaml` já configura:

| Variável | Descrição |
|----------|-----------|
| `SPRING_PROFILES_ACTIVE` | `prod` |
| `DATABASE_URL` | Injetada pelo Postgres do Render |
| `VERDEX_JWT_SECRET` | Gerada automaticamente |
| `VERDEX_CORS_ALLOWED_ORIGINS` | Domínios do front permitidos |

Para adicionar outro domínio (ex.: preview da Vercel), edite no painel do Render.

---

## Deploy manual (sem Blueprint)

Se preferir criar na mão:

1. **New** → **PostgreSQL** (free) → nome `verdex-db`
2. **New** → **Web Service** → conecte o repo → **Docker**
3. Variáveis de ambiente iguais ao `render.yaml`
4. **Health Check Path:** `/api/health`

---

## Troubleshooting

| Problema | Solução |
|----------|---------|
| `Failed deploy` com Docker | Confirme push do commit com fix do JAR; veja Logs |
| `COPY failed: multiple sources` | Corrigido no Dockerfile (`app.jar` único) |
| Build falha no Render free | GitHub Actions publica imagem em `ghcr.io` como fallback |
| CORS error no browser | Confirme `VERDEX_CORS_ALLOWED_ORIGINS` com a URL da Vercel |
| API lenta na 1ª req | Normal no plano free (cold start) |
| Login ok mas dados mock | `VITE_API_URL` errada na Vercel — faça redeploy |
| 502 Bad Gateway | Aguarde o container subir; confira `/api/health` |

---

## Arquitetura final

```
Vercel (React)  →  Render (Spring Boot)  →  PostgreSQL
   :443              :443                    Flyway
```

## Próximo passo no portfólio

- Post no LinkedIn: “Verdex agora é full stack”
- Pin do repositório `verdex-api` no GitHub
- Atualizar currículo com Java/Spring Boot
