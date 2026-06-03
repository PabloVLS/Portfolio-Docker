<div align="center">

# 🚀 DevProj — Portfolio + CRUD Full-Stack

**Aplicação Full-Stack containerizada com Docker Compose integrando Angular, Spring Boot e PostgreSQL.**

<br/>

[![Angular](https://img.shields.io/badge/Angular-17-DD0031?style=for-the-badge&logo=angular&logoColor=white)](https://angular.io/)
[![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.3-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)](https://spring.io/projects/spring-boot)
[![PostgreSQL](https://img.shields.io/badge/PostgreSQL-16-4169E1?style=for-the-badge&logo=postgresql&logoColor=white)](https://www.postgresql.org/)
[![Docker](https://img.shields.io/badge/Docker_Compose-2496ED?style=for-the-badge&logo=docker&logoColor=white)](https://docs.docker.com/compose/)
[![Nginx](https://img.shields.io/badge/Nginx-009639?style=for-the-badge&logo=nginx&logoColor=white)](https://nginx.org/)
[![TypeScript](https://img.shields.io/badge/TypeScript-5.4-3178C6?style=for-the-badge&logo=typescript&logoColor=white)](https://www.typescriptlang.org/)
[![Java](https://img.shields.io/badge/Java-17-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://openjdk.org/)
[![TailwindCSS](https://img.shields.io/badge/Tailwind_CSS-3.4-06B6D4?style=for-the-badge&logo=tailwindcss&logoColor=white)](https://tailwindcss.com/)

<br/>

> Projeto acadêmico — Disciplina de Redes de Computadores  
> Demonstração de arquitetura em camadas com containers Docker orquestrados via Compose

</div>

---

## 📐 Arquitetura

```
┌─────────────────────────────────────────────────────────────────┐
│                        docker-compose.yml                        │
│                                                                  │
│  ┌─────────────────┐     ┌──────────────────┐     ┌──────────┐  │
│  │    FRONTEND      │     │     BACKEND      │     │    DB    │  │
│  │                  │     │                  │     │          │  │
│  │  Angular 17      │────▶│  Spring Boot 3   │────▶│ Postgres │  │
│  │  Tailwind CSS    │     │  Java 17         │     │    16    │  │
│  │  Nginx (proxy)   │     │  REST API        │     │          │  │
│  │                  │     │                  │     │          │  │
│  │  porta :80       │     │  porta :8080     │     │ :5432    │  │
│  └─────────────────┘     └──────────────────┘     └──────────┘  │
│          ▲                        ▲                              │
│          │    /api/* → proxy      │   healthcheck antes         │
│          └────── Nginx ───────────┘   de subir o backend        │
└─────────────────────────────────────────────────────────────────┘

Navegador → :80 (Nginx) → serve Angular
Navegador → :80/api/* (Nginx) → :8080 (Spring Boot) → PostgreSQL
```

---

## ✨ Funcionalidades

| Funcionalidade | Detalhe |
|---|---|
| **Portfolio** | Página pessoal com projetos, experiência, lab e habilidades |
| **CRUD Desenvolvedores** | Criar, listar, editar e excluir desenvolvedores |
| **CRUD Projetos** | Criar, listar, editar e excluir projetos vinculados a desenvolvedores |
| **Proxy Reverso** | Nginx encaminha `/api/*` ao backend sem expor a porta ao navegador |
| **Persistência** | Dados salvos em volume Docker — sobrevivem a reinicializações |
| **Healthcheck** | Banco validado antes do backend tentar conectar |

---

## 🗄️ Modelo Lógico do Banco de Dados

```
┌──────────────────────┐          ┌──────────────────────────┐
│    desenvolvedores   │          │         projetos         │
├──────────────────────┤          ├──────────────────────────┤
│ id        BIGSERIAL  │◄────┐    │ id          BIGSERIAL    │
│ nome      VARCHAR    │     │    │ nome        VARCHAR      │
│ habilidades TEXT     │     │    │ descricao   TEXT         │
└──────────────────────┘     └────│ desenvolvedor_id  BIGINT │
                                  └──────────────────────────┘
                                   FK → ON DELETE CASCADE
```

---

## 📁 Estrutura do Projeto

```
ProjetoFinal/
├── 📄 docker-compose.yml          # Orquestração dos 3 containers
│
├── 📂 backend/                    # API REST — Spring Boot
│   ├── Dockerfile                 # Build multi-stage Maven → JRE
│   ├── pom.xml
│   └── src/main/java/com/example/devproj/
│       ├── controller/            # DeveloperController, ProjectController
│       ├── model/                 # Developer, Project (entidades JPA)
│       ├── repository/            # Interfaces Spring Data JPA
│       ├── dto/                   # Data Transfer Objects
│       └── config/                # CorsConfig
│
├── 📂 database/
│   └── init.sql                   # DDL das tabelas (auto-executado)
│
└── 📂 frontend/                   # SPA — Angular 17 + Tailwind
    ├── Dockerfile                 # Build multi-stage Node → Nginx
    ├── nginx.conf                 # Proxy /api/ + SPA fallback
    └── src/app/
        ├── app.component.ts       # Portfolio + lógica CRUD
        ├── app.component.html     # Template completo
        └── components/
            └── project-card/      # Card dos projetos do portfolio
```

---

## 🔌 Endpoints da API

| Método | Rota | Descrição |
|---|---|---|
| `GET` | `/api/developers` | Lista todos os desenvolvedores |
| `POST` | `/api/developers` | Cria um desenvolvedor |
| `PUT` | `/api/developers/{id}` | Atualiza um desenvolvedor |
| `DELETE` | `/api/developers/{id}` | Remove um desenvolvedor |
| `GET` | `/api/projects` | Lista todos os projetos |
| `POST` | `/api/projects` | Cria um projeto |
| `PUT` | `/api/projects/{id}` | Atualiza um projeto |
| `DELETE` | `/api/projects/{id}` | Remove um projeto |

---

## ▶️ Como Rodar

> Consulte o arquivo **[COMO-RODAR.md](./COMO-RODAR.md)** para o guia completo passo a passo.

```bash
docker compose up --build
```

Acesse **http://localhost** após os containers subirem.

---

<div align="center">

**Pablo Vinicius** · Redes de Computadores · 2025

</div>
