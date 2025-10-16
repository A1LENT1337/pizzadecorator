package pizza_decorator;

class SausageDecorator extends PizzaDecorator {
    public SausageDecorator(Pizza pizza) {
        super(pizza);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", with sausage";
    }

    @Override
    public double getCost() {
        return super.getCost() + 400;
    }
}
