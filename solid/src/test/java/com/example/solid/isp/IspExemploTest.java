package com.example.solid.isp;

import com.example.solid.isp.after.ProdutoRepositorySimples;
import com.example.solid.isp.before.GerenciadorProdutoSimples;
import com.example.solid.model.Produto;
import com.example.solid.model.TipoProduto;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class IspExemploTest {

    private Produto criarProduto() {
        return new Produto(1L, "Tênis", new BigDecimal("299.90"), "VESTUARIO", 0.8, TipoProduto.FISICO);
    }

    // -------------------------------------------------------------------------
    // ANTES: implementação simples é forçada a ter métodos inúteis
    // -------------------------------------------------------------------------

    @Test
    void antes_repositorio_simples_forcado_a_ter_metodos_que_nao_suporta() {
        var gerenciador = new GerenciadorProdutoSimples();

        // CRUD funciona normalmente
        gerenciador.salvar(criarProduto());
        assertEquals(1, gerenciador.listarTodos().size());

        // Mas métodos de relatório/ERP explodem — e o compilador não avisou
        assertThrows(UnsupportedOperationException.class, gerenciador::gerarRelatorioEstoque);
        assertThrows(UnsupportedOperationException.class, gerenciador::exportarParaExcel);
        assertThrows(UnsupportedOperationException.class,
                () -> gerenciador.integrarComErp(criarProduto()));
    }

    // -------------------------------------------------------------------------
    // DEPOIS: cada classe implementa apenas o que faz sentido para ela
    // -------------------------------------------------------------------------

    @Test
    void depois_repositorio_simples_implementa_somente_o_que_precisa() {
        var repositorio = new ProdutoRepositorySimples();

        repositorio.salvar(criarProduto());

        assertEquals(1, repositorio.listarTodos().size());
        assertNotNull(repositorio.buscarPorId(1L));

        // Não há nenhum método desnecessário — a interface é enxuta
    }
}
