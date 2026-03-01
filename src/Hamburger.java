public class Hamburger {

    protected String type;
    protected double basePrice;
    protected Topping topping1;
    protected Topping topping2;
    protected Topping topping3;
    private int toppingCount;

    public Hamburger(){

    }

    public Hamburger(String type, boolean isDeluxe){
        if(isDeluxe){
            this.type = type;
            this.basePrice = 20.0;
            this.toppingCount = 0;
        }else{
            this.type = type;
            this.basePrice = changePrice(type);
            this.toppingCount = 0;
        }
    }

    private double changePrice(String type){

        return switch (type){
            case "Classic Burger" -> 10;
            case "Cheeseburger" -> 11;
            case "Chicken Burger" -> 13;
            case "Bacon Burger" -> 15;
            case "Fat Burger" -> 17;
            default -> 0;
        };
    }

    public void addTopping(String type){

        switch (this.toppingCount) {
            case 0 -> this.topping1 = new Topping(type);
            case 1 -> this.topping2 = new Topping(type);
            case 2 -> this.topping3 = new Topping(type);
            case 3 -> System.out.println("Can't add more toppings");
        }

        if(this.toppingCount != 3){
            this.toppingCount++;
        }
    }

    public double getPrice() {

        double price = this.basePrice;
        return switch (toppingCount){
            case 1 -> price + this.topping1.getPrice();
            case 2 -> price + this.topping1.getPrice() + this.topping2.getPrice();
            case 3 -> price + this.topping1.getPrice() + this.topping2.getPrice() + this.topping3.getPrice();
            default -> price;
        };
    }

    public int getToppingCount() {
        return toppingCount;
    }

    public void setToppingCount(int toppingCount) {
        this.toppingCount = toppingCount;
    }

    public void setTopping1(Topping topping1) {
        this.topping1 = topping1;
    }

    public void setTopping2(Topping topping2) {
        this.topping2 = topping2;
    }

    public void setTopping3(Topping topping3) {
        this.topping3 = topping3;
    }

    @Override
    public String toString() {

        return switch (this.toppingCount){
            case 0 -> {
                yield String.format("""
                        %s for %s""", this.type, this.basePrice);
            }
            case 1 -> {
                yield String.format("""
                        %s for %s with extra topping:
                            %s""", this.type, this.basePrice, this.topping1);
            }
            case 2 -> {
                yield String.format("""
                        %s for %s with extra toppings:
                            %s
                            %s""", this.type, this.basePrice, this.topping1, this.topping2);
            }
            case 3 -> {
                yield String.format("""
                        %s for %s with extra toppings:
                            %s
                            %s
                            %s""", this.type, this.basePrice, this.topping1, this.topping2, this.topping3);
            }
            default -> "Null";
        };
    }
}
