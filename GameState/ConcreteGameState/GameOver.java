package GameState.ConcreteGameState;

import GameState.GameContext;
import GameState.GameState;

public class GameOver implements GameState {
    @Override
    public void play(GameContext gameContext) {
        System.out.println("Game is already ended");
    }
    @Override
    public void pause(GameContext gameContext) {
        System.out.println("Game is already ended");
    }

    @Override
    public void gameOver(GameContext gameContext) {
        System.out.println("Game is already ended");
    }
}
