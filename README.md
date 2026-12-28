# Primeiros Passos em POO

Primeiros exercícios de classes e objetos em Java: atributos, construtores, métodos e encapsulamento.

![Java](https://img.shields.io/badge/Java-17%2B-orange)

## Contexto

Exercícios da disciplina **Programação Orientada a Objetos I** do curso de Ciência da Computação do IFC Campus Rio do Sul. Cada pasta é um exercício independente (um projeto do IntelliJ IDEA) com uma classe de domínio e uma classe `Main` que a usa.

## Exercícios

| Nº | Pasta | Classes | O que faz |
|---|---|---|---|
| 1 | `1- NomeSobrenome/` | `pessoa`, `Main` | Lê nome e sobrenome e mostra o nome completo |
| 2 | `2 - intervalo/` | `IntervaloNumerico` (em `intervalo.java`), `Main` | Lê dois números e lista os inteiros entre eles; inverte a ordem se vierem trocados |
| 3 | `3- calculadora/` | `Calculadora`, `Main` | Soma, subtração, multiplicação e divisão de dois números (avisa divisão por zero) |
| 4 | `4 - SalarioHr/` | `FolhaDePagamento`, `Main` | Salário bruto por hora, descontos de IR (11%), INSS (8%) e sindicato (5%) e salário líquido |
| 5 | `5- Lanchonete/` | `Itempedido`, `Produto`, `Pedido`, `Main` | Cardápio com códigos 100 a 105; lê código e quantidade até digitar 0 e mostra o total do pedido |
| 6 | `6- quadrado/` | `Quadrado`, `Main` | Quadrado com lado alterável e cálculo de área |
| 7 | `7- Pessoa/` | `Pessoa`, `Main` | Pessoa com nome, idade, peso e altura; métodos `envelhecer`, `engordar`, `emagrecer` e `crescer` |
| 8 | `8 - Banco/` | `ContaBancaria`, `Main` | Conta com depósito e saque validados (sem saldo negativo) |
| 9 | `9-Televisor/` | `Televisor`, `Main` | Menu para mudar canal (1 a 100) e volume (0 a 50), respeitando os limites |
| 10 | `10-PostoGasolina/` | `BombaCombustivel`, `Main` | Bomba que abastece por valor ou por litro e permite alterar preço, tipo e estoque |

Em `5- Lanchonete/`, as classes `Produto` e `Pedido` foram criadas mas não são usadas pelo `Main` (`Pedido` está vazia).

## Pré-requisitos

- JDK 17 ou superior (testado com JDK 21)

## Como rodar

Pelo terminal, a partir da pasta do exercício (as aspas são necessárias porque os nomes têm espaços):

```bash
cd "3- calculadora"
javac -encoding UTF-8 -d out src/*.java
java -cp out Main
```

No IntelliJ IDEA: **File > Open** na pasta do exercício, marque `src` como *Sources Root* (se ele não detectar sozinho) e rode a classe `Main`.

## Estrutura

```
<n>-<Exercicio>/
└── src/
    ├── Main.java        # ponto de entrada
    └── <Classe>.java    # classe de domínio do exercício
```

## Status e próximos passos

Concluído (exercícios de aula). Ideias de melhoria:

- Tratar entrada inválida (letras onde se espera número) com `try/catch` de `InputMismatchException`
- Testes JUnit para as classes de domínio (`Calculadora`, `FolhaDePagamento`, `ContaBancaria`, `Televisor`)

## Autoria

Desenvolvido por [Geovana Blasius](https://github.com/GeovanaBlasius) · Ciência da Computação, IFC Campus Rio do Sul
