public class Main {
    public static void main() {
        Product book = new Product(123, "книга", 1000, "литература");
        Product car = new Product(1234, "машина", 110000, "автомобили");
        Product car1 = new Product(1234, "машина", 110000, "автомобили");
        Product operatorBreak = new Product(999999999, "ОПЕРАТОР БРЕЙК", (3600 * 4), "СОМНИТЕЛЬНО, НО OKAY");

        System.out.println(book);
        System.out.println(car);
        System.out.println(operatorBreak);

        System.out.println(car.equals(car1));
        System.out.println(book.equals(car1));
        System.out.println(operatorBreak.equals(book));

        Order order = new Order("Андрей", new Product[]{book, car});
        Order order1 = new Order("Андрей", new Product[]{car1,car});
        Order order2 = new Order("помогите, я схожу с ума, я не понимаю, зачем мне это нужно...", new Product[]{operatorBreak});
        Order copyOrder = new Order("Андрей", new Product[]{book, car});

        System.out.println(order);
        System.out.println(order1);
        System.out.println(order2);
        System.out.println(copyOrder);

        System.out.println(order.equals(order1));
        System.out.println(order2.equals(order));
        System.out.println(order.equals(copyOrder));
    }
    }

