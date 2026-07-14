package machine;

public class CoffeeMachine {
    private int cups;
    private int water;
    private int milk;
    private int beans;
    private int money;
    private int cycles = 0;

    public CoffeeMachine() {
        cups = 9;
        water = 400;
        milk = 540;
        beans = 120;
        money = 550;
    }

    public void clean() {
        cycles = 0;
    }

    public void vendCoffee(CoffeeType type) {
        switch (type) {
            case ESPRESSO:
                addMoney(4);
                makeEspresso();
                break;
            case LATTE:
                addMoney(7);
                makeLatte();
                break;
            case CAPPUCCINO:
                addMoney(6);
                makeCappuccino();
                break;
        }
    }

    public boolean canVendCoffee() {
        return cycles < 10;
    }

    private void makeCappuccino() {
        water -= CoffeeType.CAPPUCCINO.getRequiredWater();
        milk -= CoffeeType.CAPPUCCINO.getRequiredMilk();
        beans -= CoffeeType.CAPPUCCINO.getRequiredBeans();
        cups -= 1;
        cycles += 1;
    }

    public ResourceAvailability canMakeCappuccino() {
        return getResourceAvailability(
                CoffeeType.CAPPUCCINO.getRequiredWater(),
                CoffeeType.CAPPUCCINO.getRequiredMilk(),
                CoffeeType.CAPPUCCINO.getRequiredBeans());
    }

    private ResourceAvailability getResourceAvailability(
            int waterRequiredForCappuccino, int milkRequiredForCappuccino, int beansRequiredForCappuccino) {
        if (!hasCup()) {
            return new ResourceAvailability(Resource.CUPS, false);
        }
        if (!hasWater(waterRequiredForCappuccino)) {
            return new ResourceAvailability(Resource.WATER, false);
        }
        if (!hasMilk(milkRequiredForCappuccino)) {
            return new ResourceAvailability(Resource.MILK, false);
        }
        if (!hasBeans(beansRequiredForCappuccino)) {
            return new ResourceAvailability(Resource.BEANS, false);
        }
        return new ResourceAvailability(Resource.ALL, true);
    }

    private void makeLatte() {
        water -= CoffeeType.LATTE.getRequiredWater();
        milk -= CoffeeType.LATTE.getRequiredMilk();
        beans -= CoffeeType.LATTE.getRequiredBeans();
        cups -= 1;
        cycles += 1;
    }

    public ResourceAvailability canMakeLatte() {
        return getResourceAvailability(
                CoffeeType.LATTE.getRequiredWater(),
                CoffeeType.LATTE.getRequiredMilk(),
                CoffeeType.LATTE.getRequiredBeans());
    }

    private void makeEspresso() {
        water -= CoffeeType.ESPRESSO.getRequiredWater();
        beans -= CoffeeType.ESPRESSO.getRequiredBeans();
        cups -= 1;
        cycles += 1;
    }

    public ResourceAvailability canMakeEspresso() {
        return getResourceAvailability(
                CoffeeType.CAPPUCCINO.getRequiredWater(),
                0,
                CoffeeType.CAPPUCCINO.getRequiredBeans());
    }

    private boolean hasCup() {
        return cups >= 1;
    }

    private boolean hasWater(int requiredWater) {
        return water >= requiredWater;
    }

    private boolean hasMilk(int requiredMilk) {
        return milk >= requiredMilk;
    }

    private boolean hasBeans(int requiredBeans) {
        return beans >= requiredBeans;
    }

    private void addMoney(int money) {
        this.money += money;
    }

    public void fillCoffeeMachine(int water, int milk, int beans, int cups) {
        this.cups += cups;
        this.water += water;
        this.milk += milk;
        this.beans += beans;
    }

    public int takeAllMoney() {
        var allMoney = money;
        money = 0;
        return allMoney;
    }

    public void displayMachineStatus() {
        System.out.println("The coffee machine has:");
        System.out.printf("%d ml of water\n", water);
        System.out.printf("%d ml of milk\n", milk);
        System.out.printf("%d g of coffee beans\n", beans);
        System.out.printf("%d disposable cups\n", cups);
        System.out.printf("$%d of money", money);
        System.out.println();
    }
}