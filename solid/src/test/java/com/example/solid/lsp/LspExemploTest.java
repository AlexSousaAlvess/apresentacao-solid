package com.example.solid.lsp;

import com.example.solid.lsp.after.ProcessadorEnvio;
import com.example.solid.lsp.after.ProdutoDigital;
import com.example.solid.lsp.after.ProdutoEnviavel;
import com.example.solid.lsp.after.ProdutoFisico;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class LspExemploTest {

    // -------------------------------------------------------------------------
    // ANTES: ProdutoDigital quebra o contrato de Produto em tempo de execução
    // -------------------------------------------------------------------------

    @Test
    void antes_produto_digital_quebra_contrato_com_excecao_em_runtime() {
        var processador = new com.example.solid.lsp.before.ProcessadorEnvio();

        List<com.example.solid.lsp.before.Produto> produtos = List.of(
                new com.example.solid.lsp.before.ProdutoFisico(1L, "Mesa", new BigDecimal("500"), 10.0),
                new com.example.solid.lsp.before.ProdutoDigital(2L, "Curso Online", new BigDecimal("200"))
        );

        // O compilador não detecta o problema — explode em runtime
        assertThrows(UnsupportedOperationException.class,
                () -> processador.calcularFreteTotal(produtos));
    }

    // -------------------------------------------------------------------------
    // DEPOIS: o tipo garante em compile-time que só ProdutoEnviavel entra no frete
    // -------------------------------------------------------------------------

    @Test
    void depois_processar_somente_produtos_fisicos_e_seguro() {
        var processador = new ProcessadorEnvio();

        // ProdutoDigital NÃO pode entrar aqui — o compilador rejeita
        List<ProdutoEnviavel> produtos = List.of(
                new ProdutoFisico(1L, "Mesa", new BigDecimal("500"), 10.0),
                new ProdutoFisico(2L, "Cadeira", new BigDecimal("300"), 5.0)
        );

        BigDecimal total = processador.calcularFreteTotal(produtos);

        // Mesa: 10kg * 5 = 50, Cadeira: 5kg * 5 = 25 → total = 75
        assertEquals(BigDecimal.valueOf(75.0), total);
    }

    @Test
    void depois_produto_digital_existe_como_produto_mas_nunca_e_tratado_como_enviavel() {
        ProdutoDigital digital = new ProdutoDigital(1L, "E-book Java", new BigDecimal("49.90"));

        // Produto digital pode ser usado em contextos que só precisam de Produto
        assertEquals("E-book Java", digital.getNome());
        assertEquals(new BigDecimal("49.90"), digital.getPreco());

        // Mas não é um ProdutoEnviavel — o cast revelaria a intenção errada
        assertFalse(digital instanceof ProdutoEnviavel);
    }
}
