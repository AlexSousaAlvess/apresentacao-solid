package com.example.solid.srp.after;

import com.example.solid.model.Produto;
import org.springframework.stereotype.Component;

/**
 * SRP APLICADO - Responsabilidade única: enviar notificação por e-mail.
 */
@Component
public class EmailNotificacaoService implements NotificacaoService {

    @Override
    public void notificarCadastro(Produto produto) {
        String destinatario = "estoque@empresa.com";
        String assunto = "Novo produto cadastrado: " + produto.getNome();
        String corpo = "O produto '%s' foi cadastrado com preço R$ %s"
                .formatted(produto.getNome(), produto.getPreco());

        System.out.println("Enviando e-mail para " + destinatario);
        System.out.println("Assunto: " + assunto);
        System.out.println("Corpo: " + corpo);
    }
}
