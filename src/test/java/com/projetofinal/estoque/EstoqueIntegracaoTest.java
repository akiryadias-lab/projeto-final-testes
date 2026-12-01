
package com.projetofinal.estoque;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class EstoqueIntegracaoTest {

    @Test
    void deveCadastrarProdutoERegistrarVendaAtualizandoEstoque() {

        // Arrange
        EstoqueService estoque = new EstoqueService();

        Produto produto = new Produto(
                "Base líquida",
                new BigDecimal("35.00"),
                10
        );

        // Act
        estoque.cadastrarProduto(produto);
        estoque.registrarVenda("Base líquida", 3);

        // Assert
        Produto produtoConsultado = estoque.consultarProduto("Base líquida");

        assertEquals(7, produtoConsultado.getQuantidade());
    }
}
