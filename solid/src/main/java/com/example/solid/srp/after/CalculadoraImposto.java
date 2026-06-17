package com.example.solid.srp.after;

import com.example.solid.model.Produto;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

/**
 * SRP APLICADO - Responsabilidade única: calcular e aplicar imposto ao produto.
 */
@Component
public class CalculadoraImposto {

    public BigDecimal calcularPrecoComImposto(Produto produto) {
        BigDecimal aliquota = switch (produto.getCategoria()) {
            case "ELETRONICO" -> new BigDecimal("0.15");
            case "ALIMENTO"   -> new BigDecimal("0.07");
            case "VESTUARIO"  -> new BigDecimal("0.12");
            default           -> new BigDecimal("0.10");
        };
        return produto.getPreco().multiply(BigDecimal.ONE.add(aliquota));
    }
}
