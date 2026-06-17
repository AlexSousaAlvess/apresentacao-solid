package com.example.solid.dip.before;

import com.example.solid.model.Produto;

import java.util.ArrayList;
import java.util.List;

/**
 * Implementação concreta de persistência MySQL (simulada).
 * No cenário "antes", o Service depende diretamente desta classe.
 */
public class ProdutoRepositoryMySql {

    private final List<Produto> tabela = new ArrayList<>();

    public void salvar(Produto produto) {
        produto.setId((long) (tabela.size() + 1));
        tabela.add(produto);
        System.out.println("[MySQL] Produto inserido: " + produto);
    }

    public List<Produto> listarTodos() {
        return List.copyOf(tabela);
    }
}
