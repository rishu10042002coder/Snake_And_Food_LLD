import CommandDesign.Concrete.GameOverCommand;
import CommandDesign.Concrete.PauseCommand;
import CommandDesign.Concrete.PlayCommand;
import CommonEntity.SnakeAndFood;

public class SnakeAndFoodDemo {
    public static void main(String[] args) {
        SnakeAndFood game = new SnakeAndFood(5);
        PlayCommand play = new PlayCommand(game);
        PauseCommand pause = new PauseCommand(game);
        GameOverCommand gameOver = new GameOverCommand(game);
        play.execute();
    }
}
