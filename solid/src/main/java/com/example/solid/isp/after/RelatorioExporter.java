package com.example.solid.isp.after;

/**
 * ISP APLICADO - Interface coesa: apenas operações de relatório.
 *
 * Apenas quem realmente gera relatórios implementa esta interface.
 */
public interface RelatorioExporter {

    String gerarRelatorioEstoque();
    byte[] exportarParaExcel();
}
