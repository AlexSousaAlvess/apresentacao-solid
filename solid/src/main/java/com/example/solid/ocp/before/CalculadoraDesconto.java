package com.example.solid.ocp.before;

import com.example.solid.model.Produto;

import java.math.BigDecimal;

/**
 * PROBLEMA - Violação do OCP (Open/Closed Principle)
 *
 * Esta classe está ABERTA para modificação sempre que um novo tipo de desconto surgir.
 * Para adicionar "Desconto Black Friday" ou "Desconto Aniversário", é necessário
 * editar este switch/case — arriscando quebrar os descontos já existentes e
 * violando o princípio de que classes devem estar FECHADAS para modificação.
 */
public class CalculadoraDesconto {

    public BigDecimal calcular(Produto produto, String tipoDesconto) {
        return switch (tipoDesconto) {
            case "PADRAO" -> produto.getPreco().multiply(new BigDecimal("0.05"));

            case "VIP"    -> produto.getPreco().multiply(new BigDecimal("0.20"));

            case "BLACKFRIDAY" -> produto.getPreco().multiply(new BigDecimal("0.40"));

            // Para adicionar "ANIVERSARIO" seria necessário abrir esta classe e editar aqui.
            // Cada mudança aqui pode impactar os outros cases já testados.

            default -> BigDecimal.ZERO;
        };
    }
}
