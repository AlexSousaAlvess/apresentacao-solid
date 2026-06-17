package com.example.solid.ocp.after;

import com.example.solid.model.Produto;

import java.math.BigDecimal;

/**
 * OCP APLICADO - Abstração que representa uma estratégia de desconto.
 *
 * Para adicionar um novo tipo de desconto, basta criar uma nova implementação
 * desta interface — sem modificar nenhuma classe existente.
 */
public interface DescontoStrategy {

    BigDecimal calcular(Produto produto);
}
