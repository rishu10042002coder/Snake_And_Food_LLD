package CommonEntity;


import CommonEnums.FoodType;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class Cell {

    private int row,col;
    private FoodType foodType;
    private boolean hasSnakeBody;

    public Cell(int row, int col) {
        this.row = row;
        this.col = col;
        this.foodType = FoodType.NO_FOOD;
        this.hasSnakeBody = false;
    }

    public void addSnakeBody() {
        this.hasSnakeBody = true;
    }
    public void removeSnakeBody() {
        this.hasSnakeBody = false;
    }
    public void addFood(FoodType foodType) {
        this.foodType = foodType;
    }
    public void removeFood() {
        this.foodType = FoodType.NO_FOOD;
    }
    public boolean snakeBodyPresent() {
        return this.hasSnakeBody;
    }
}
