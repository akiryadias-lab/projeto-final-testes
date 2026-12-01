# Sistema de Controle de Estoque

Projeto desenvolvido como trabalho final da disciplina de Testes de Software.

## Objetivo

Desenvolver um sistema simples de controle de estoque, aplicando técnicas de teste de software para verificar o funcionamento das regras de negócio.

## Tecnologias utilizadas

- Java 21
- Maven
- JUnit 5
- JaCoCo
- Git e GitHub

## Funcionalidades

- Cadastro de produtos.
- Consulta de produtos pelo nome.
- Adição de produtos ao estoque.
- Registro de vendas.
- Listagem de produtos cadastrados.

## Regras de negócio

- O nome do produto é obrigatório.
- O preço deve ser maior que zero.
- A quantidade inicial não pode ser negativa.
- Não é permitido cadastrar produtos duplicados.
- Não é permitido vender quantidade superior ao estoque disponível.

## Testes de software

O projeto possui testes unitários utilizando JUnit 5, contemplando entradas válidas, inválidas e situações de limite.

A cobertura de código é analisada com JaCoCo.

## Documentação

Os documentos das regras de negócio e dos testes não funcionais estão disponíveis na pasta `docs`.

## Como executar os testes

Com o Maven instalado, execute:

```bash
mvn clean test
```

Para gerar o relatório de cobertura:

```bash
mvn jacoco:report
```

O relatório será gerado em `target/site/jacoco/index.html`.

## Autoria

Projeto acadêmico — Técnico Subsequente em Informática.