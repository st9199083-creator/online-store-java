package com.example.store;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class Order {
    private int id;
    private List<Product> products = new ArrayList<>();
    private double totalPrice;
    private String status;

    public Order(int id, Cart cart) {
        this.id = id;
        this.products = new ArrayList<>(cart.getProducts());
        this.totalPrice = cart.getTotalPrice();
        this.status = "Нове";
    }

    public Order(Cart cart) {
        this(0, cart);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Замовлення №" + id + ":\n");
        for (Product product : products) {
            sb.append("  ").append(product).append("\n");
        }
        sb.append("Загальна вартість: ").append(String.format("%.2f", totalPrice)).append("\n");
        sb.append("Статус: ").append(status);
        return sb.toString();
    }
}
