package CommonEnums;

public enum FoodType {
    NORMAL(1),
    BONUS(5),
    NO_FOOD(0);

    private int value;
    FoodType(int value) {
        this.value = value;
    }
    public int getValue() {
        return value;
    }
}
