package com.example.solid.srp.after;

import com.example.solid.model.Produto;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

/**
 * SRP APLICADO - Responsabilidade única: persistir e recuperar produtos.
 */
@Repository
public class ProdutoRepository {

    private final List<Produto> bancoDeDados = new ArrayList<>();

    public void salvar(Produto produto) {
        produto.setId((long) (bancoDeDados.size() + 1));
        bancoDeDados.add(produto);
        System.out.println("Produto salvo: " + produto);
    }

    public List<Produto> listarTodos() {
        return List.copyOf(bancoDeDados);
    }
}
