package FoodFactory;

import CommonEnums.FoodType;
import FoodFactory.ConcreteFood.BonusFood;
import FoodFactory.ConcreteFood.NormalFood;

public class FoodFactory {

    public static Food createFood(FoodType foodType) {

        switch (foodType) {
            case NORMAL:
                return new NormalFood(foodType);
            case BONUS:
                return new BonusFood(foodType);
            default:
                throw new IllegalArgumentException("Invalid food type");
        }
    }
}
