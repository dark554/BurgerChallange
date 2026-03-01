public class DeluxBurger extends Hamburger{

    private Topping extraTopping1;
    private Topping extraTopping2;

    public DeluxBurger(){
        super("Classic Burger", true);
    }

    public DeluxBurger(String type) {
        super(type, true);

    }

    @Override
    public void addTopping(String type) {

        switch (getToppingCount()) {
            case 0 -> setTopping1(new Topping(type));
            case 1 -> setTopping2(new Topping(type));
            case 2 -> setTopping3(new Topping(type));
            case 3 -> this.extraTopping1 = new Topping(type);
            case 4 -> this.extraTopping2 = new Topping(type);
            case 5 -> System.out.println("Can't add more toppings");
        }

        if(getToppingCount() != 5){
            setToppingCount(getToppingCount() + 1);
        }
    }

    @Override
    public double getPrice() {
        return this.basePrice;
    }

    @Override
    public String toString() {
        return switch (getToppingCount()){
            case 0 -> {
                yield String.format("""
                        %s for %s""", this.type, this.basePrice);
            }
            case 1 -> {
                yield String.format("""
                        %s for %s with extra topping:
                            %s""", this.type, this.basePrice, this.topping1.getType());
            }
            case 2 -> {
                yield String.format("""
                        %s for %s with extra toppings:
                            %s
                            %s""", this.type, this.basePrice, this.topping1.getType(), this.topping2.getType());
            }
            case 3 -> {
                yield String.format("""
                        %s for %s with extra toppings:
                            %s
                            %s
                            %s""", this.type, this.basePrice, this.topping1.getType(), this.topping2.getType(), this.topping3.getType());
            }
            case 4 -> {
                yield String.format("""
                        %s for %s with extra toppings:
                            %s
                            %s
                            %s
                            %s""", this.type, this.basePrice, this.topping1.getType(), this.topping2.getType(), this.topping3.getType(), this.extraTopping1.getType());
            }
            case 5 -> {
                yield String.format("""
                        %s for %s with extra toppings:
                            %s
                            %s
                            %s
                            %s
                            %s""", this.type, this.basePrice, this.topping1.getType(), this.topping2.getType(), this.topping3.getType(),
                                                                this.extraTopping1.getType(), this.extraTopping2.getType());
            }
            default -> super.toString();
        };
//        return super.toString();

    }
}
