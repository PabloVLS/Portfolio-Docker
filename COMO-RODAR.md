<div align="center">

# ▶️ Como Rodar o Projeto

</div>

---

## ✅ Pré-requisitos

Antes de tudo, certifique-se que você tem instalado:

| Ferramenta | Versão mínima | Download |
|---|---|---|
| **Docker Desktop** | 24+ | [docker.com/products/docker-desktop](https://www.docker.com/products/docker-desktop/) |
| **Docker Compose** | v2 | Já incluso no Docker Desktop |

> **Importante:** o Docker Desktop precisa estar **aberto e rodando** (ícone da baleia na bandeja do sistema) antes de executar qualquer comando.

---

## 🚀 Subindo o projeto

### Passo 1 — Abra o terminal na pasta do projeto

```bash
cd C:\Users\Pichau\Desktop\Outros\Redes\ProjetoFinal
```

---

### Passo 2 — Suba todos os containers

```bash
docker compose up --build
```

> O `--build` reconstrói as imagens do zero. Use apenas na primeira vez ou quando mudar o código.  
> Nas próximas vezes pode usar só `docker compose up`.

<details>
<summary>📋 O que acontece por baixo dos panos durante o build</summary>

```
[db]       → Baixa imagem postgres:16-alpine
[db]       → Executa init.sql criando as tabelas
[db]       → Inicia healthcheck a cada 5s

[backend]  → Maven baixa dependências Java
[backend]  → Compila o projeto e gera app.jar
[backend]  → Aguarda o db passar no healthcheck
[backend]  → Sobe o Spring Boot na porta 8080

[frontend] → npm instala dependências do Angular
[frontend] → ng build compila e gera arquivos estáticos
[frontend] → Nginx serve os arquivos na porta 80
[frontend] → Nginx configura proxy /api/ → backend:8080
```

</details>

---

### Passo 3 — Aguarde os 3 containers ficarem prontos

Você saberá que está pronto quando ver no terminal:

```
✔ Container projetofinal-db-1        Healthy
✔ Container projetofinal-backend-1   Started
✔ Container projetofinal-frontend-1  Started
```

---

### Passo 4 — Acesse no navegador

```
http://localhost
```

---

## 🛑 Parando o projeto

Para parar todos os containers:

```bash
docker compose down
```

Para parar **e apagar os dados do banco** (volume):

```bash
docker compose down -v
```

---

## 🔄 Comandos úteis

<details>
<summary>▶️ Ver logs em tempo real</summary>

```bash
# Todos os serviços
docker compose logs -f

# Só o backend
docker compose logs -f backend

# Só o banco
docker compose logs -f db
```

</details>

<details>
<summary>▶️ Ver containers rodando</summary>

```bash
docker compose ps
```

</details>

<details>
<summary>▶️ Acessar o banco de dados pelo terminal</summary>

```bash
docker compose exec db psql -U devuser -d devproj
```

```sql
-- Ver tabelas
\dt

-- Ver desenvolvedores
SELECT * FROM desenvolvedores;

-- Ver projetos
SELECT * FROM projetos;

-- Sair
\q
```

</details>

<details>
<summary>▶️ Reconstruir só um serviço</summary>

```bash
# Só o backend
docker compose up --build backend

# Só o frontend
docker compose up --build frontend
```

</details>

<details>
<summary>▶️ Limpar tudo e começar do zero</summary>

```bash
docker compose down -v --rmi all
docker compose up --build
```

</details>

---

## 🌐 Portas utilizadas

| Serviço | Porta | URL |
|---|---|---|
| Frontend (Nginx) | `80` | http://localhost |
| Backend (Spring Boot) | `8080` | http://localhost:8080/api/developers |
| Banco (PostgreSQL) | `5432` | Interno ao Docker |

---

## ❗ Problemas comuns

<details>
<summary>❌ Erro: "open //./pipe/dockerDesktopLinuxEngine"</summary>

O Docker Desktop não está rodando.  
**Solução:** Abra o Docker Desktop, espere o ícone da baleia parar de animar e tente novamente.

</details>

<details>
<summary>❌ Erro: "port is already allocated"</summary>

A porta 80 ou 8080 já está sendo usada por outro processo.  
**Solução:** Pare o processo que está usando a porta ou mude a porta no `docker-compose.yml`.

```bash
# Ver o que está usando a porta 80 no Windows
netstat -ano | findstr :80
```

</details>

<details>
<summary>❌ Backend cai com erro de conexão ao banco</summary>

O banco ainda não terminou de inicializar.  
**Solução:** O `healthcheck` já cuida disso automaticamente. Se persistir, rode:

```bash
docker compose restart backend
```

</details>
