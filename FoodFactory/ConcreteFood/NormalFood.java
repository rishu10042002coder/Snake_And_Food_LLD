package FoodFactory.ConcreteFood;

import CommonEnums.FoodType;
import FoodFactory.Food;

public class NormalFood extends Food {
    public NormalFood(FoodType foodType) {
        super(foodType);
        this.value = 1;
    }
}
