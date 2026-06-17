package com.example.solid.srp;

import com.example.solid.model.Produto;
import com.example.solid.model.TipoProduto;
import com.example.solid.srp.after.CalculadoraImposto;
import com.example.solid.srp.after.ProdutoValidator;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class SrpExemploTest {

    // -------------------------------------------------------------------------
    // ANTES: qualquer mudança (imposto, email, validação) abre a mesma classe
    // -------------------------------------------------------------------------

    @Test
    void antes_servico_god_class_valida_calcula_persiste_e_notifica() {
        var service = new com.example.solid.srp.before.CadastroProdutoService();
        Produto produto = new Produto(null, "Notebook", new BigDecimal("3000.00"), "ELETRONICO", 2.0, TipoProduto.FISICO);

        // Uma única chamada mistura validação + imposto + persistência + email
        assertDoesNotThrow(() -> service.cadastrar(produto));
        assertEquals(1, service.listarTodos().size());
    }

    @Test
    void antes_servico_god_class_lanca_excecao_se_nome_vazio() {
        var service = new com.example.solid.srp.before.CadastroProdutoService();
        Produto invalido = new Produto(null, "", new BigDecimal("100.00"), "ELETRONICO", null, TipoProduto.FISICO);

        assertThrows(IllegalArgumentException.class, () -> service.cadastrar(invalido));
    }

    // -------------------------------------------------------------------------
    // DEPOIS: cada classe tem uma única responsabilidade — testada isoladamente
    // -------------------------------------------------------------------------

    @Test
    void depois_validator_pode_ser_testado_de_forma_isolada() {
        var validator = new ProdutoValidator();
        Produto invalido = new Produto(null, null, new BigDecimal("100.00"), "ELETRONICO", null, TipoProduto.FISICO);

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class, () -> validator.validar(invalido));
        assertEquals("Nome do produto é obrigatório", ex.getMessage());
    }

    @Test
    void depois_calculadora_imposto_pode_ser_testada_de_forma_isolada() {
        var calculadora = new CalculadoraImposto();
        Produto produto = new Produto(null, "Celular", new BigDecimal("1000.00"), "ELETRONICO", null, TipoProduto.FISICO);

        BigDecimal precoFinal = calculadora.calcularPrecoComImposto(produto);

        // 1000 + 15% = 1150
        assertEquals(0, new BigDecimal("1150").compareTo(precoFinal));
    }
}
