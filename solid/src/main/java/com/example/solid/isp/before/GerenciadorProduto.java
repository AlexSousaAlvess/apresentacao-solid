package com.example.solid.isp.before;

import com.example.solid.model.Produto;

import java.util.List;

/**
 * PROBLEMA - Violação do ISP (Interface Segregation Principle)
 *
 * Interface "gorda" que mistura responsabilidades distintas:
 * CRUD, relatórios e integração com ERP.
 *
 * Qualquer classe que queira apenas persistir produtos é OBRIGADA
 * a implementar gerarRelatorio(), exportarParaExcel() e integrarComErp()
 * mesmo não precisando deles — resultando em métodos vazios ou lançando exceções.
 */
public interface GerenciadorProduto {

    // Operações de CRUD
    void salvar(Produto produto);
    Produto buscarPorId(Long id);
    List<Produto> listarTodos();

    // Operações de relatório — nem toda implementação precisa disso
    String gerarRelatorioEstoque();
    byte[] exportarParaExcel();

    // Integração com sistema externo — só um contexto específico precisa
    void integrarComErp(Produto produto);
}
