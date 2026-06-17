package com.example.solid.lsp.before;

import java.math.BigDecimal;

/**
 * PROBLEMA - Violação do LSP
 *
 * ProdutoDigital herda de Produto mas NÃO pode cumprir o contrato de calcularFrete(),
 * pois produtos digitais não têm entrega física.
 *
 * Ao lançar UnsupportedOperationException, esta subclasse quebra o comportamento
 * esperado por qualquer código que trate ProdutoDigital como Produto.
 * Substituir Produto por ProdutoDigital causa falha em tempo de execução.
 */
public class ProdutoDigital extends Produto {

    public ProdutoDigital(Long id, String nome, BigDecimal preco) {
        super(id, nome, preco);
    }

    @Override
    public BigDecimal calcularFrete() {
        // Violação: lança exceção em vez de cumprir o contrato da superclasse
        throw new UnsupportedOperationException("Produto digital não possui frete!");
    }
}
