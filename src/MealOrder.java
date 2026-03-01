import java.util.Scanner;

public class MealOrder {

    private Hamburger hamburger;
    private Drink drink;
    private SideItem sideItem;

    public static void changeOrder(MealOrder mealOrder){

        int menuChoice = -1;
        Scanner scanner = new Scanner(System.in);
        while(menuChoice != 9){
            System.out.println("""
                        \nWhat would you like to do? Enter:
                        1) to see your current meal
                        2) to change size of a drink
                        3) to add topping
                        9) to Quit""");
            try{
                menuChoice = Integer.parseInt(scanner.nextLine());
            }catch(NumberFormatException e){
                System.out.println("Please enter a valid number...");
            }
            switch(menuChoice){
                case 1 ->{
                    System.out.println(mealOrder);
                    if(mealOrder.hamburger instanceof DeluxBurger){
                        System.out.println("Your total price is: " + mealOrder.hamburger.basePrice);
                    } else {
                        System.out.println("Your total price is: " + mealOrder.getTotalPrice());
                    }

                    menuChoice = -1;
                }
                case 2 ->{
                    mealOrder.getDrink().changeSize(chooseDrinkSize());
                    menuChoice = -1;
                }
                case 3 -> {
                    mealOrder.getHamburger().addTopping(chooseTopping());
                    menuChoice = -1;
                }
            }
        }
    }

    public static MealOrder createCustom(boolean isDeluxe){

        String hamburgerType;
        String drinkType;
        String drinkSize;
        String sideItemType;
        int numberOfToppings;
        Hamburger hamburger;

        Scanner scanner = new Scanner(System.in);
        int menuChoice = -1;

        while(menuChoice != 1 && menuChoice != 2 && menuChoice != 3 && menuChoice != 4 && menuChoice != 5) {
            System.out.println("""
                    \nWhat burger would you like to order? Enter:
                    1) "Classic Burger" for 10
                    2) "Cheeseburger" for 11
                    3) "Chicken Burger" for 13
                    4) "Bacon Burger" for 15
                    5) "Fat Burger" for 17""");
            try {
                menuChoice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number...");
            }
        }
        switch (menuChoice){
            case 1 -> hamburgerType = "Classic Burger";
            case 2 -> hamburgerType = "Cheeseburger";
            case 3 -> hamburgerType = "Chicken Burger";
            case 4 -> hamburgerType = "Bacon Burger";
            case 5 -> hamburgerType = "Fat Burger";
            default -> hamburgerType = "NULL";
        }
        if(isDeluxe){
            hamburger = new DeluxBurger(hamburgerType);
        } else {
            hamburger = new Hamburger(hamburgerType, false);
        }
        menuChoice = -1;

        if(hamburger instanceof DeluxBurger){
            while(menuChoice != 0 && menuChoice != 1 && menuChoice != 2 && menuChoice != 3 && menuChoice != 4 && menuChoice != 5){
                System.out.println("\nHow many Toppings would you like to add? 0, 1, 2, 3, 4 or 5?: ");
                try {
                    menuChoice = Integer.parseInt(scanner.nextLine());
                } catch (NumberFormatException e) {
                    System.out.println("Please enter a valid number...");
                }
            }
        }else{
            while(menuChoice != 0 && menuChoice != 1 && menuChoice != 2 && menuChoice != 3){
                System.out.println("\nHow many Toppings would you like to add? 0, 1, 2 or 3?: ");
                try {
                   menuChoice = Integer.parseInt(scanner.nextLine());
                } catch (NumberFormatException e) {
                    System.out.println("Please enter a valid number...");
                }
            }
        }

        numberOfToppings = menuChoice;
        while(numberOfToppings != 0){
            hamburger.addTopping(chooseTopping());
            numberOfToppings--;
        }
        menuChoice = -1;

        while(menuChoice != 1 && menuChoice != 2 && menuChoice != 3 && menuChoice != 4) {
            System.out.println("""
                    \nWhat drink would you like to order? Enter:
                    1) "Cola"
                    2) "Sprite"
                    3) "Fanta"
                    4) "Beer" """);         //Make beer only large size for fun
            try {
                menuChoice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number...");
            }
        }
        switch (menuChoice){
            case 1 -> drinkType = "Cola";
            case 2 -> drinkType = "Sprite";
            case 3 -> drinkType = "Fanta";
            case 4 -> drinkType = "Beer";
            default -> drinkType = "NULL";
        }
        menuChoice = -1;

        drinkSize = chooseDrinkSize();

        while(menuChoice != 1 && menuChoice != 2 && menuChoice != 3) {
            System.out.println("""
                    \nWhat side item would you like to order? Enter:
                    1) "Fries"
                    2) "Salad"
                    3) "Chicken Nuggets" """);
            try {
                menuChoice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number...");
            }
        }
        switch (menuChoice){
            case 1 -> sideItemType = "Fries";
            case 2 -> sideItemType = "Salad";
            case 3 -> sideItemType = "Chicken Nuggets";
            default -> sideItemType = "NULL";
        }

        return new MealOrder(hamburger, new Drink(drinkType, drinkSize), new SideItem(sideItemType));
    }

