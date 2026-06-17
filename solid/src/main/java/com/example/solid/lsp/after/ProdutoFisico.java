package com.example.solid.lsp.after;

import java.math.BigDecimal;

/**
 * LSP APLICADO - Cumpre o contrato completo de ProdutoEnviavel sem surpresas.
 */
public class ProdutoFisico implements ProdutoEnviavel {

    private final Long id;
    private final String nome;
    private final BigDecimal preco;
    private final Double pesoKg;

    public ProdutoFisico(Long id, String nome, BigDecimal preco, Double pesoKg) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
        this.pesoKg = pesoKg;
    }

    @Override
    public Long getId() { return id; }

    @Override
    public String getNome() { return nome; }

    @Override
    public BigDecimal getPreco() { return preco; }

    @Override
    public BigDecimal calcularFrete() {
        return BigDecimal.valueOf(pesoKg * 5.0);
    }
}
