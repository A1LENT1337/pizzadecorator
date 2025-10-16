package pizza_decorator;

class CheeseDecorator extends PizzaDecorator {
    public CheeseDecorator(Pizza pizza) {
        super(pizza);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", with cheese";
    }

    @Override
    public double getCost() {
        return super.getCost() + 200;
    }
}
