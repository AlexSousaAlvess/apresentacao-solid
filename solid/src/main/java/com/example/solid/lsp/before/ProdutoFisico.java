package com.example.solid.lsp.before;

import java.math.BigDecimal;

public class ProdutoFisico extends Produto {

    private final Double pesoKg;

    public ProdutoFisico(Long id, String nome, BigDecimal preco, Double pesoKg) {
        super(id, nome, preco);
        this.pesoKg = pesoKg;
    }

    @Override
    public BigDecimal calcularFrete() {
        // R$ 5,00 por kg
        return BigDecimal.valueOf(pesoKg * 5.0);
    }
}
