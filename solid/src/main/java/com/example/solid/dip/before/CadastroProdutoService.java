package com.example.solid.dip.before;

import com.example.solid.model.Produto;

import java.util.List;

/**
 * PROBLEMA - Violação do DIP (Dependency Inversion Principle)
 *
 * Esta classe de alto nível depende DIRETAMENTE de uma implementação concreta
 * (ProdutoRepositoryMySql), em vez de depender de uma abstração.
 *
 * Consequências:
 *   - Para trocar MySQL por MongoDB é preciso editar esta classe
 *   - Impossível testar sem subir um banco de dados real
 *   - Alto acoplamento entre camadas
 */
public class CadastroProdutoService {

    // Dependência direta da implementação concreta — viola o DIP
    private final ProdutoRepositoryMySql repository = new ProdutoRepositoryMySql();

    public void cadastrar(Produto produto) {
        repository.salvar(produto);
    }

    public List<Produto> listarTodos() {
        return repository.listarTodos();
    }
}
