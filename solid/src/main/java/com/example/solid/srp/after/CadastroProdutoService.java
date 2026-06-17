package com.example.solid.srp.after;

import com.example.solid.model.Produto;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

/**
 * SRP APLICADO - Responsabilidade única: orquestrar o fluxo de cadastro.
 *
 * Esta classe não valida, não calcula imposto, não persiste e não notifica —
 * ela apenas delega cada responsabilidade para quem é especialista.
 * Uma mudança no canal de notificação ou na regra de imposto não toca aqui.
 */
@Service("srpCadastroProdutoService")
public class CadastroProdutoService {

    private final ProdutoValidator validator;
    private final CalculadoraImposto calculadoraImposto;
    private final ProdutoRepository repository;
    private final NotificacaoService notificacaoService;

    public CadastroProdutoService(ProdutoValidator validator,
                                  CalculadoraImposto calculadoraImposto,
                                  ProdutoRepository repository,
                                  NotificacaoService notificacaoService) {
        this.validator = validator;
        this.calculadoraImposto = calculadoraImposto;
        this.repository = repository;
        this.notificacaoService = notificacaoService;
    }

    public void cadastrar(Produto produto) {
        validator.validar(produto);

        BigDecimal precoFinal = calculadoraImposto.calcularPrecoComImposto(produto);
        produto.setPreco(precoFinal);

        repository.salvar(produto);
        notificacaoService.notificarCadastro(produto);
    }

    public List<Produto> listarTodos() {
        return repository.listarTodos();
    }
}
