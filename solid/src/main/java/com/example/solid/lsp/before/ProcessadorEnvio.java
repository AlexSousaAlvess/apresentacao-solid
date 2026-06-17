package com.example.solid.lsp.before;

import java.math.BigDecimal;
import java.util.List;

/**
 * PROBLEMA - Código cliente que sofre com a violação do LSP.
 *
 * Este método recebe qualquer lista de Produto e chama calcularFrete().
 * Se a lista contiver um ProdutoDigital, a execução explode com
 * UnsupportedOperationException — e o compilador não consegue nos avisar.
 */
public class ProcessadorEnvio {

    public BigDecimal calcularFreteTotal(List<Produto> produtos) {
        BigDecimal total = BigDecimal.ZERO;
        for (Produto produto : produtos) {
            // PERIGO: vai lançar UnsupportedOperationException se vier ProdutoDigital
            total = total.add(produto.calcularFrete());
        }
        return total;
    }
}
