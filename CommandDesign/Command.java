package CommandDesign;

import CommonEntity.SnakeAndFood;

public abstract class Command {
    protected SnakeAndFood snakeAndFood;
    public Command(SnakeAndFood snakeAndFood) {
        this.snakeAndFood = snakeAndFood;
    }
    public abstract void execute();
}
