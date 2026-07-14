package machine;

import java.util.Scanner;

public class Main {

    private static final CoffeeMachine coffeeMachine = new CoffeeMachine();

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        startCoffeeMachine(input);
        input.close();
    }

    private static void startCoffeeMachine(Scanner input) {
        Action action = getAction(input);

        while (action != Action.EXIT) {
            switch (action) {
                case BUY -> {
                    if (!coffeeMachine.canVendCoffee()) {
                        System.out.println("I need cleaning!");
                        break;
                    }
                    buyCoffee(input);
                }
                case FILL -> fillCoffeeMachine(input);
                case TAKE -> takeMoney();
                case REMAINING -> coffeeMachine.displayMachineStatus();
                case CLEAN -> {
                    coffeeMachine.clean();
                    System.out.println("I have been cleaned!");
                }
            }
            action = getAction(input);
        }
    }

    private static Action getAction(Scanner input) {
        System.out.println("Write action (buy, fill, take, clean, remaining, exit):");
        String a = input.nextLine();
        return Action.valueOf(a.toUpperCase());
    }

    private static void buyCoffee(Scanner input) {
        System.out.println("What do you want to buy? 1 - espresso, 2 - latte, 3 - cappuccino, back - to main menu:");
        String option = input.nextLine();
        if ("back".equals(option)) {
            return;
        }
        int choice = Integer.parseInt(option);
        switch (CoffeeType.getCoffeeType(choice)) {
            case ESPRESSO -> {
                ResourceAvailability resourceAvailability = coffeeMachine.canMakeEspresso();
                displayMessageOrVendCoffee(resourceAvailability, CoffeeType.ESPRESSO);
            }
            case LATTE -> {
                ResourceAvailability resourceAvailability = coffeeMachine.canMakeLatte();
                displayMessageOrVendCoffee(resourceAvailability, CoffeeType.LATTE);
            }
            case CAPPUCCINO -> {
                ResourceAvailability resourceAvailability = coffeeMachine.canMakeCappuccino();
                displayMessageOrVendCoffee(resourceAvailability, CoffeeType.CAPPUCCINO);
            }
            case null -> {
            }
        }
    }

    private static void displayMessageOrVendCoffee(ResourceAvailability resourceAvailability, CoffeeType coffeeType) {
        if (resourceAvailability.available()) {
            System.out.println("I have enough resources, making you a coffee!");
            coffeeMachine.vendCoffee(coffeeType);
            return;
        }
        String msg = "Sorry, not enough %s!".formatted(resourceAvailability.resource());
        System.out.println(msg);
    }

    private static void fillCoffeeMachine(Scanner input) {
        System.out.println("Write how many ml of water you want to add:");
        int ml_water = Integer.parseInt(input.nextLine());
        System.out.println("Write how many ml of milk you want to add:");
        int ml_milk = Integer.parseInt(input.nextLine());
        System.out.println("Write how many grams of coffee beans you want to add:");
        int gm_beans = Integer.parseInt(input.nextLine());
        System.out.println("Write how many disposable cups you want to add:");
        int cups = Integer.parseInt(input.nextLine());
        coffeeMachine.fillCoffeeMachine(ml_water, ml_milk, gm_beans, cups);
    }

    private static void takeMoney() {
        String msg = "I gave you $%d".formatted(coffeeMachine.takeAllMoney());
        System.out.println(msg);
    }
}
