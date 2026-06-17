package com.example.solid.lsp.after;

import java.math.BigDecimal;

/**
 * LSP APLICADO - Extensão do contrato para produtos com entrega física.
 *
 * Apenas quem realmente sabe calcular frete implementa esta interface.
 * Código que precisa de frete declara dependência de ProdutoEnviavel,
 * não de Produto — tornando a substituição sempre segura.
 */
public interface ProdutoEnviavel extends Produto {

    BigDecimal calcularFrete();
}
