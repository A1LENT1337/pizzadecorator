package pizza_decorator;

public class Main {
    public static void main(String[] args) {
        Pizza order = new SausageDecorator(
                new MushroomDecorator(
                        new CheeseDecorator(
                                new BasicPizza()
                        )
                )
        );

        System.out.println(order.getDescription());
        System.out.println("Total cost: " + order.getCost() + "₸");
    }
}
