package com.example.solid.lsp.after;

import java.math.BigDecimal;

/**
 * LSP APLICADO - Contrato base de todo produto.
 *
 * Contém apenas o que TODO produto tem em comum.
 * Não menciona frete, pois nem todos os produtos têm entrega física.
 */
public interface Produto {

    Long getId();
    String getNome();
    BigDecimal getPreco();
}
