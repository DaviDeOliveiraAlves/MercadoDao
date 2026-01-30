# 🛒 Projeto Mercado utilizando DAO - Java + JDBC

Este projeto foi desenvolvido para demonstrar na prática o funcionamento da **arquitetura em camadas** utilizando **Java** e **MySQL**, aplicando o padrão **DAO (Data Access Object)**.

O sistema permite **cadastrar produtos** 🏷️ e **listar produtos**, armazenando as informações em um banco de dados relacional.

---

## 🎯 Objetivos do projeto

- 🧩 Separar responsabilidades no código  
- 🔗 Demonstrar a comunicação entre Java e banco de dados  
- ✅ Aplicar boas práticas como:
  - DAO
  - Model
  - Factory de Conexão
  - Prevenção contra SQL Injection
  - Facilidade de manutenção e evolução do sistema

---

## 🗂️ Estrutura do projeto

<img width="344" height="181" alt="image" src="https://github.com/user-attachments/assets/1df8139e-439d-4c15-bf5b-a209b07d22f7" />


---

## 🧱 Descrição das Camadas

### 🚀 Main (app)

Responsável por:

- 🧑‍💻 Interagir com o usuário via console
- ⌨️ Receber os dados dos produtos
- 📦 Chamar o DAO para cadastrar e listar produtos
- 🔄 Controlar o fluxo da aplicação

> Não contém SQL, apenas regras de execução do sistema.

---

### 📦 Produto (model)

Representa a tabela **produtos** do banco de dados.

Contém:

- 🆔 Atributos (id, nome, preço, setor)
- 🏗️ Construtores
- 🔍 Getters e Setters

Essa camada é responsável por modelar os dados da aplicação.

---

### 🗄️ ProdutoDAO (dao)

Responsável por:

- 🧾 Executar comandos SQL
- 🔄 Realizar operações CRUD
- 🔁 Converter dados do banco em objetos Java

Principais métodos:

- `cadastrar(Produto produto)`
- `listar()`

Centraliza toda a lógica de acesso ao banco de dados.

---

### 🔌 ConnectionFactory (config)

Responsável por:

- 🔗 Criar e fornecer conexões com o banco de dados
- 🛠️ Centralizar URL, usuário e senha
- ♻️ Evitar repetição de código

Facilita a manutenção e futuras alterações de configuração.

---

## ⭐ Importância do Padrão DAO

O padrão DAO (Data Access Object) é importante porque:

- 🧠 Separa regras de negócio do acesso ao banco
- 🧪 Facilita testes
- 🔄 Permite trocar o banco sem alterar o restante do sistema
- 🧹 Torna o código mais organizado e profissional
- 💼 É amplamente utilizado no mercado de trabalho
