public class Drink {

    private String type;
    private String size;
    private double price;

    public Drink(String type, String size) {

        this.type = type;
        this.size = size;
        this.price = changePrice(size);
    }

    private double changePrice(String size){

        return switch (size){
            case "Small" -> 2.8;
            case "Medium" -> 3.3;
            case "Large" -> 4;
            default -> 0;
        };
    }

    public double getPrice() {

        return price;
    }

    public String getType() {
        return type;
    }

    public String getSize() {
        return size;
    }

    public void changeSize(String size){

        this.price = changePrice(size);
        this.size = size;
    }

    @Override
    public String toString() {

        return String.format("""
                %s %s for %s""", this.size, this.type, this.price);
    }
}
