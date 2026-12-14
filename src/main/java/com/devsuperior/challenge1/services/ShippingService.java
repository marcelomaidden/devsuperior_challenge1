package com.devsuperior.challenge1.services;

import com.devsuperior.challenge1.model.Order;
import org.springframework.stereotype.Service;

@Service
public class ShippingService {
    public double shipping(Order order) {
        double price = order.price();

        if(price > 0.0 && price < 100.0) {
            return 20.0;
        } else if(price < 200.0) {
            return 12.0;
        }

        return 0.0;

    }
}
