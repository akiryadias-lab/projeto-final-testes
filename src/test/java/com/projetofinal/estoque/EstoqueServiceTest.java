
package com.projetofinal.estoque;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class EstoqueServiceTest {

    private EstoqueService estoque;

    @BeforeEach
    void setUp() {
        estoque = new EstoqueService();

        Produto produto = new Produto(
                "Base líquida",
                new BigDecimal("35.00"),
                10
        );

        estoque.cadastrarProduto(produto);
    }

    @Test
    void deveCadastrarProduto() {
        Produto produto = new Produto(
                "Batom",
                new BigDecimal("15.00"),
                5
        );

        estoque.cadastrarProduto(produto);

        assertEquals(2, estoque.listarProdutos().size());
    }

    @Test
    void naoDeveCadastrarProdutoNulo() {
        assertThrows(IllegalArgumentException.class,
                () -> estoque.cadastrarProduto(null));
    }

    @Test
    void naoDeveCadastrarProdutoDuplicado() {
        Produto produto = new Produto(
                "Base líquida",
                new BigDecimal("40.00"),
                5
        );

        assertThrows(IllegalArgumentException.class,
                () -> estoque.cadastrarProduto(produto));
    }

    @Test
    void deveConsultarProdutoExistente() {
        Produto resultado = estoque.consultarProduto("Base líquida");

        assertNotNull(resultado);
        assertEquals("Base líquida", resultado.getNome());
    }

    @Test
    void naoDeveConsultarProdutoInexistente() {
        assertThrows(IllegalArgumentException.class,
                () -> estoque.consultarProduto("Rímel"));
    }

    @Test
    void naoDeveConsultarProdutoComNomeEmBranco() {
        assertThrows(IllegalArgumentException.class,
                () -> estoque.consultarProduto(" "));
    }

    @Test
    void naoDeveConsultarProdutoComNomeNulo() {
        assertThrows(IllegalArgumentException.class,
                () -> estoque.consultarProduto(null));
    }

    @Test
    void deveAdicionarEstoque() {
        estoque.adicionarEstoque("Base líquida", 5);

        assertEquals(15,
                estoque.consultarProduto("Base líquida").getQuantidade());
    }

    @Test
    void deveRegistrarVenda() {
        estoque.registrarVenda("Base líquida", 3);

        assertEquals(7,
                estoque.consultarProduto("Base líquida").getQuantidade());
    }

    @Test
    void naoDeveVenderMaisQueOEstoque() {
        assertThrows(IllegalArgumentException.class,
                () -> estoque.registrarVenda("Base líquida", 20));
    }

    @Test
    void deveListarProdutos() {
        assertEquals(1, estoque.listarProdutos().size());
    }

    @Test
    void naoDeveAdicionarQuantidadeZero() {
        assertThrows(IllegalArgumentException.class,
                () -> estoque.adicionarEstoque("Base líquida", 0));
    }

    @Test
    void naoDeveAdicionarQuantidadeNegativa() {
        assertThrows(IllegalArgumentException.class,
                () -> estoque.adicionarEstoque("Base líquida", -2));
    }

    @Test
    void naoDeveRegistrarVendaComQuantidadeZero() {
        assertThrows(IllegalArgumentException.class,
                () -> estoque.registrarVenda("Base líquida", 0));
    }

    @Test
    void naoDeveRegistrarVendaComQuantidadeNegativa() {
        assertThrows(IllegalArgumentException.class,
                () -> estoque.registrarVenda("Base líquida", -2));
    }

    @Test
    void listaRetornadaNaoDeveAlterarEstoqueOriginal() {
        var lista = estoque.listarProdutos();

        lista.clear();

        assertEquals(1, estoque.listarProdutos().size());
    }

    @Test
    void deveLancarExcecaoAoConsultarProdutoComEstoqueVazio() {
        EstoqueService estoqueVazio = new EstoqueService();

        assertThrows(IllegalArgumentException.class,
                () -> estoqueVazio.consultarProduto("Base líquida"));
    }

    // TESTE DE INTEGRAÇÃO ENTRE ESTOQUESERVICE E PRODUTO

    @Test
    void deveAtualizarEstoqueAoRegistrarVenda() {
        Produto produto = estoque.consultarProduto("Base líquida");

        estoque.registrarVenda("Base líquida", 4);

        assertEquals(6, produto.getQuantidade());

        assertEquals(6,
                estoque.consultarProduto("Base líquida").getQuantidade());
    }
}
