package machine;

public enum CoffeeType {
    ESPRESSO(1, 250, 0, 16),
    LATTE(2, 350, 75, 20),
    CAPPUCCINO(3, 200, 100, 12);

    // numeric value of type
    private final int value;

    // water required for 1 cup of coffee
    private final int requiredWater;

    // milk required for 1 cup of coffee
    private final int requiredMilk;

    // beans required for 1 cup of coffee
    private final int requiredBeans;

    CoffeeType(int value, int requiredWater, int requiredMilk, int requiredBeans) {
        this.value = value;
        this.requiredWater = requiredWater;
        this.requiredMilk = requiredMilk;
        this.requiredBeans = requiredBeans;
    }

    public static CoffeeType getCoffeeType(int value) {
        for (CoffeeType coffeeType : CoffeeType.values()) {
            if (coffeeType.getValue() == value) {
                return coffeeType;
            }
        }

        return null;
    }

    public int getRequiredWater() {
        return requiredWater;
    }

    public int getRequiredMilk() {
        return requiredMilk;
    }

    public int getRequiredBeans() {
        return requiredBeans;
    }

    public int getValue() {
        return value;
    }

    @Override
    public String toString() {
        return Integer.toString(value);
    }
}
