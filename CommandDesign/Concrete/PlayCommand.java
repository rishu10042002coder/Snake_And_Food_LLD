package CommandDesign.Concrete;

import CommandDesign.Command;
import CommonEntity.SnakeAndFood;

public class PlayCommand extends Command {

    public PlayCommand(SnakeAndFood snakeAndFood) {
        super(snakeAndFood);
    }

    @Override
    public void execute() {
        snakeAndFood.clickOnPlay();
    }

}
