
package com.projetofinal.estoque;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class ProdutoTest {

    @Test
    void deveCriarProdutoComDadosValidos() {
        Produto produto = new Produto(
                "Base líquida",
                new BigDecimal("35.00"),
                10
        );

        assertEquals("Base líquida", produto.getNome());
        assertEquals(new BigDecimal("35.00"), produto.getPreco());
        assertEquals(10, produto.getQuantidade());
    }

    @Test
    void naoDeveCriarProdutoComNomeNulo() {
        assertThrows(IllegalArgumentException.class,
                () -> new Produto(null, new BigDecimal("35.00"), 10));
    }

    @Test
    void naoDeveCriarProdutoComNomeVazio() {
        assertThrows(IllegalArgumentException.class,
                () -> new Produto("", new BigDecimal("35.00"), 10));
    }

    @Test
    void naoDeveCriarProdutoComNomeEmBranco() {
        assertThrows(IllegalArgumentException.class,
                () -> new Produto("   ", new BigDecimal("35.00"), 10));
    }

    @Test
    void naoDeveCriarProdutoComPrecoNulo() {
        assertThrows(IllegalArgumentException.class,
                () -> new Produto("Base líquida", null, 10));
    }

    @Test
    void naoDeveCriarProdutoComPrecoZero() {
        assertThrows(IllegalArgumentException.class,
                () -> new Produto("Base líquida", BigDecimal.ZERO, 10));
    }

    @Test
    void naoDeveCriarProdutoComPrecoNegativo() {
        assertThrows(IllegalArgumentException.class,
                () -> new Produto("Base líquida", new BigDecimal("-10.00"), 10));
    }

    @Test
    void naoDeveCriarProdutoComQuantidadeNegativa() {
        assertThrows(IllegalArgumentException.class,
                () -> new Produto("Base líquida", new BigDecimal("35.00"), -1));
    }

    @Test
    void deveAdicionarQuantidadeAoEstoque() {
        Produto produto = new Produto(
                "Base líquida",
                new BigDecimal("35.00"),
                10
        );

        produto.adicionarQuantidade(5);

        assertEquals(15, produto.getQuantidade());
    }

    @Test
    void naoDeveAdicionarQuantidadeZero() {
        Produto produto = new Produto(
                "Base líquida",
                new BigDecimal("35.00"),
                10
        );

        assertThrows(IllegalArgumentException.class,
                () -> produto.adicionarQuantidade(0));
    }

    @Test
    void naoDeveAdicionarQuantidadeNegativa() {
        Produto produto = new Produto(
                "Base líquida",
                new BigDecimal("35.00"),
                10
        );

        assertThrows(IllegalArgumentException.class,
                () -> produto.adicionarQuantidade(-1));
    }

    @Test
    void deveRemoverQuantidadeDoEstoque() {
        Produto produto = new Produto(
                "Base líquida",
                new BigDecimal("35.00"),
                10
        );

        produto.removerQuantidade(3);

        assertEquals(7, produto.getQuantidade());
    }

    @Test
    void naoDeveRemoverQuantidadeZero() {
        Produto produto = new Produto(
                "Base líquida",
                new BigDecimal("35.00"),
                10
        );

        assertThrows(IllegalArgumentException.class,
                () -> produto.removerQuantidade(0));
    }

    @Test
    void naoDeveRemoverQuantidadeNegativa() {
        Produto produto = new Produto(
                "Base líquida",
                new BigDecimal("35.00"),
                10
        );

        assertThrows(IllegalArgumentException.class,
                () -> produto.removerQuantidade(-1));
    }

    @Test
    void naoDeveRemoverQuantidadeMaiorQueOEstoque() {
        Produto produto = new Produto(
                "Base líquida",
                new BigDecimal("35.00"),
                10
        );

        assertThrows(IllegalArgumentException.class,
                () -> produto.removerQuantidade(15));
    }

    // TESTE PARAMETRIZADO

    @ParameterizedTest
    @ValueSource(ints = {0, -1})
    void naoDeveAdicionarQuantidadeZeroOuNegativa(int quantidade) {

        Produto produto = new Produto(
                "Base líquida",
                new BigDecimal("35.00"),
                10
        );

        assertThrows(IllegalArgumentException.class,
                () -> produto.adicionarQuantidade(quantidade));
    }
}
