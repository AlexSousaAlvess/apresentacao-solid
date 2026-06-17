package com.example.solid.model;

import java.math.BigDecimal;

public class Produto {

    private Long id;
    private String nome;
    private BigDecimal preco;
    private String categoria;
    private Double pesoKg;
    private TipoProduto tipo;

    public Produto() {}

    public Produto(Long id, String nome, BigDecimal preco, String categoria, Double pesoKg, TipoProduto tipo) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
        this.categoria = categoria;
        this.pesoKg = pesoKg;
        this.tipo = tipo;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public BigDecimal getPreco() { return preco; }
    public void setPreco(BigDecimal preco) { this.preco = preco; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public Double getPesoKg() { return pesoKg; }
    public void setPesoKg(Double pesoKg) { this.pesoKg = pesoKg; }

    public TipoProduto getTipo() { return tipo; }
    public void setTipo(TipoProduto tipo) { this.tipo = tipo; }

    @Override
    public String toString() {
        return "Produto{id=%d, nome='%s', preco=%s, categoria='%s', tipo=%s}"
                .formatted(id, nome, preco, categoria, tipo);
    }
}
