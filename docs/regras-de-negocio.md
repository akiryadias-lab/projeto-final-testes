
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
