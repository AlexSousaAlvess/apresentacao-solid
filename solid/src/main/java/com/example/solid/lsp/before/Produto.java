package com.example.solid.lsp.before;

import java.math.BigDecimal;

/**
 * PROBLEMA - Base para a violação do LSP (Liskov Substitution Principle)
 *
 * A classe abstrata define calcularFrete() como parte do contrato de TODO produto.
 * Isso força subclasses que não têm frete (ex.: ProdutoDigital) a quebrar o contrato.
 */
public abstract class Produto {

    protected Long id;
    protected String nome;
    protected BigDecimal preco;

    public Produto(Long id, String nome, BigDecimal preco) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
    }

    public Long getId() { return id; }
    public String getNome() { return nome; }
    public BigDecimal getPreco() { return preco; }

    // Contrato assumido pelo polimorfismo: todo Produto sabe calcular seu frete
    public abstract BigDecimal calcularFrete();
}
