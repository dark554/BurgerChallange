import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        System.out.println("\nGreetings traveler!! You made it to a Kadafi's burger fast-food :D You can order a meal but will never eat it xD\n");
        Scanner scanner = new Scanner(System.in);
        int menuChoice = -1;
        while(true){                                                                    //Remove while(true) loop
            while(menuChoice != 1 && menuChoice != 2 && menuChoice != 3 && menuChoice != 9) {              //Replace it with while(menuChoice !=9)
                System.out.println("""
                        What would you like to order? Enter:
                        \u2022 1) for default classic order
                        \u2022 2) for custom order
                        \u2022 3) for custom deluxe order
                        \u2022 9) to Quit""");
                try{
                    menuChoice = Integer.parseInt(scanner.nextLine());
                }catch(NumberFormatException e){
                    System.out.println("Please enter a valid number...");
                }
            }
            if(menuChoice == 9) break;                                                  // Why not switch xD
            if(menuChoice == 1){
                MealOrder mealOrder = new MealOrder();
                MealOrder.changeOrder(mealOrder);
            }if(menuChoice == 2){
                MealOrder mealOrder = MealOrder.createCustom(false);
                MealOrder.changeOrder(mealOrder);
            }if(menuChoice == 3){
                MealOrder mealOrder = MealOrder.createCustom(true);
                MealOrder.changeOrder(mealOrder);
            }

            menuChoice = -1;

        }

    }

}
