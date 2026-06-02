package FoodFactory;


import CommonEnums.FoodType;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter@Setter
public abstract class Food {
    protected FoodType foodType;
    protected int value;
    public Food(FoodType foodType) {
        this.foodType = foodType;
    }
}
