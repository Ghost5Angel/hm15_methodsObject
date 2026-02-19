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
            return "Товар [артикул = "+this.id+", название = "+this.name+", цена = "+this.price+", категория = "+this.category+"]";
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
            return id == product.id &&
                    price == product.price &&
                    Objects.equals(name, product.name) &&
                    Objects.equals(category, product.category);
            //  return this.id == product.id && Objects.equals(this.category, product.category);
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
            return Objects.equals(customer, order.customer) &&
                    Arrays.equals(basket, order.basket);
        }

    }
    public static void main(String[] args) {
        System.out.println("класс Product");
        Product p1 = new Product(1, "Яблоко", 100, "Фрукт");
        Product p2 = new Product(2, "Молоко", 50, "Напиток");
        Product p3 = new Product(1, "Яблоко", 100, "Фрукт");

        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);
        System.out.println("сравниваем 1 и 3 (должно быть true): " + p1.equals(p3));
        System.out.println("сравниваем 1 и 2 (должно быть false): " + p1.equals(p2));
        System.out.println();

        System.out.println("класс Order");
        Order o1 = new Order("Алиса", new Product[]{p1, p2});
        Order o2 = new Order("Алиса", new Product[]{p3, p2});
        Order o3 = new Order("Витя", new Product[]{p1});

        System.out.println(o1);
        System.out.println(o2);
        System.out.println(o3);
        System.out.println("сравниваем 1 и 2 (должно быть true, т.к. 1==3): " + o1.equals(o2));
        System.out.println("сравниваем 1 и 3 (должно быть false): " + o1.equals(o3));
    }
}