# API REST - Times de Futebol

Projeto prático em Java com Spring Boot, Spring Data JPA e MySQL para gerenciamento de ligas, técnicos, times de futebol e jogadores.

## Tema e Entidades

O sistema representa a estrutura básica de campeonatos e clubes de futebol, com 4 entidades relacionadas:

- **Liga** (`ligas`): representa o campeonato (`id`, `nome`, `pais`, `temporada`). Uma liga possui vários times (`1:N`).
- **Tecnico** (`tecnicos`): representa o treinador do clube (`id`, `nome`, `nacionalidade`, `idade`). Um técnico comanda um time (`1:1`).
- **Time** (`times`): representa o clube de futebol (`id`, `nome`, `cidade`, `anoFundacao`, `estadio`), ligado a uma `Liga` (`N:1`) e a um `Tecnico` (`1:1`). Um time possui vários jogadores (`1:N`).
- **Jogador** (`jogadores`): representa o atleta (`id`, `nome`, `posicao`, `numeroCamisa`, `idade`), vinculado a um `Time` (`N:1`).

## Diagrama de Entidades e Relacionamentos

```mermaid
erDiagram
    LIGA ||--o{ TIME : "possui"
    TECNICO ||--|| TIME : "treina"
    TIME ||--o{ JOGADOR : "tem"

    LIGA {
        Integer id PK
        String nome
        String pais
        Integer temporada
    }

    TECNICO {
        Integer id PK
        String nome
        String nacionalidade
        Integer idade
    }

    TIME {
        Integer id PK
        String nome
        String cidade
        Integer anoFundacao
        String estadio
        Integer liga_id FK
        Integer tecnico_id FK
    }

    JOGADOR {
        Integer id PK
        String nome
        String posicao
        Integer numeroCamisa
        Integer idade
        Integer time_id FK
    }
```

## Como executar

1. Subir o banco MySQL com Docker Compose:
   ```bash
   docker compose up -d
   ```
   A aplicação está configurada em `src/main/resources/application.properties` para conectar em `jdbc:mysql://localhost:5223/softDB` (usuário `user`, senha `pass`).

2. Executar a aplicação Spring Boot (pela IDE ou via Maven):
   ```bash
   ./mvnw spring-boot:run
   ```

## Endpoints da API

Base URL: `http://localhost:8080`

- **Ligas**: `/api/v1/ligas` (`GET`, `GET /{id}`, `POST`, `PUT /{id}`, `DELETE /{id}`)
- **Técnicos**: `/api/v1/tecnicos` (`GET`, `GET /{id}`, `POST`, `PUT /{id}`, `DELETE /{id}`)
- **Times**: `/api/v1/times` (`GET`, `GET /{id}`, `POST`, `PUT /{id}`, `DELETE /{id}`)
- **Jogadores**: `/api/v1/jogadores` (`GET`, `GET /{id}`, `GET /time/{timeId}`, `POST`, `PUT /{id}`, `DELETE /{id}`)

### Ordem sugerida para testar no Postman / Insomnia

1. `POST /api/v1/ligas`:
```json
{
  "nome": "Brasileirão Série A",
  "pais": "Brasil",
  "temporada": 2026
}
```

2. `POST /api/v1/tecnicos`:
```json
{
  "nome": "Filipe Luís",
  "nacionalidade": "Brasileiro",
  "idade": 40
}
```

3. `POST /api/v1/times`:
```json
{
  "nome": "Flamengo",
  "cidade": "Rio de Janeiro",
  "anoFundacao": 1895,
  "estadio": "Maracanã",
  "liga": { "id": 1 },
  "tecnico": { "id": 1 }
}
```

4. `POST /api/v1/jogadores`:
```json
{
  "nome": "Pedro",
  "posicao": "Atacante",
  "numeroCamisa": 9,
  "idade": 28,
  "time": { "id": 1 }
}
```
