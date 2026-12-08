import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Task2 {

    public static void main(String[] args) {
        // Создаем тестовые данные (заказы)
        List<Order> orders = new ArrayList<>();
        
        // Товары для заказа 1
        List<Product> products1 = new ArrayList<>();
        products1.add(new Product("Book", 500.0));
        products1.add(new Product("Pen", 100.0));
        orders.add(new Order(LocalDate.of(2020, 2, 15), products1));

        // Товары для заказа 2
        List<Product> products2 = new ArrayList<>();
        products2.add(new Product("Notebook", 250.0));
        orders.add(new Order(LocalDate.of(2020, 2, 20), products2));

        // Товары для заказа 3 (не февраль 2020 - не должен учитываться)
        List<Product> products3 = new ArrayList<>();
        products3.add(new Product("Phone", 50000.0));
        orders.add(new Order(LocalDate.of(2020, 3, 5), products3));

        // Товары для заказа 4 (не 2020 год - не должен учитываться)
        List<Product> products4 = new ArrayList<>();
        products4.add(new Product("Tablet", 20000.0));
        orders.add(new Order(LocalDate.of(2021, 2, 10), products4));

        // --- ЛОГИКА ИЗ ЗАДАНИЯ ---
        double totalFebruarySum = orders.stream()
                // Фильтруем по дате (февраль 2020)
                .filter(order -> order.getOrderDate().getYear() == 2020 
                              && order.getOrderDate().getMonthValue() == 2)
                // Извлекаем список продуктов из каждого заказа
                .flatMap(order -> order.getProducts().stream())
                // Извлекаем цену каждого продукта
                .mapToDouble(Product::getPrice)
                // Суммируем все цены
                .sum();

        System.out.println("Общая сумма заказов за февраль 2020: " + totalFebruarySum);
    }
}

// --- ВСПОМОГАТЕЛЬНЫЕ КЛАССЫ (по ссылке из задания) ---

class Product {
    private String name;
    private double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public double getPrice() { return price; }
    public String getName() { return name; }
}

class Order {
    private LocalDate orderDate;
    private List<Product> products;

    public Order(LocalDate orderDate, List<Product> products) {
        this.orderDate = orderDate;
        this.products = products;
    }

    public LocalDate getOrderDate() { return orderDate; }
    public List<Product> getProducts() { return products; }
}