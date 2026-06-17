package com.example.solid.isp.after;

import com.example.solid.model.Produto;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

/**
 * ISP APLICADO - Implementa as três interfaces pois realmente precisa de tudo.
 * A diferença: cada interface é um contrato separado e coeso.
 */
@Repository("ispProdutoRepositoryCompleto")
public class ProdutoRepositoryCompleto implements ProdutoRepository, RelatorioExporter, ErpIntegrator {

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
        System.out.println("[ERP] Sincronizando: " + produto.getNome());
    }
}
