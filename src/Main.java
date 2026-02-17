import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Objects;

public class Main {
    public static class Product{
        int id;
        String name;
        int price;
        String category;

        public Product(int i, String name, int pr, String categ) {
            this.id = i;
            this.name = name;
            this.price = pr;
            this.category = categ;
        }

        @Override
        public String toString() {
            return "Товар [артикул = "+this.id+", название = "+this.name+" цена = "+this.price+" категория = "+this.category+"]";
        }
        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Product product = (Product) o;

            return this.id == product.id && Objects.equals(this.category, product.category);
        }
    }
    public static class Order{
        String customer;
        Product[] basket;
        public Order(String customer, Product[] basket) {
            this.customer = customer;
            this.basket = basket;
        }
        @Override
        public String toString() {
            return "Order { customer = " + customer + ", basket = " + Arrays.toString(basket) + " }";
        }
        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;

            Order order = (Order) o;

            // сравниваем customer
            if (!Objects.equals(this.customer, order.customer)) return false;

            // сравниваем корзины послойно через equals() у Product с проверкой на null
            if (this.basket == null && order.basket == null) return true;
            if (this.basket == null || order.basket == null) return false;
            if (this.basket.length != order.basket.length) return false;

            for (int i = 0; i < this.basket.length; i++) {
                Product p1 = this.basket[i];
                Product p2 = order.basket[i];
                // безопасное сравнение с проверкой null
                if (p1 == null) {
                    if (p2 != null) return false;
                } else {
                    if (!p1.equals(p2)) return false;
                }
            }

            return true;
        }

    }
    public static void main(String[] args) {
        Product p1 = new Product(1, "Молоко", 100, "Молочная продукция");
        Product p2 = new Product(1, "Молоко 3%", 210, "Молочная продукция");
        Product p3 = new Product(2, "Хлеб", 50, "Выпечка");
        Product p4 = new Product(3, "Молоко кокосовое", 120, "Напитки");

        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);
        System.out.println(p4);

        System.out.println("Сравнение 1-ого и 2-ого: " + p1.equals(p2)); // true
        System.out.println("Сравнение 1-ого и 3-ого: " + p1.equals(p3)); // false
        System.out.println("Сравнение 2-ого и 4-ого: " + p1.equals(p4)); // false

        Product[] basket1 = {p1, p3};
        Product[] basket2 = {p2, p3};
        Product[] basket3 = {p1, p4};
        Product[] basket4 = {p1, p3};

        Order order1 = new Order("Иванов", basket1);
        Order order2 = new Order("Иванов", basket2);
        Order order3 = new Order("Петров", basket3);
        Order order4 = new Order("Иванов", basket4);

        System.out.println(order1);
        System.out.println(order2);
        System.out.println(order3);
        System.out.println(order4);

        System.out.println("order1.equals(order2): " + order1.equals(order2));
        System.out.println("order1.equals(order3): " + order1.equals(order3));
        System.out.println("order1.equals(order4): " + order1.equals(order4));
    }
}