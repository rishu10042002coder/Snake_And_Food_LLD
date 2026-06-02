package FoodFactory.ConcreteFood;

import CommonEnums.FoodType;
import FoodFactory.Food;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class BonusFood extends Food {

    public BonusFood(FoodType foodType) {
        super(foodType);
        this.value = 5;
    }
}
