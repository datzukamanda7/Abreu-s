# Abreu's — Sistema de Gerenciamento de Regularização Fundiária

## Resumo

O **Abreu's** é um sistema desenvolvido em Java com o objetivo de auxiliar no gerenciamento de informações relacionadas à Regularização Fundiária Urbana (REURB).

A aplicação permite organizar os dados de moradores e colaboradores, possibilitando o cadastro, a consulta, a atualização e a exclusão de informações. O projeto utiliza conceitos de Programação Orientada a Objetos e integração com banco de dados PostgreSQL por meio de JDBC.

## Requisitos Funcionais (novos nesta etapa)

- **RF01:** Permitir o cadastro de moradores, armazenando seus dados pessoais e sua situação cadastral.
- **RF02:** Permitir o cadastro de colaboradores, armazenando seus dados pessoais e seu cargo.
- **RF03:** Permitir a consulta e listagem dos moradores cadastrados.
- **RF04:** Permitir a consulta e listagem dos colaboradores cadastrados.
- **RF05:** Permitir a atualização dos dados dos moradores.
- **RF06:** Permitir a atualização dos dados dos colaboradores.
- **RF07:** Permitir a exclusão de moradores cadastrados.
- **RF08:** Permitir a exclusão de colaboradores cadastrados.
- **RF09:** Permitir a apresentação das informações de contato de moradores e colaboradores.

## Requisitos Não Funcionais

- **RNF01:** O sistema deve ser desenvolvido utilizando a linguagem Java.
- **RNF02:** O projeto deve utilizar os conceitos de Programação Orientada a Objetos.
- **RNF03:** O sistema deve utilizar PostgreSQL para armazenamento dos dados.
- **RNF04:** A comunicação entre Java e o banco de dados deve ser realizada por meio de JDBC.
- **RNF05:** O projeto deve utilizar Maven para gerenciamento de dependências.
- **RNF06:** O código deve apresentar organização, legibilidade e documentação por meio de JavaDoc.
- **RNF07:** O sistema deve manter a integridade dos dados por meio de chaves primárias e estrangeiras no banco de dados.

## Diagrama de Entidade-Relacionamento

O banco de dados do Abreu's é composto por três tabelas principais: `pessoa`, `morador` e `colaborador`.

A tabela `pessoa` armazena os dados pessoais compartilhados. As tabelas `morador` e `colaborador` armazenam informações específicas de cada tipo de cadastro, relacionando-se com a tabela `pessoa` por meio do campo `id_pessoa`.

```mermaid
erDiagram
    PESSOA ||--o| MORADOR : possui
    PESSOA ||--o| COLABORADOR : possui

    PESSOA {
        int id PK
        varchar nome
        varchar cpf
        varchar endereco
        varchar email
        varchar telefone
    }

    MORADOR {
        int id_pessoa PK, FK
        varchar situacao
    }

    COLABORADOR {
        int id_pessoa PK, FK
        varchar cargo
    }
```

## Tecnologias utilizadas

| Tecnologia | Utilização |
|---|---|
| Java 21 | Desenvolvimento da aplicação |
| Maven | Gerenciamento do projeto e dependências |
| PostgreSQL | Banco de dados relacional |
| JDBC | Integração entre Java e PostgreSQL |
| DBeaver | Administração e visualização do banco de dados |
| Visual Studio Code | Ambiente de desenvolvimento |
| Git | Controle de versões |
| GitHub | Hospedagem do repositório |

## Estrutura do repositório

O projeto segue a estrutura padrão de organização de aplicações Java com Maven.

```text
abreus/
│
├── src/
│   └── main/
│       └── java/
│           └── br/
│               └── com/
│                   └── abreus/
│                       ├── Pessoa.java
│                       ├── Morador.java
│                       ├── Colaborador.java
│                       ├── Conexao.java
│                       ├── PessoaDAO.java
│                       ├── MoradorDAO.java
│                       ├── ColaboradorDAO.java
│                       ├── App.java
│                       └── MenuPrincipal.java
│
├── pom.xml
└── README.md
```

## Como executar

### Aplicativo Java (PII)

**Pré-requisitos:**

- JDK 21 instalado.
- Apache Maven instalado.
- PostgreSQL instalado e em execução.
- Banco de dados `abreusys` criado e configurado.

**Passos para execução:**

1. Clone o repositório do projeto:

```bash
git clone https://github.com/datzukamanda7/Abreu-s
```

2. Abra a pasta do projeto no Visual Studio Code.

3. Configure os dados de conexão com o PostgreSQL na classe `Conexao.java`.

4. Abra o terminal na pasta que contém o arquivo `pom.xml`.

5. Execute o comando para compilar o projeto e instalar as dependências:

```bash
mvn clean install
```

6. Execute o aplicativo Java pelo comando:

```bash
mvn exec:java -Dexec.mainClass="br.com.abreus.MenuPrincipal"
```

## Desenvolvedores

- **Nome:** Amanda Cristina Datzuk de Abreu
- **Curso:** Ciência da Computação
- **Ano:** 2026

