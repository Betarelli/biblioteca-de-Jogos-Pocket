<p align="center">
  <a href="#português-pt-br"><strong>Português (PT-BR)</strong></a> &nbsp;|&nbsp;
  <a href="#english-en-us"><strong>English (EN-US)</strong></a>
</p>

---

# Português (PT-BR)

## Biblioteca de Jogos Pocket

Aplicação desktop em **Java (Swing)** integrada a banco de dados relacional **MySQL**, desenvolvida para gerenciar coleções pessoais de jogos e lista de desejos (*wishlist*) com operações completas de **CRUD**.

Projeto acadêmico da disciplina de **Algoritmos e Programação** (Ciência da Computação — Universidade Anhembi Morumbi), unindo modelagem de banco de dados, programação orientada a objetos e interface focada em usabilidade.

### Funcionalidades

- **Gestão de Biblioteca:** cadastro, visualização, edição e remoção de títulos com plataforma e gênero.
- **Lista de Desejos (Wishlist):** separação entre jogos já adquiridos (`Biblioteca`) e desejados (`lista_tipo`).
- **Controle de Progresso e Favoritos:** acompanhamento do status do jogo (ex.: *Não iniciado*, *Jogando*, *Finalizado*) e marcação de favoritos.
- **Persistência em Banco Relacional:** operações CRUD integradas ao MySQL via JDBC (`JogoDAO`).

### Modelagem do Banco de Dados (`biblioteca_jogos_DB.sql`)

Banco `db_games` com a tabela principal `jogos`:

| Coluna | Tipo | Descrição |
| :--- | :--- | :--- |
| `id` | `INT AUTO_INCREMENT PK` | Identificador único do registro |
| `titulo` | `VARCHAR(100) NOT NULL` | Nome do jogo |
| `plataforma` | `VARCHAR(50) NOT NULL` | Plataforma (PC, console, etc.) |
| `genero` | `VARCHAR(50)` | Gênero do título |
| `lista_tipo` | `VARCHAR(20) NOT NULL` | Classificação (`Biblioteca` ou `Wishlist`) |
| `favorito` | `TINYINT(1)` | Indicador de favorito (`0` ou `1`) |
| `progresso` | `VARCHAR(50)` | Status atual de progresso |

### Tecnologias e Estrutura

- **Linguagem & Build:** Java 21, Apache Maven (`pom.xml`)
- **Interface Gráfica:** Java Swing (construída no Apache NetBeans — `bibliotecaJogos`, `CadastroPopUp`, `CardJogo`, `CreditosPopUp`)
- **Banco de Dados & Persistência:** MySQL + `mysql-connector-j 8.3.0`, padrão DAO (`Jogo.java`, `JogoDAO.java`)
- **Versionamento:** Git e GitHub

### Telas da Aplicação

<!-- OPCIONAL: No editor do GitHub, apague esta linha e cole (Ctrl+V) 1 ou 2 prints da interface no NetBeans -->

### Como Executar

1. Instale o **JDK 21+**, **MySQL Server** e **Apache NetBeans** (ou outra IDE com suporte a Maven).
2. Execute o script `bibliotecaJogos_A3_09-06-2026/biblioteca_jogos_DB.sql` no MySQL para criar o banco `db_games` e a tabela `jogos`.
3. Ajuste usuário e senha do seu MySQL local na classe de conexão com o banco.
4. Abra a pasta `bibliotecaJogos_A3_09-06-2026` como projeto Maven no NetBeans e execute a classe principal `bibliotecaJogos`.

### Créditos Acadêmicos

Projeto A3 desenvolvido na disciplina de **Algoritmos e Programação** — Ciência da Computação, **Universidade Anhembi Morumbi**, sob orientação do **Prof. Emerson dos Santos Paduan**.

**Equipe (ordem alfabética):**
- Gustavo Betarelli Leite
- Leonardo Jorge Nobre de Lima
- Rafaela Souza
- Thaís de Melo Alexandre Dell'Oso Prado

---

# English (EN-US)

## Pocket Game Library

Desktop application built with **Java 21 (Swing)** and a **MySQL** relational database for managing personal game collections and wishlists with full **CRUD** operations.

Academic project for the **Algorithms and Programming** course (Computer Science — Universidade Anhembi Morumbi), combining relational database modeling, object-oriented programming, and a usability-focused desktop UI.

### Features

- **Library Management:** create, view, update, and delete games with platform and genre metadata.
- **Dedicated Wishlist:** clear separation between owned titles (`Biblioteca`) and desired games (`lista_tipo`).
- **Progress & Favorites:** track completion status (e.g., *Not started*, *Playing*, *Finished*) and flag favorites.
- **Relational Persistence:** full CRUD backed by MySQL via JDBC (`JogoDAO`).

### Database Schema (`biblioteca_jogos_DB.sql`)

Database `db_games` with primary table `jogos`:

| Column | Type | Description |
| :--- | :--- | :--- |
| `id` | `INT AUTO_INCREMENT PK` | Unique record identifier |
| `titulo` | `VARCHAR(100) NOT NULL` | Game title |
| `plataforma` | `VARCHAR(50) NOT NULL` | Platform (PC, console, etc.) |
| `genero` | `VARCHAR(50)` | Game genre |
| `lista_tipo` | `VARCHAR(20) NOT NULL` | List category (`Biblioteca` or `Wishlist`) |
| `favorito` | `TINYINT(1)` | Favorite flag (`0` or `1`) |
| `progresso` | `VARCHAR(50)` | Current play status |

### Tech Stack & Structure

- **Language & Build:** Java 21, Apache Maven (`pom.xml`)
- **Desktop UI:** Java Swing (built with Apache NetBeans — `bibliotecaJogos`, `CadastroPopUp`, `CardJogo`, `CreditosPopUp`)
- **Database & Persistence:** MySQL + `mysql-connector-j 8.3.0`, DAO pattern (`Jogo.java`, `JogoDAO.java`)
- **Version Control:** Git & GitHub

### Application Screens

<!-- OPTIONAL: In the GitHub editor, replace this line by pasting (Ctrl+V) 1 or 2 screenshots of the Swing interface -->

### How to Run

1. Install **JDK 21+**, **MySQL Server**, and **Apache NetBeans** (or any Maven-compatible IDE).
2. Run `bibliotecaJogos_A3_09-06-2026/biblioteca_jogos_DB.sql` in MySQL to create the `db_games` database and `jogos` table.
3. Update the local MySQL credentials in the database connection class.
4. Open `bibliotecaJogos_A3_09-06-2026` as a Maven project in NetBeans and run the main class `bibliotecaJogos`.

### Academic Credits

Developed for the **Algorithms and Programming** course — Computer Science, **Universidade Anhembi Morumbi**, advised by **Prof. Emerson dos Santos Paduan**.

**Team (alphabetical order):**
- Gustavo Betarelli Leite
- Leonardo Jorge Nobre de Lima
- Rafaela Souza
- Thaís de Melo Alexandre Dell'Oso Prado
