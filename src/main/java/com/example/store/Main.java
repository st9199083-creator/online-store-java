package com.example.store;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        List<Product> catalog = createCatalog();
        Cart cart = new Cart();
        List<Order> orderHistory = new ArrayList<>();
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);

        while (true) {
            printMenu();
            int choice = readInt(scanner, "Ваш вибір: ");

            switch (choice) {
                case 1 -> showCatalog(catalog);
                case 2 -> addToCart(scanner, catalog, cart);
                case 3 -> System.out.println(cart);
                case 4 -> removeFromCart(scanner, cart);
                case 5 -> placeOrder(cart, orderHistory);
                case 6 -> showOrderHistory(orderHistory);
                case 7 -> searchProducts(scanner, catalog);
                case 0 -> {
                    System.out.println("Дякуємо, що використовували наш магазин!");
                    return;
                }
                default -> System.out.println("Невідома опція. Спробуйте ще раз.");
            }
        }
    }

    private static List<Product> createCatalog() {
        Category electronics = new Category(1, "Електроніка");
        Category smartphones = new Category(2, "Смартфони");
        Category accessories = new Category(3, "Аксесуари");

        return List.of(
                new Product(1, "Ноутбук", 19999.99, "Високопродуктивний ноутбук для роботи та ігор", electronics),
                new Product(2, "Смартфон", 12999.50, "Смартфон з великим екраном та високою автономністю", smartphones),
                new Product(3, "Навушники", 2499.00, "Бездротові навушники з шумозаглушенням", accessories)
        );
    }

    private static void printMenu() {
        System.out.println("\n=== Інтернет-магазин ===");
        System.out.println("1 - Переглянути список товарів");
        System.out.println("2 - Додати товар до кошика");
        System.out.println("3 - Переглянути кошик");
        System.out.println("4 - Видалити товар з кошика");
        System.out.println("5 - Зробити замовлення");
        System.out.println("6 - Переглянути історію замовлень");
        System.out.println("7 - Пошук товарів (за назвою або категорією)");
        System.out.println("0 - Вийти");
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Будь ласка, введіть коректне ціле число.");
            }
        }
    }

    private static void showCatalog(List<Product> catalog) {
        System.out.println("\nКаталог товарів:");
        for (Product product : catalog) {
            System.out.println(product);
        }
    }

    private static Product findProductById(List<Product> catalog, int id) {
        for (Product product : catalog) {
            if (product.getId() == id) {
                return product;
            }
        }
        return null;
    }

    private static void addToCart(Scanner scanner, List<Product> catalog, Cart cart) {
        int id = readInt(scanner, "Введіть ID товару для додавання до кошика: ");
        Product product = findProductById(catalog, id);
        if (product == null) {
            System.out.println("Товар з таким ID не знайдено.");
            return;
        }
        cart.addProduct(product);
        System.out.println("Товар \"" + product.getName() + "\" додано до кошика.");
    }

    private static void removeFromCart(Scanner scanner, Cart cart) {
        if (cart.isEmpty()) {
            System.out.println("Кошик порожній.");
            return;
        }
        System.out.println(cart);
        int id = readInt(scanner, "Введіть ID товару для видалення з кошика: ");
        if (cart.removeProductById(id)) {
            System.out.println("Товар з ID " + id + " видалено з кошика.");
        } else {
            System.out.println("У кошику немає товару з таким ID.");
        }
    }

    private static void placeOrder(Cart cart, List<Order> orderHistory) {
        if (cart.isEmpty()) {
            System.out.println("Кошик порожній. Додайте товари перед оформленням замовлення.");
            return;
        }
        Order order = new Order(orderHistory.size() + 1, cart);
        orderHistory.add(order);
        cart.clear();
        System.out.println("Замовлення оформлено:");
        System.out.println(order);
    }

    private static void showOrderHistory(List<Order> orderHistory) {
        if (orderHistory.isEmpty()) {
            System.out.println("Історія замовлень порожня.");
            return;
        }
        System.out.println("\nІсторія замовлень:");
        for (Order order : orderHistory) {
            System.out.println(order);
            System.out.println("---");
        }
    }

    private static void searchProducts(Scanner scanner, List<Product> catalog) {
        System.out.print("Введіть назву товару або категорії для пошуку: ");
        String query = scanner.nextLine().trim().toLowerCase(Locale.ROOT);
        if (query.isEmpty()) {
            System.out.println("Пошуковий запит порожній.");
            return;
        }

        List<Product> results = new ArrayList<>();
        for (Product product : catalog) {
            String name = product.getName().toLowerCase(Locale.ROOT);
            String categoryName = product.getCategory() != null
                    ? product.getCategory().getName().toLowerCase(Locale.ROOT)
                    : "";
            if (name.contains(query) || categoryName.contains(query)) {
                results.add(product);
            }
        }

        if (results.isEmpty()) {
            System.out.println("Товарів за запитом \"" + query + "\" не знайдено.");
            return;
        }
        System.out.println("Результати пошуку:");
        for (Product product : results) {
            System.out.println(product);
        }
    }
}
