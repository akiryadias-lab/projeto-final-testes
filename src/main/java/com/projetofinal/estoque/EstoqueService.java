
package com.projetofinal.estoque;

import java.util.ArrayList;
import java.util.List;

public class EstoqueService {

    // Lista de produtos cadastrados
    private List<Produto> produtos = new ArrayList<>();

    // Cadastrar produto
    public void cadastrarProduto(Produto produto) {

        if (produto == null) {
            throw new IllegalArgumentException(
                    "O produto não pode ser nulo."
            );
        }

        for (Produto p : produtos) {
            if (p.getNome().equalsIgnoreCase(produto.getNome())) {
                throw new IllegalArgumentException(
                        "Produto já cadastrado."
                );
            }
        }

        produtos.add(produto);
    }

    // Consultar produto pelo nome
    public Produto consultarProduto(String nome) {

        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException(
                    "O nome do produto é obrigatório."
            );
        }

        for (Produto produto : produtos) {
            if (produto.getNome().equalsIgnoreCase(nome)) {
                return produto;
            }
        }

        throw new IllegalArgumentException(
                "Produto não encontrado."
        );
    }

    // Adicionar produtos ao estoque
    public void adicionarEstoque(String nome, int quantidade) {

        Produto produto = consultarProduto(nome);

        produto.adicionarQuantidade(quantidade);
    }

    // Registrar venda
    public void registrarVenda(String nome, int quantidade) {

        Produto produto = consultarProduto(nome);

        produto.removerQuantidade(quantidade);
    }

    // Listar todos os produtos
    public List<Produto> listarProdutos() {
        return new ArrayList<>(produtos);
    }
}
