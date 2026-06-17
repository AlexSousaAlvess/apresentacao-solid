package com.example.solid.dip;

import com.example.solid.dip.after.CadastroProdutoService;
import com.example.solid.dip.after.ProdutoRepository;
import com.example.solid.dip.after.ProdutoRepositoryMongo;
import com.example.solid.dip.after.ProdutoRepositoryMySql;
import com.example.solid.model.Produto;
import com.example.solid.model.TipoProduto;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DipExemploTest {

    private Produto criarProduto() {
        return new Produto(null, "Fone Bluetooth", new BigDecimal("350.00"),
                "ELETRONICO", 0.3, TipoProduto.FISICO);
    }

    // -------------------------------------------------------------------------
    // ANTES: service acoplado ao MySQL — impossível testar sem instanciar MySql
    // -------------------------------------------------------------------------

    @Test
    void antes_service_instancia_mysql_diretamente_sem_possibilidade_de_troca() {
        // O único caminho é usar ProdutoRepositoryMySql — não há como injetar outro
        var service = new com.example.solid.dip.before.CadastroProdutoService();
        service.cadastrar(criarProduto());

        assertEquals(1, service.listarTodos().size());
    }

    // -------------------------------------------------------------------------
    // DEPOIS: service recebe qualquer implementação de ProdutoRepository
    // -------------------------------------------------------------------------

    @Test
    void depois_service_funciona_com_mysql() {
        var service = new CadastroProdutoService(new ProdutoRepositoryMySql());
        service.cadastrar(criarProduto());

        assertEquals(1, service.listarTodos().size());
    }

    @Test
    void depois_service_funciona_com_mongodb_sem_modificar_service() {
        var service = new CadastroProdutoService(new ProdutoRepositoryMongo());
        service.cadastrar(criarProduto());

        assertEquals(1, service.listarTodos().size());
    }

    @Test
    void depois_service_pode_ser_testado_com_repositorio_fake_em_memoria() {
        // Em teste, injetamos um repositório fake — sem banco real, sem Spring context
        ProdutoRepository fake = new ProdutoRepository() {
            private final List<Produto> lista = new ArrayList<>();

            @Override
            public void salvar(Produto produto) { lista.add(produto); }

            @Override
            public List<Produto> listarTodos() { return lista; }
        };

        var service = new CadastroProdutoService(fake);
        service.cadastrar(criarProduto());

        assertEquals(1, service.listarTodos().size());
    }
}
