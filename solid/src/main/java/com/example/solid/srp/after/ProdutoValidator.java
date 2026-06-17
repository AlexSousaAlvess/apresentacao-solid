package com.example.solid.srp.after;

import com.example.solid.model.Produto;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

/**
 * SRP APLICADO - Responsabilidade única: validar dados do produto.
 */
@Component
public class ProdutoValidator {

    public void validar(Produto produto) {
        if (produto.getNome() == null || produto.getNome().isBlank()) {
            throw new IllegalArgumentException("Nome do produto é obrigatório");
        }
        if (produto.getPreco() == null || produto.getPreco().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Preço deve ser maior que zero");
        }
        if (produto.getCategoria() == null || produto.getCategoria().isBlank()) {
            throw new IllegalArgumentException("Categoria é obrigatória");
        }
    }
}
