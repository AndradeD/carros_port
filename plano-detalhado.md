# Projeto Portfólio — Site de Carros (Java + IA)

Plano detalhado, sem código. Objetivo: primeiro projeto pessoal público do Daniel em Java,
usando a trilha Anthropic/Claude Code/Java/Go como base de aprendizado, com tema de carros:
marcas, origens, informações e valor de mercado no país de origem do carro e no país de
preferência do usuário.

## 1. Conceito

Um site para admiradores de carros que mostra:

- Catálogo de marcas e modelos, com país de origem da marca, história e ficha técnica.
- Valor de mercado do carro no Brasil (FIPE) e convertido para a moeda do país de origem
  e do país de preferência do usuário, com cotação atualizada.
- Comparativo de preço entre países e evolução do valor ao longo do tempo.
- Assistente de IA que responde perguntas sobre os carros usando os dados do catálogo (RAG).

Diferencial de portfólio: amarra experiência real (integração FIPE no Guidewire),
stack principal (Java/Spring Boot), front (React) e IA aplicada (RAG, agentes, MCP) —
exatamente os pontos da trilha de estudos.

## 2. Escopo em fases

### Fase 1 — MVP mostrável (meta: fim de ano)
- Backend Spring Boot com API REST:
  - `GET /brands` — marcas com país de origem.
  - `GET /brands/{id}/models` — modelos da marca.
  - `GET /models/{id}` — detalhe: história, ficha técnica, anos, versões.
  - `GET /models/{id}/price?country=BR` — preço FIPE + conversões (origem e preferência).
- Integração FIPE (preço Brasil) com cache e tratamento de erro/not-found.
- Integração de cotação de moedas (ex.: API pública de câmbio) com cache.
- PostgreSQL com Flyway (migrations versionadas).
- Front React simples: lista de marcas, busca, página do modelo com comparativo de preços.
- Testes JUnit/Mockito nas regras de conversão e na integração (mock do cliente FIPE).
- README com arquitetura, como rodar (Docker Compose) e screenshots.

### Fase 2 — IA aplicada (trilha Fase 5)
- Resumos de história do modelo gerados por IA com fontes citadas.
- Assistente com RAG sobre o catálogo: embeddings + pgvector no PostgreSQL,
  respostas com citação dos dados usados.
- Evals simples: conjunto de perguntas/respostas esperadas para medir qualidade do RAG.
- Observabilidade: log de prompts, tokens e custo por requisição.

### Fase 3 — Go worker + evolução
- Worker em Go atualizando preços FIPE e cotações em background (agendado),
  gravando histórico para gráfico de evolução de valor.
- Servidor MCP próprio expondo consultas do catálogo para uso no Claude Code.
- Alertas de variação de preço para modelos favoritados (e-mail ou apenas no site).

Fora de escopo (por enquanto): login social complexo, anúncios de venda, scraping de
marketplaces, app mobile.

## 3. Arquitetura proposta

- **Backend:** Java 21 + Spring Boot 3 (Web, Data JPA, Validation, Cache).
- **Banco:** PostgreSQL 16 + pgvector (Fase 2), Flyway para migrations.
- **Front:** React + Vite, consumo da API REST.
- **Worker:** Go (Fase 3), jobs agendados de atualização.
- **IA:** Anthropic API (Claude) para resumos e assistente; embeddings para RAG.
- **Infra local:** Docker Compose (app + banco). Deploy futuro: Railway/Render/Fly.io
  (avaliar custo; começar local + GitHub público já serve de portfólio).
- **Qualidade:** JUnit 5, Mockito, Testcontainers para integração com PostgreSQL,
  GitHub Actions (build + testes a cada push).

## 4. Modelo de dados (rascunho)

- `brand`: id, name, origin_country, founded_year, history.
- `model`: id, brand_id, name, segment, production_years, description, specs (jsonb).
- `price_snapshot`: id, model_id, source (FIPE), country, currency, amount, captured_at.
- `exchange_rate`: id, base_currency, target_currency, rate, captured_at.
- `user_preference` (futuro): país/moeda de preferência, modelos favoritos.

Preço convertido não é gravado: é calculado na leitura a partir do preço FIPE e da
cotação mais recente, para nunca mostrar conversão velha.

## 5. Fontes de dados

- **FIPE:** API pública da tabela FIPE (marcas, modelos, anos, preço médio Brasil).
  Atenção a limites de uso e cache agressivo (preço muda mensalmente).
- **Câmbio:** API pública de cotações (ex.: AwesomeAPI ou Banco Central), cache diário.
- **Catálogo/história:** curadoria própria inicial (20–30 modelos icônicos) +
  resumos gerados por IA revisados, com fontes.
- **Preço no país de origem:** começar como conversão cambial do preço brasileiro;
  preço de mercado real em outros países entra como evolução (fontes variam por país).

## 6. Como usar a IA no desenvolvimento (aprendizado)

- Claude Code como par de programação, com `CLAUDE.md` do projeto definindo padrões.
- Você escreve/revisa; a IA acelera boilerplate, testes e front.
- Cada fase vira item marcado na trilha Anthropic/Java/Go (Notion + Space).
- Commits pequenos e frequentes: o histórico do GitHub também é portfólio.

## 7. Roteiro sugerido (sessões curtas)

1. Setup do repositório, Docker Compose e esqueleto Spring Boot + React.
2. Modelo de dados + migrations + seed com marcas/modelos iniciais.
3. Integração FIPE com cache e testes.
4. Integração câmbio + endpoint de preço convertido.
5. Front: lista, busca e página do modelo.
6. README, screenshots e publicação no GitHub.
7. (Fase 2) RAG + assistente + evals.
8. (Fase 3) Worker Go + histórico de preços + MCP.

## 8. Riscos e cuidados

- Limites/termos das APIs públicas: cache e fallback quando a fonte cair.
- Não prometer "preço real" em outros países sem fonte confiável: rotular conversão
  cambial como conversão, não como preço de mercado local.
- Custo da API de IA: limites por requisição, cache de resumos, modelo menor no chat.
- Escopo: resistir a adicionar login/anúncios antes do MVP publicado.
