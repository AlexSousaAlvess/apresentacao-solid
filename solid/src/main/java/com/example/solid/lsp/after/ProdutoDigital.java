package com.example.solid.lsp.after;

import java.math.BigDecimal;

/**
 * LSP APLICADO - Implementa apenas Produto, sem fingir que tem frete.
 *
 * ProdutoDigital pode substituir Produto em qualquer contexto sem surpresas.
 * Nunca aparece em listas de ProdutoEnviavel — o tipo garante isso em tempo de compilação.
 */
public class ProdutoDigital implements Produto {

    private final Long id;
    private final String nome;
    private final BigDecimal preco;

    public ProdutoDigital(Long id, String nome, BigDecimal preco) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
    }

    @Override
    public Long getId() { return id; }

    @Override
    public String getNome() { return nome; }

    @Override
    public BigDecimal getPreco() { return preco; }
}
