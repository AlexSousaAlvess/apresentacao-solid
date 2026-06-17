package com.example.solid.ocp.after;

import com.example.solid.model.Produto;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

/**
 * OCP APLICADO - Novo tipo de desconto adicionado SEM modificar nenhuma classe existente.
 * Basta criar esta implementação e o sistema já a suporta.
 */
@Component
public class DescontoAniversario implements DescontoStrategy {

    @Override
    public BigDecimal calcular(Produto produto) {
        return produto.getPreco().multiply(new BigDecimal("0.25"));
    }
}
