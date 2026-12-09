
# Sistema de Gerenciamento de Vendas em Java

## Sobre o projeto

Sistema de gerenciamento de vendas desenvolvido em Java,
com foco na aplicação prática da programação orientada
a objetos, regras de negócio e princípios SOLID.

O projeto faz parte da minha jornada de aprendizado para
atuar como Desenvolvedor Java Júnior.

## Funcionalidades

- Cadastro de produtos por meio de objetos.
- Validação dos atributos dos produtos.
- Controle de estoque.
- Validação da quantidade vendida.
- Cálculo do valor bruto da venda.
- Aplicação automática de descontos.
- Cálculo do valor final da venda.
- Atualização do estoque após a venda.
- Tratamento de exceções.
- Exibição das informações no console.

## Tecnologias utilizadas

- Java 21
- IntelliJ IDEA
- Git
- GitHub

## Conceitos aplicados

- Programação Orientada a Objetos (POO).
- Encapsulamento.
- Construtores.
- Getters e setters.
- Métodos, parâmetros e argumentos.
- Estruturas condicionais.
- Operadores lógicos.
- Tratamento de exceções com try/catch.
- Refatoração de código.
- Princípio da responsabilidade única (SRP).
- Delegação de responsabilidades entre classes.

## Estrutura do projeto

| Classe | Responsabilidade |
|---|---|
| Main | Execução da aplicação |
| Produto | Dados, validações, vendas e estoque |
| CalculadoraDesconto | Regras de cálculo de descontos |

## Regras de negócio

| Valor bruto da venda | Desconto |
|---|---|
| Abaixo de R$ 500,00 | 0% |
| De R$ 500,00 até R$ 999,99 | 10% |
| A partir de R$ 1.000,00 | 15% |

O sistema impede vendas com quantidade inválida
ou superior ao estoque disponível.

## SOLID e refatoração

Foi aplicado o princípio SRP
(Single Responsibility Principle), separando as
regras de desconto da classe Produto.

A classe CalculadoraDesconto passou a ser responsável
pelo cálculo dos descontos, facilitando a manutenção
e a organização do código.

Dessa forma, alterações nas porcentagens de desconto
podem ser realizadas sem modificar a classe Produto.

## Exemplo de execução

```text
Venda realizada com sucesso!
ID: 1
Nome: Teclado Gamer
Preço:R$ 150.0
Quantidade: 10
Valor Bruto:R$ 1500.0
Desconto:R$ 225.0
Total:R$ 1275.0
Estoque atual: 10
O sistema continua funcionando
```

## Como executar

1. Clone o repositório.
2. Abra o projeto no IntelliJ IDEA.
3. Configure o JDK 21.
4. Execute a classe Main.

## Melhorias futuras

- Utilização de BigDecimal para valores monetários.
- Implementação de interfaces para estratégias de desconto.
- Aplicação de outros princípios SOLID.
- Implementação de testes unitários.
- Integração com MySQL.
- Desenvolvimento de uma API REST com Spring Boot.

## Autor

**Murilo Bueno de Lima**

Estudante de Engenharia da Computação.

[GitHub](https://github.com/MuriloBueno15)
