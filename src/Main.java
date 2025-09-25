import java.util.*;

// Клас категорій
class Category {
    private int id;
    private String name;

    public Category(int id, String name) {
        this.id = id;
        this.name = name;
    }
    public int getId() { return id; }
    public String getName() { return name; }

    @Override
    public String toString() {
        return "Категорія{" + "id=" + id + ", назва='" + name + "'}";
    }
}

// Клас товарів
class Product {
    private int id;
    private String name;
    private double price;
    private String description;
    private Category category;

    public Product(int id, String name, double price, String description, Category category) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.description = description;
        this.category = category;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public String getDescription() { return description; }
    public Category getCategory() { return category; }

    @Override
    public String toString() {
        return "Товар{" +
                "id=" + id +
                ", назва='" + name + '\'' +
                ", ціна=" + price +
                ", опис='" + description + '\'' +
                ", категорія='" + category.getName() + '\'' +
                '}';
    }
}

// Клас кошика
class Cart {
    private List<Product> products = new ArrayList<>();

    public void addProduct(Product product) {
        products.add(product);
    }
    public void removeProduct(int id) {
        products.removeIf(p -> p.getId() == id);
    }
    public List<Product> getProducts() {
        return new ArrayList<>(products);
    }
    public void clear() {
        products.clear();
    }
    public double getTotalPrice() {
        return products.stream().mapToDouble(Product::getPrice).sum();
    }
    @Override
    public String toString() {
        if (products.isEmpty()) return "Кошик порожній!";
        StringBuilder sb = new StringBuilder("Кошик містить:\n");
        for (Product p : products) sb.append(p).append("\n");
        sb.append("Загальна вартість: ").append(getTotalPrice()).append(" грн");
        return sb.toString();
    }
}

// Клас замовлення
class Order {
    private List<Product> products;
    private double totalPrice;
    private String status;

    public Order(Cart cart) {
        this.products = new ArrayList<>(cart.getProducts());
        this.totalPrice = cart.getTotalPrice();
        this.status = "Нове";
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Замовлення:\n");
        for (Product p : products) sb.append(p).append("\n");
        sb.append("Загальна вартість: ").append(totalPrice).append(" грн\n");
        sb.append("Статус: ").append(status);
        return sb.toString();
    }
}

// Головний клас
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Категорії
        Category electronics = new Category(1, "Електроніка");
        Category smartphones = new Category(2, "Смартфони");
        Category accessories = new Category(3, "Аксесуари");

        // Товари
        Product product1 = new Product(1, "Ноутбук", 19999.99, "Високопродуктивний ноутбук", electronics);
        Product product2 = new Product(2, "Смартфон", 12999.50, "Смартфон з великим екраном", smartphones);
        Product product3 = new Product(3, "Навушники", 2499.00, "Бездротові навушники", accessories);

        List<Product> products = Arrays.asList(product1, product2, product3);
        Cart cart = new Cart();
        List<Order> orderHistory = new ArrayList<>();

        while (true) {
            System.out.println("\n=== МЕНЮ ===");
            System.out.println("1 - Переглянути список товарів");
            System.out.println("2 - Додати товар до кошика");
            System.out.println("3 - Переглянути кошик");
            System.out.println("4 - Видалити товар з кошика");
            System.out.println("5 - Зробити замовлення");
            System.out.println("6 - Переглянути історію замовлень");
            System.out.println("7 - Пошук товару");
            System.out.println("0 - Вийти");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    products.forEach(System.out::println);
                    break;
                case 2:
                    System.out.println("Введіть ID товару для додавання:");
                    int idAdd = scanner.nextInt();
                    products.stream()
                            .filter(p -> p.getId() == idAdd)
                            .findFirst()
                            .ifPresentOrElse(cart::addProduct,
                                    () -> System.out.println("Товар не знайдено"));
                    break;
                case 3:
                    System.out.println(cart);
                    break;
                case 4:
                    System.out.println("Введіть ID товару для видалення:");
                    int idRemove = scanner.nextInt();
                    cart.removeProduct(idRemove);
                    System.out.println("Товар видалено (якщо був у кошику).");
                    break;
                case 5:
                    if (cart.getProducts().isEmpty()) {
                        System.out.println("Кошик порожній!");
                    } else {
                        Order order = new Order(cart);
                        orderHistory.add(order);
                        System.out.println(order);
                        cart.clear();
                    }
                    break;
                case 6:
                    if (orderHistory.isEmpty()) {
                        System.out.println("Історія замовлень порожня.");
                    } else {
                        orderHistory.forEach(System.out::println);
                    }
                    break;
                case 7:
                    System.out.println("Введіть ключове слово або категорію:");
                    scanner.nextLine(); // очистка буфера
                    String query = scanner.nextLine().toLowerCase();
                    products.stream()
                            .filter(p -> p.getName().toLowerCase().contains(query)
                                    || p.getCategory().getName().toLowerCase().contains(query))
                            .forEach(System.out::println);
                    break;
                case 0:
                    System.out.println("Дякуємо за використання магазину!");
                    return;
                default:
                    System.out.println("Невірний вибір.");
            }
        }
    }
}
