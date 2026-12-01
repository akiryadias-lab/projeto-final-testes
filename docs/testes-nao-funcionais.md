
# Testes Não Funcionais e Segurança
## Projeto: Sistema de Controle de Estoque

### 1. Desempenho

**Característica:** Desempenho.

**Risco ou preocupação:**
Consultas demoradas podem prejudicar a utilização do sistema, principalmente quando houver muitos produtos cadastrados.

**O que será observado:**
O tempo necessário para consultar um produto pelo nome.

**Critério de aceitação:**
A consulta deverá ser realizada em até 1 segundo no cenário de teste definido, com uma lista de até 1.000 produtos.

### 2. Segurança e uso indevido

**Característica:** Segurança e validação de entradas.

**Risco ou preocupação:**
O sistema pode receber dados inválidos ou operações indevidas que comprometam o controle do estoque.

**O que será observado:**
A rejeição de operações com informações inválidas, como:
- Nome de produto nulo ou vazio.
- Quantidade negativa.
- Tentativa de venda superior à quantidade disponível.
- Cadastro de produto nulo.

**Critério de aceitação:**
O sistema deverá rejeitar essas operações por meio de exceções, sem alterar indevidamente os dados do estoque.

### 3. Conclusão

Os aspectos de desempenho e segurança foram considerados para avaliar a qualidade do Sistema de Controle de Estoque além de suas funcionalidades principais.

Os critérios definidos permitem estabelecer condições verificáveis para avaliar o comportamento esperado do sistema.

# Regras de Negócio
## Sistema de Controle de Estoque

### 1. Cadastro de produtos
O sistema deve permitir cadastrar produtos com nome, preço e quantidade inicial.

Regras:
- O nome é obrigatório.
- O preço deve ser maior que zero.
- A quantidade inicial não pode ser negativa.
- Não é permitido cadastrar produtos duplicados.

### 2. Consulta de produtos
O sistema deve permitir consultar produtos pelo nome.

Regras:
- O nome informado não pode ser nulo ou vazio.
- A consulta deve retornar o produto cadastrado.
- Caso o produto não exista, o sistema deve lançar uma exceção.

### 3. Entrada de estoque
O sistema deve permitir adicionar unidades aos produtos cadastrados.

Regras:
- A quantidade adicionada deve ser maior que zero.
- O estoque deve ser atualizado após a operação.

### 4. Registro de vendas
O sistema deve permitir registrar vendas de produtos.

Regras:
- A quantidade vendida deve ser maior que zero.
- Não é permitido vender quantidade superior ao estoque disponível.
- O estoque deve ser atualizado após a venda.

### 5. Listagem de produtos
O sistema deve permitir listar os produtos cadastrados sem permitir que alterações na lista retornada modifiquem a lista original do estoque.
