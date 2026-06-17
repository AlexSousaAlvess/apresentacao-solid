package com.example.solid.isp.before;

import com.example.solid.model.Produto;

import java.util.ArrayList;
import java.util.List;

/**
 * PROBLEMA - Violação do ISP
 *
 * Esta implementação só precisa de CRUD básico, mas é OBRIGADA pela interface
 * a implementar gerarRelatorio(), exportarParaExcel() e integrarComErp().
 *
 * Resultado: métodos vazios ou lançando UnsupportedOperationException —
 * código morto e enganoso que polui a classe.
 */
public class GerenciadorProdutoSimples implements GerenciadorProduto {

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

    // Forçado a implementar — mas não faz sentido aqui
    @Override
    public String gerarRelatorioEstoque() {
        throw new UnsupportedOperationException("Operação não suportada por esta implementação");
    }

    // Forçado a implementar — mas não faz sentido aqui
    @Override
    public byte[] exportarParaExcel() {
        throw new UnsupportedOperationException("Operação não suportada por esta implementação");
    }

    // Forçado a implementar — mas não faz sentido aqui
    @Override
    public void integrarComErp(Produto produto) {
        throw new UnsupportedOperationException("Operação não suportada por esta implementação");
    }
}
