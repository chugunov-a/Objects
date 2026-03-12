import java.util.Arrays;
import java.util.Objects;

public class Order {
    private final String customer;
    private final Product[] basket;

    public Order(String customer, Product[] basket) {
        this.basket = basket;
        this.customer = customer;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Order order = (Order) o;

        if (!Objects.equals(customer, order.customer)) return false;
        if (this.basket.length != order.basket.length) return false;
        if (this.basket == null || order.basket == null) return false;

        for (int i = 0; i < this.basket.length; i++) {
            if (this.basket == null && order.basket == null) continue;
            if (this.basket == null || order.basket == null) return false;
            if (this.basket[i].equals(order.basket[i])) {
                return true;
            } else if (!(this.basket[i].equals(order.basket[i]))) {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        return "Заказ " + Arrays.toString(this.basket) + ", клиент " + this.customer;
    }
}