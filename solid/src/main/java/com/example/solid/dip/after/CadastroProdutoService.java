package com.example.solid.dip.after;

import com.example.solid.model.Produto;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * DIP APLICADO - Módulo de alto nível depende de abstração, nunca de concretude.
 *
 * O Spring injeta a implementação concreta via construtor.
 * Para trocar MySQL por MongoDB basta mudar o @Bean/perfil ativo —
 * esta classe não é tocada.
 * Em testes, passamos ProdutoRepositoryMongo (ou um mock) sem nenhum banco real.
 */
@Service("dipCadastroProdutoService")
public class CadastroProdutoService {

    private final ProdutoRepository repository;

    public CadastroProdutoService(ProdutoRepository repository) {
        this.repository = repository;
    }

    public void cadastrar(Produto produto) {
        repository.salvar(produto);
    }

    public List<Produto> listarTodos() {
        return repository.listarTodos();
    }
}
