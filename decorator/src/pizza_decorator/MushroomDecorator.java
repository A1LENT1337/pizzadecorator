package pizza_decorator;

class MushroomDecorator extends PizzaDecorator {
    public MushroomDecorator(Pizza pizza) {
        super(pizza);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", with mushrooms";
    }

    @Override
    public double getCost() {
        return super.getCost() + 300;
    }
}

