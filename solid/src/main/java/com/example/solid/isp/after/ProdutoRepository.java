package com.example.solid.isp.after;

import com.example.solid.model.Produto;

import java.util.List;

/**
 * ISP APLICADO - Interface coesa: apenas operações de CRUD.
 *
 * Qualquer repositório simples implementa só isso,
 * sem ser forçado a saber de relatório ou ERP.
 */
public interface ProdutoRepository {

    void salvar(Produto produto);
    Produto buscarPorId(Long id);
    List<Produto> listarTodos();
}
