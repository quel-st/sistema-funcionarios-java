# 💻 Sistema de Funcionários em Java (POO)

## 📌 Descrição do Projeto

Este projeto foi desenvolvido com o objetivo de praticar conceitos fundamentais de **Programação Orientada a Objetos (POO)** em Java, aplicando na prática um sistema simples de cadastro de funcionários.

O sistema permite inserir dados como nome e salário, realizar validações e calcular bônus, utilizando boas práticas de organização de código.

---

## 🎯 Objetivos de Aprendizado

Durante o desenvolvimento deste projeto, foram trabalhados os seguintes conceitos:

* Estrutura de pacotes (organização profissional de código)
* Programação Orientada a Objetos
* Tratamento de exceções
* Validação de dados de entrada
* Uso de interfaces e herança

---

## 🧠 Conceitos Aplicados

### 🔹 Classes Abstratas

Foi criada uma classe abstrata `Funcionario`, que serve como modelo base para outras classes.

✔ Não pode ser instanciada diretamente
✔ Possui métodos abstratos que devem ser implementados

---

### 🔹 Herança

A classe `Desenvolvedor` herda de `Funcionario`.

✔ Reaproveitamento de código
✔ Especialização de comportamento

---

### 🔹 Interfaces

Foi utilizada a interface `Bonus`, que define um contrato para cálculo de bônus.

✔ Obriga implementação do método
✔ Permite padronização entre classes

---

### 🔹 Polimorfismo

Uso da referência:

```java
Funcionario dev = new Desenvolvedor(nome, salario);
```

✔ Permite tratar objetos diferentes de forma genérica

---

### 🔹 Tratamento de Exceções

Utilização de `try`, `catch` e `throw` para tratar erros.

✔ Evita que o sistema quebre
✔ Permite mensagens amigáveis ao usuário

Exemplo:

```java
if (salario < 0) {
    throw new IllegalArgumentException("Salário não pode ser negativo!");
}
```

---

### 🔹 Validação de Dados

Foi implementada validação para evitar:

* Nome vazio
* Salário negativo

Exemplo:

```java
if (nome == null || nome.trim().isEmpty()) {
    throw new IllegalArgumentException("Nome não pode ser vazio!");
}
```

---

## 🗂️ Estrutura do Projeto

```
src/
 ├── model/
 │    ├── Funcionario.java
 │    ├── Desenvolvedor.java
 │
 ├── interfaces/
 │    ├── Bonus.java
 │
 ├── main/
 │    ├── Sistema.java
```

---

## 🚀 Funcionalidades

✔ Cadastro de funcionário
✔ Cálculo de salário
✔ Cálculo de bônus
✔ Validação de entrada de dados
✔ Tratamento de erros

---

## 🛠️ Tecnologias Utilizadas

* Java
* VS Code

---

## 📚 Aprendizados

Durante o desenvolvimento deste projeto, foi possível compreender na prática:

* A importância de organizar o código em pacotes
* Como utilizar herança e interfaces de forma correta
* Como tratar exceções para evitar falhas no sistema
* Como validar dados antes de processá-los
* Diferença entre código que funciona e código bem estruturado

---

## 🔥 Melhorias Futuras

* Implementar menu interativo
* Permitir cadastro de múltiplos funcionários
* Criar novas classes (Gerente, Estagiário)
* Persistência de dados (banco de dados)
* Transformar em API com Spring Boot

---

## 👨‍💻 Autor

Projeto desenvolvido para fins de estudo em Programação Orientada a Objetos.