    public MealOrder() {

        this(new Hamburger("Classic Burger", false), new Drink("Cola", "Small"), new SideItem("Fries"));
    }

    private MealOrder(Hamburger hamburger, Drink drink, SideItem sideItem) {

        this.hamburger = hamburger;
        this.drink = drink;
        this.sideItem = sideItem;
    }

    private static String chooseTopping (){

        int toppingChoice = -1;
        Scanner scanner = new Scanner(System.in);
        while(toppingChoice !=1 && toppingChoice!=2 && toppingChoice!=3 && toppingChoice!=4
                && toppingChoice!=5 && toppingChoice!=6){
            System.out.println("""
                            \nWhat topping would you like to add? Enter:
                            1) Onion
                            2) Egg
                            3) Bacon
                            4) Cheese
                            5) Tomato
                            6) Pickle""");
            try{
                toppingChoice = Integer.parseInt(scanner.nextLine());
            }catch(NumberFormatException e){
                System.out.println("Please enter a valid number...");
            }
        }
        return switch (toppingChoice){
            case 1 -> "onion";
            case 2 -> "egg";
            case 3 -> "bacon";
            case 4 -> "cheese";
            case 5 -> "tomato";
            case 6 -> "pickle";
            default -> "NULL";
        };
    }

    private static String chooseDrinkSize(){

        int drinkSize = 0;
        Scanner scanner = new Scanner(System.in);
        while(drinkSize != 1 && drinkSize != 2 && drinkSize != 3){
            System.out.println("""
                            \nWhat size would you like to get? Enter:
                            1) Small
                            2) Medium
                            3) Large""");
            try{
                drinkSize = Integer.parseInt(scanner.nextLine());
            }catch(NumberFormatException e){
                System.out.println("Please enter a valid number...");
            }
        }
        return switch(drinkSize){
            case 1 -> "Small";
            case 2 -> "Medium";
            case 3 -> "Large";
            default -> "NULL";
        };
    }

    public double getTotalPrice(){
                                                    // Add formatting to 2 decimal points
        double totalPrice = 0;
        totalPrice += drink.getPrice();
        totalPrice += sideItem.getPrice();
        totalPrice += hamburger.getPrice();
        return totalPrice;
    }

    public Hamburger getHamburger() {

        return hamburger;
    }

    public Drink getDrink() {

        return drink;
    }

    @Override
    public String toString() {

        if(this.hamburger instanceof DeluxBurger){
            return String.format("""
                Your order is:
                    \u2022Hamburger: %s
                    \u2022Drink: %s %s
                    \u2022SideItem: %s""", this.hamburger, this.drink.getSize() ,this.drink.getType(), this.sideItem.getType());
        }
        return String.format("""
                Your order is:
                    \u2022Hamburger: %s
                    \u2022Drink: %s
                    \u2022SideItem: %s""", this.hamburger, this.drink, this.sideItem);
    }
}
