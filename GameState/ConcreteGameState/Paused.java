package GameState.ConcreteGameState;

import GameState.GameContext;
import GameState.GameState;

public class Paused implements GameState {
    @Override
    public void play(GameContext gameContext) {
        System.out.println("Resuming the Game");
        gameContext.setGameState(new InProgress());
    }
    @Override
    public void pause(GameContext gameContext) {
        System.out.println("Game is already Paused");
    }

    @Override
    public void gameOver(GameContext gameContext) {
        System.out.println("Game is over");
        gameContext.setGameState(new GameOver());
    }
}
