package com.example.solid.dip.after;

import com.example.solid.model.Produto;

import java.util.ArrayList;
import java.util.List;

/**
 * DIP APLICADO - Nova implementação adicionada SEM modificar o Service.
 *
 * Para trocar de MySQL para MongoDB basta injetar esta implementação —
 * CadastroProdutoService nunca sabe qual está sendo usada.
 */
public class ProdutoRepositoryMongo implements ProdutoRepository {

    private final List<Produto> colecao = new ArrayList<>();

    @Override
    public void salvar(Produto produto) {
        produto.setId((long) (colecao.size() + 1));
        colecao.add(produto);
        System.out.println("[MongoDB] Documento inserido: " + produto);
    }

    @Override
    public List<Produto> listarTodos() {
        return List.copyOf(colecao);
    }
}
