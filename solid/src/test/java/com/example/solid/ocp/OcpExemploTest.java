package com.example.solid.ocp;

import com.example.solid.model.Produto;
import com.example.solid.model.TipoProduto;
import com.example.solid.ocp.after.CalculadoraDesconto;
import com.example.solid.ocp.after.DescontoAniversario;
import com.example.solid.ocp.after.DescontoBlackFriday;
import com.example.solid.ocp.after.DescontoVip;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class OcpExemploTest {

    private final Produto produto = new Produto(1L, "TV 55\"", new BigDecimal("4000.00"),
            "ELETRONICO", 15.0, TipoProduto.FISICO);

    // -------------------------------------------------------------------------
    // ANTES: para adicionar "ANIVERSARIO" seria preciso editar o switch
    // -------------------------------------------------------------------------

    @Test
    void antes_desconto_padrao_calculado_via_switch() {
        var calc = new com.example.solid.ocp.before.CalculadoraDesconto();
        BigDecimal desconto = calc.calcular(produto, "PADRAO");
        assertEquals(0, new BigDecimal("200").compareTo(desconto)); // 5% de 4000
    }

    @Test
    void antes_tipo_desconhecido_retorna_zero_e_novo_tipo_exige_editar_classe() {
        var calc = new com.example.solid.ocp.before.CalculadoraDesconto();
        BigDecimal desconto = calc.calcular(produto, "ANIVERSARIO");
        assertEquals(BigDecimal.ZERO, desconto); // não existe, retorna zero sem avisar
    }

    // -------------------------------------------------------------------------
    // DEPOIS: novo desconto = nova classe, sem tocar nas existentes
    // -------------------------------------------------------------------------

    @Test
    void depois_desconto_vip_aplicado_via_strategy() {
        var calc = new CalculadoraDesconto();
        BigDecimal desconto = calc.calcular(produto, new DescontoVip());
        assertEquals(0, new BigDecimal("800").compareTo(desconto)); // 20% de 4000
    }

    @Test
    void depois_desconto_blackfriday_aplicado_via_strategy() {
        var calc = new CalculadoraDesconto();
        BigDecimal desconto = calc.calcular(produto, new DescontoBlackFriday());
        assertEquals(0, new BigDecimal("1600").compareTo(desconto)); // 40% de 4000
    }

    @Test
    void depois_novo_desconto_aniversario_sem_modificar_nenhuma_classe_existente() {
        var calc = new CalculadoraDesconto();
        BigDecimal desconto = calc.calcular(produto, new DescontoAniversario());
        assertEquals(0, new BigDecimal("1000").compareTo(desconto)); // 25% de 4000
    }
}
