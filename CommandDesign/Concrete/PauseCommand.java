package CommandDesign.Concrete;

import CommandDesign.Command;
import CommonEntity.SnakeAndFood;

public class PauseCommand extends Command {
    public PauseCommand(SnakeAndFood snakeAndFood) {
        super(snakeAndFood);
    }

    @Override
    public void execute() {
        snakeAndFood.clickOnPause();
    }
}
