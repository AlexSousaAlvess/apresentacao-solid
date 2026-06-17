package com.example.solid.ocp.after;

import com.example.solid.model.Produto;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

/**
 * OCP APLICADO - Fechada para modificação, aberta para extensão.
 *
 * Esta classe nunca precisa mudar para suportar novos descontos.
 * Recebe a estratégia via parâmetro — quem chama decide qual aplicar.
 */
@Component
public class CalculadoraDesconto {

    public BigDecimal calcular(Produto produto, DescontoStrategy strategy) {
        return strategy.calcular(produto);
    }
}
