# 🎮 Loot Tracker API

> Catalogo os jogos que jogo — e a história real por trás de cada um.

Sou o Juan, desenvolvedor JavaScript/React/TypeScript e professor de História. Criei este projeto como **estudo de Java**: eu já tinha cursado a linguagem, mas nunca tinha construído um projeto completo com ela, e meu GitHub não tinha nada em Java para mostrar. Em vez de mais um CRUD genérico de tarefas, escolhi um tema que é a minha cara e o coração do meu canal Loot Histórico: cada jogo cadastrado guarda, além de plataforma, status e nota, uma **curiosidade histórica** — o fato real que inspirou aquela fase, aquele personagem, aquele mapa.

Estou construindo um incremento por dia, em público, para o histórico de commits contar a história do aprendizado.

## 🧭 O que a API faz

Um CRUD completo de jogos, com:

| Campo | Descrição |
|---|---|
| `titulo` | Nome do jogo |
| `plataforma` | PC, PlayStation, Xbox, Switch... |
| `status` | `QUERO_JOGAR`, `JOGANDO`, `ZERADO` ou `ABANDONADO` |
| `nota` | Minha avaliação, de 0 a 10 |
| `curiosidadeHistorica` | O fato histórico real por trás do jogo |

Exemplo do cadastro que a API aceita:

```json
{
  "titulo": "Assassin's Creed IV: Black Flag",
  "plataforma": "PC",
  "status": "ZERADO",
  "nota": 9,
  "curiosidadeHistorica": "Edward Kenway é fictício, mas Nassau foi uma república pirata real entre 1706 e 1718."
}
```

## 🔌 Endpoints

| Método | Rota | O que faz |
|---|---|---|
| `POST` | `/jogos` | Cadastra um jogo e responde `201 Created` com o `Location` dele |
| `GET` | `/jogos` | Lista o catálogo inteiro |
| `GET` | `/jogos/{id}` | Busca um jogo pelo id (`404` se não existir) |
| `PUT` | `/jogos/{id}` | Substitui os dados de um jogo (`404` se não existir) |
| `DELETE` | `/jogos/{id}` | Exclui um jogo e responde `204 No Content` (`404` se não existir) |

```bash
curl -X POST http://localhost:8080/jogos \
  -H "Content-Type: application/json" \
  -d '{"titulo":"Assassin'\''s Creed IV: Black Flag","plataforma":"PC","status":"ZERADO","nota":9,"curiosidadeHistorica":"Edward Kenway é fictício, mas Nassau foi uma república pirata real entre 1706 e 1718."}'

curl http://localhost:8080/jogos

curl http://localhost:8080/jogos/1

curl -X PUT http://localhost:8080/jogos/1 \
  -H "Content-Type: application/json" \
  -d '{"titulo":"Assassin'\''s Creed IV: Black Flag","plataforma":"PC","status":"ZERADO","nota":10,"curiosidadeHistorica":"Edward Kenway é fictício, mas Nassau foi uma república pirata real entre 1706 e 1718."}'

curl -X DELETE http://localhost:8080/jogos/1
```

Validação dos campos e tratamento de erros entram no próximo dia do roteiro abaixo.

## 🛠️ Stack

- **Java 21**
- **Spring Boot 3** — Web, Data JPA e Validation
- **H2** em memória, para rodar sem instalar banco
- **Maven** (com wrapper, sem precisar instalar)
- **JUnit 5** / Spring Boot Test

## ▶️ Como rodar

Pré-requisito: JDK 21 instalado.

```bash
./mvnw spring-boot:run
```

A API sobe em `http://localhost:8080`. O console do H2 fica em `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:loottracker`, usuário `sa`, senha vazia).

Para rodar os testes:

```bash
./mvnw test
```

## 🗺️ Roteiro de evolução

Incrementos diários pequenos, cada um com seu commit:

- [x] **Dia 1** — Esqueleto do projeto: Spring Boot, H2, README e teste de contexto
- [x] **Dia 2** — Entidade `Jogo` e repositório JPA
- [x] **Dia 3** — Endpoints de criação e listagem (`POST`/`GET /jogos`)
- [x] **Dia 4** — Busca por id, atualização e exclusão (`GET`/`PUT`/`DELETE /jogos/{id}`)
- [ ] **Dia 5** — Validação dos campos e tratamento de erros
- [ ] **Dia 6** — Filtros por status e plataforma
- [ ] **Dia 7** — Testes do CRUD
- [ ] **Dia 8** — Revisão, documentação dos endpoints e próximos passos

## 📸 Demonstração

> 🚧 Seção em preparação: ao concluir o roteiro, entram aqui os prints reais da aplicação funcionando — as respostas da API no cliente HTTP e, se eu adicionar um front, a tela do catálogo.

<!-- Prints planejados (adicionar ao final do projeto):
![Criando um jogo via POST /jogos](docs/img/post-jogo.png)
![Listando jogos via GET /jogos](docs/img/get-jogos.png)
![Testes passando](docs/img/testes.png)
-->

## 🎯 O que estou praticando

- Modelagem de entidade e persistência com JPA
- Controllers REST e códigos de status HTTP corretos
- Validação de entrada com Bean Validation
- Tratamento de erros consistente
- Testes automatizados de integração

## 📌 Status

Projeto de estudo em andamento. Não é um produto nem trabalho de cliente: é o meu laboratório público para aprender Java e Spring Boot construindo algo completo, do CRUD aos testes.
