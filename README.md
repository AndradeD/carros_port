# Carros — Valor de Mercado FIPE 🚗

Site para admiradores de carros: navegue por **marca → modelo → ano** e veja o
**valor de mercado pela tabela FIPE**, convertido para a moeda de preferência do
usuário (e, no catálogo curado, para a moeda do país de origem da marca).

Projeto pessoal de portfólio em Java, construído como base de aprendizado de
Spring Boot, integração com APIs externas, cache-aside e, nas próximas fases,
IA aplicada (RAG) e worker em Go.

## Como rodar

Pré-requisito: Docker + Docker Compose.

```bash
docker compose up --build
```

- Frontend: http://localhost:5173
- Backend: http://localhost:8080/api/brands
- Banco: PostgreSQL em `localhost:5432` (credenciais via variáveis de ambiente, ver `.env.example`)

Para parar sem perder os dados: `docker compose down`
(volumes só são apagados com `docker compose down -v`).

### URL da API em outro ambiente

A URL da API é variável de **build** do frontend (`VITE_API_URL`), embutida no
JavaScript na compilação:

```bash
VITE_API_URL=https://api.seusite.com/api docker compose up --build
```

## Stack

| Camada   | Tecnologia |
|----------|------------|
| Backend  | Java 21, Spring Boot 3 (Web, Data JPA, Cache, Validation) |
| Banco    | PostgreSQL 16, Flyway (migrations versionadas) |
| Frontend | React + Vite, CSS próprio (tema azul-marinho em `src/styles/theme.css`) |
| Testes   | JUnit 5, Mockito |
| Infra    | Docker Compose (db + backend + frontend com nginx) |

## Arquitetura

```
Navegador ──► Frontend (React/nginx :5173)
                 │  VITE_API_URL
                 ▼
              Backend (Spring Boot :8080)
                 ├──► API FIPE (parallelum)     marcas/modelos/anos/preço
                 ├──► API de câmbio (AwesomeAPI) conversão de moedas
                 └──► PostgreSQL                catálogo + snapshots de preço
```

### Cache-aside (o coração do projeto)

A navegação (marcas, modelos, anos) vai direto na API FIPE, sem salvar nada.
Somente no passo final, ao validar o valor:

1. Busca o preço na **nossa base** pelo código FIPE (marca/modelo/ano).
2. Se existir snapshot do **mês corrente**, devolve da base (`source: "db"`).
3. Se não existir, busca na **API FIPE**, salva apenas aqueles valores
   específicos (marca, modelo, ano e snapshot com mês de referência) e
   devolve (`source: "api"`).

Assim a base cresce sob demanda, só com o que foi pesquisado, sem estourar o
limite da API gratuita — e nunca serve preço de mês anterior.

> Conversão cambial **não** é preço de mercado local: é o preço FIPE brasileiro
> convertido pela cotação do dia, e a interface rotula isso explicitamente.

## API

| Método | Rota | Descrição |
|--------|------|-----------|
| GET | `/api/brands` | Marcas do catálogo curado (com país de origem) |
| GET | `/api/models` | Modelos do catálogo curado |
| GET | `/api/fipe/brands` | Marcas FIPE (navegação) |
| GET | `/api/fipe/brands/{brand}/models` | Modelos FIPE da marca |
| GET | `/api/fipe/brands/{brand}/models/{model}/years` | Anos FIPE do modelo |
| GET | `/api/fipe/price?brand=&model=&year=&preferred=USD` | Valor FIPE + conversão (cache-aside) |
| GET | `/api/fipe/models/{id}/history` | Histórico de snapshots do modelo |

## Estrutura

```
backend/    Spring Boot (api, domain, repository, service)
frontend/   React + Vite (src/main.jsx, src/styles/theme.css, Dockerfile, nginx.conf)
docker-compose.yml
plano-detalhado.md   plano completo do projeto em fases
```

Migrations em `backend/src/main/resources/db/migration` (Flyway):
`V1` tabelas + seed, `V2` códigos FIPE, `V3` anos/snapshots do cache-aside.
Mudança nova no banco = nova migration; nunca editar uma já aplicada.

## Roadmap

- [x] Fase 1 — MVP: catálogo, FIPE real, conversão cambial, cache-aside, Docker
- [ ] Busca por marca/modelo e comparativo com país de origem na tela
- [ ] Catálogo curado maior (origem, história, ficha técnica)
- [ ] Testes de integração (Testcontainers) + GitHub Actions
- [ ] Fase 2 — IA: resumos com fontes, assistente com RAG (pgvector), evals
- [ ] Fase 3 — Worker em Go atualizando preços + servidor MCP do catálogo

## Autor

Daniel Andrade — backend developer (Java/Spring Boot, Guidewire), Rio de Janeiro.
