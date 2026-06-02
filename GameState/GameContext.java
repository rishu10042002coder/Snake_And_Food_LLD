package GameState;


import GameState.ConcreteGameState.InProgress;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class GameContext {

    private GameState gameState;
    public GameContext() {
        this.gameState = new InProgress();
    }

    public void play(){
        gameState.play(this);
    }
    public void pause(){
        gameState.pause(this);
    }
    public void gameOver(){
        gameState.gameOver(this);
    }
}
