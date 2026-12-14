package com.devsuperior.challenge1.services;

import com.devsuperior.challenge1.model.Order;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class OrderService  {

    private final ShippingService shippingService;

    public OrderService(ShippingService shippingService) {
        this.shippingService = shippingService;
    }

    public double total(Order order) {
        validate(order);

        double shipping = shippingService.shipping(order);

        return calculate(order) + shipping;
    }

    private double calculate(Order order) {
        double discount = (order.price() * order.discount() / 100.0);
        double total = order.price() - discount;
        BigDecimal rounded = BigDecimal.valueOf(total)
                .setScale(2, RoundingMode.HALF_UP);

        return rounded.doubleValue();
    }

    private void validate(Order order) {
        if(order.code() < 0) {
            throw new RuntimeException("Código do pedido inválido");
        }

        if (order.price() <= 0) {
            throw new RuntimeException("Valor do pedido inválido");
        }

        if (order.discount() < 0) {
            throw new RuntimeException("Desconto inválido");
        }
    }
}
