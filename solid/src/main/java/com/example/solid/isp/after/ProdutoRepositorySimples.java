package com.example.solid.isp.after;

import com.example.solid.model.Produto;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

/**
 * ISP APLICADO - Implementa SOMENTE ProdutoRepository.
 *
 * Sem métodos vazios, sem UnsupportedOperationException.
 * A classe faz exatamente o que promete — nada mais.
 */
@Repository("ispProdutoRepositorySimples")
public class ProdutoRepositorySimples implements ProdutoRepository {

    private final List<Produto> repositorio = new ArrayList<>();

    @Override
    public void salvar(Produto produto) {
        repositorio.add(produto);
    }

    @Override
    public Produto buscarPorId(Long id) {
        return repositorio.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));
    }

    @Override
    public List<Produto> listarTodos() {
        return List.copyOf(repositorio);
    }
}
