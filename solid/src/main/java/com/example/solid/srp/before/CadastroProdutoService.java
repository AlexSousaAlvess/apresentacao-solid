package com.example.solid.srp.before;

import com.example.solid.model.Produto;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * PROBLEMA - Violação do SRP (Single Responsibility Principle)
 *
 * Esta classe tem MÚLTIPLAS responsabilidades:
 *   1. Validar os dados do produto
 *   2. Calcular o imposto conforme a categoria
 *   3. Persistir o produto (simula um banco em memória)
 *   4. Enviar notificação por e-mail
 *
 * Qualquer mudança em UMA dessas áreas obriga a mexer nesta mesma classe,
 * aumentando o risco de quebrar as outras responsabilidades.
 */
public class CadastroProdutoService {

    private final List<Produto> bancoDeDados = new ArrayList<>();

    public void cadastrar(Produto produto) {

        // Responsabilidade 1: Validação
        if (produto.getNome() == null || produto.getNome().isBlank()) {
            throw new IllegalArgumentException("Nome do produto é obrigatório");
        }
        if (produto.getPreco() == null || produto.getPreco().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Preço deve ser maior que zero");
        }
        if (produto.getCategoria() == null || produto.getCategoria().isBlank()) {
            throw new IllegalArgumentException("Categoria é obrigatória");
        }

        // Responsabilidade 2: Cálculo de imposto
        BigDecimal aliquota;
        switch (produto.getCategoria()) {
            case "ELETRONICO" -> aliquota = new BigDecimal("0.15");
            case "ALIMENTO"   -> aliquota = new BigDecimal("0.07");
            case "VESTUARIO"  -> aliquota = new BigDecimal("0.12");
            default           -> aliquota = new BigDecimal("0.10");
        }
        BigDecimal precoComImposto = produto.getPreco().multiply(BigDecimal.ONE.add(aliquota));
        produto.setPreco(precoComImposto);

        // Responsabilidade 3: Persistência
        produto.setId((long) (bancoDeDados.size() + 1));
        bancoDeDados.add(produto);
        System.out.println("Produto salvo: " + produto);

        // Responsabilidade 4: Notificação por e-mail
        String destinatario = "estoque@empresa.com";
        String assunto = "Novo produto cadastrado: " + produto.getNome();
        String corpo = "O produto '%s' foi cadastrado com preço R$ %s"
                .formatted(produto.getNome(), produto.getPreco());
        System.out.println("Enviando e-mail para " + destinatario);
        System.out.println("Assunto: " + assunto);
        System.out.println("Corpo: " + corpo);
    }

    public List<Produto> listarTodos() {
        return List.copyOf(bancoDeDados);
    }
}
