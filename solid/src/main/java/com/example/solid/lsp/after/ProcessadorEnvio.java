package com.example.solid.lsp.after;

import java.math.BigDecimal;
import java.util.List;

/**
 * LSP APLICADO - Código cliente seguro.
 *
 * Declara dependência de ProdutoEnviavel: o compilador garante que
 * nenhum ProdutoDigital entrará aqui. Nenhuma exceção em tempo de execução.
 */
public class ProcessadorEnvio {

    public BigDecimal calcularFreteTotal(List<ProdutoEnviavel> produtos) {
        BigDecimal total = BigDecimal.ZERO;
        for (ProdutoEnviavel produto : produtos) {
            // Seguro: todo ProdutoEnviavel GARANTE que calcularFrete() funciona
            total = total.add(produto.calcularFrete());
        }
        return total;
    }
}
