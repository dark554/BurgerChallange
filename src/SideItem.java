public class SideItem {

    private String type;
    private double price;

    public SideItem(String type) {

        this.type = type;
        this.price = changePrice(type);
    }

    private double changePrice(String type){

        return switch (type){
            case "Fries" -> 2.5;
            case "Salad" -> 2;
            case "Chicken Nuggets" -> 6.66;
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
                    %s for %s""", type, price);
    }
}
