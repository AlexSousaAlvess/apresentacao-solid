package com.example.solid.isp.before;

import com.example.solid.model.Produto;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Implementação que realmente usa todos os métodos da interface.
 * Mesmo assim sofre com a interface gorda: qualquer mudança em qualquer
 * área (CRUD, relatório, ERP) impacta esta única interface.
 */
public class GerenciadorProdutoCompleto implements GerenciadorProduto {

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

    @Override
    public String gerarRelatorioEstoque() {
        return "Relatório: %d produtos em estoque".formatted(repositorio.size());
    }

    @Override
    public byte[] exportarParaExcel() {
        return "conteudo-excel".getBytes();
    }

    @Override
    public void integrarComErp(Produto produto) {
        System.out.println("[ERP] Sincronizando produto: " + produto.getNome());
    }
}
