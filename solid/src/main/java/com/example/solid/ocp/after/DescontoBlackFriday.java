package com.example.solid.ocp.after;

import com.example.solid.model.Produto;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class DescontoBlackFriday implements DescontoStrategy {

    @Override
    public BigDecimal calcular(Produto produto) {
        return produto.getPreco().multiply(new BigDecimal("0.40"));
    }
}
