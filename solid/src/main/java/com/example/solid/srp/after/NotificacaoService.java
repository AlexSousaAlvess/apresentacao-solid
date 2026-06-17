package com.example.solid.srp.after;

import com.example.solid.model.Produto;

/**
 * SRP APLICADO - Contrato para notificações de cadastro de produto.
 * Isola a responsabilidade de notificação atrás de uma interface,
 * permitindo trocar o canal (e-mail, SMS, push) sem afetar o serviço.
 */
public interface NotificacaoService {

    void notificarCadastro(Produto produto);
}
