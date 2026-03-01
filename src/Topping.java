public class Topping {

    private String type;
    private double price;

    public Topping(String type) {

        this.type = type;
        this.price = changePrice(type);
    }

    private double changePrice(String type){

        return switch (type){
            case "onion" -> 1.1;
            case "egg" -> 2;
            case "bacon" -> 2.3;
            case "cheese" -> 1.5;
            case "tomato" -> 1.3;
            case "pickle" -> 1.9;
            default -> 0;
        };
    }

    public double getPrice() {

        return price;
    }

    public String getType() {
        return type;
    }

    @Override
    public String toString() {
        return String.format("""
                        %s for %s""", this.type, this.price);

    }
}
