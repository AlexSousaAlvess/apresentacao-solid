package com.example.solid.isp.after;

import com.example.solid.model.Produto;

/**
 * ISP APLICADO - Interface coesa: apenas integração com ERP.
 *
 * Apenas o contexto que precisa de ERP implementa esta interface.
 */
public interface ErpIntegrator {

    void integrarComErp(Produto produto);
}
