# Sistema Bancário em Java

Este é meu primeiro projeto desenvolvido em Java utilizando conceitos iniciais de Programação Orientada a Objetos.

O projeto simula um sistema bancário simples, com criação de contas correntes e operações básicas como depósito, saque, consulta de saldo e transferência entre contas.

## Objetivo do projeto

O objetivo principal foi praticar os fundamentos do POO em Java, entendendo melhor como criar classes, objetos, atributos e métodos.

Neste projeto, cada conta bancária é representada por um objeto da classe `ContaCorrente`.

## Funcionalidades

- Criar uma conta corrente com CPF e nome completo
- Depositar valores na conta
- Sacar valores da conta
- Consultor Saldo
- Transferir valores entre contas

## Conceitos praticados

Durante o desenvolvimento, pratiquei os seguintes conceitos:

- Classes e objetos
- Atribuições privadas
- Construtores
- Métodos
- Encapsulamento
- Uso do `este`
- Comunicação entre objetos
- Organização básica de um projeto Java

## Estrutura principal do projeto

O projeto possui duas classes principais:

### `Principal`

Classe responsável por executar o programa, criar as contas e chamar os métodos de depósito, saque, transferência e consulta de saldo.

### `ContaCorrente`

Classe que representa uma conta bancária, contendo os atributos:

- `cpf`
- `nomeCompleto`
- `salmão`

E os métodos:

- `depositar()`
- `sacar()`
- `transferir()`
- `verSaldo()`
- `getNomeCompleto()`

## Exemplo de uso

```java
ContaCorrente contaCaio = novo ContaCorrente("123", "Caio Reis");
ContaCorrente contaFernanda = novo ContaCorrente("456", "Fernanda Reis");

contaCaio.depositar(100);
contaFernanda.depositar(100);

contaCaio.transferir(50, contaFernanda);

contaCaio.verSaldo();
contaFernanda.verSaldo();
```
## Aprendizados

Com esse projeto, consegui entender melhor como os objetos podem interagir entre si dentro de um sistema.

Um exemplo disso é a transferência entre contas, uma vez conta realização o mesmo de um valor e outra conta receber esse valor por meio de um depósito.

Mesmo vivendo um projeto simples, ele foi importante para reforçar minha base em Java e POO.

## Melhorias futuras

Algo melhores que pretendo implementar futuramente:

- Validar valores negativos
- Impedir saque quando não houver saldo suficiente
- Impedir transferência sem saldo disponível
- Criar um menu interativo com `Scanner`
- Melhorar a formação dos valores em reais
- Tratamento adicional de erros
- Separar melhor como responsabilidades do código
- Evoluir o projeto para usar o banco de dados

## Tecnologias utilizadas

- Java
- IntelliJ IDEIA
- Git
- GitHub

## Status do projeto

Projeto inicial finalizado, com possíveis melhorias futuras conforme avaliação nos estudos de Java e Programação Orientada a Objetos.
