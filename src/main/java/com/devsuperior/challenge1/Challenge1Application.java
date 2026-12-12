package com.devsuperior.challenge1;

import com.devsuperior.challenge1.model.Order;
import com.devsuperior.challenge1.services.OrderService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Scanner;

@SpringBootApplication
public class Challenge1Application {

	public static void main(String[] args) {
		SpringApplication.run(Challenge1Application.class, args);
	}

	@Bean
    CommandLineRunner init(OrderService orderService) {
		return args -> {
            Scanner scanner = new Scanner(System.in);

			System.out.println("Entre os dados do pedido: ");

			int code = inputInt("Código: ", scanner);

			double price = inputDouble("Valor: ", scanner);

			double discount = inputDouble("Porcentagem de desconto: ", scanner);

			calculateTotal(code, price, discount, orderService);
		};
	}

	private double inputDouble(String message, Scanner scanner) {
		System.out.println(message);
		return scanner.nextDouble();
	}

	private int inputInt(String message, Scanner scanner) {
		System.out.println(message);
		return scanner.nextInt();
	}

	private void calculateTotal(int code, double price, double discount, OrderService orderService) {
		Order order = new Order(code, price, discount);

		System.out.println("Pedido código: " + code);
		System.out.println("Valor total: " + orderService.total(order));
	}
}
