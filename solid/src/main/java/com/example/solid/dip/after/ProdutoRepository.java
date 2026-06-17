package com.example.solid.dip.after;

import com.example.solid.model.Produto;

import java.util.List;

/**
 * DIP APLICADO - Abstração (módulo de alto nível depende disso, não de detalhes).
 *
 * Tanto o Service (alto nível) quanto as implementações concretas (baixo nível)
 * dependem desta interface — nunca um do outro diretamente.
 */
public interface ProdutoRepository {

    void salvar(Produto produto);
    List<Produto> listarTodos();
}
