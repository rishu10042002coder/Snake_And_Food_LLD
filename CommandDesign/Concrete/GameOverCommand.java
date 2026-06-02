package CommandDesign.Concrete;

import CommandDesign.Command;
import CommonEntity.SnakeAndFood;

public class GameOverCommand extends Command {
    public GameOverCommand(SnakeAndFood snakeAndFood) {
        super(snakeAndFood);
    }

    @Override
    public void execute() {
        snakeAndFood.clickOnGameOver();
    }
}
