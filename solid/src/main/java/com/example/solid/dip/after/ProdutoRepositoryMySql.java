package com.example.solid.dip.after;

import com.example.solid.model.Produto;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

/**
 * DIP APLICADO - Detalhe (implementação concreta) que depende da abstração.
 */
@Repository
public class ProdutoRepositoryMySql implements ProdutoRepository {

    private final List<Produto> tabela = new ArrayList<>();

    @Override
    public void salvar(Produto produto) {
        produto.setId((long) (tabela.size() + 1));
        tabela.add(produto);
        System.out.println("[MySQL] Produto inserido: " + produto);
    }

    @Override
    public List<Produto> listarTodos() {
        return List.copyOf(tabela);
    }
}
