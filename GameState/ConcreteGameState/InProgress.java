package GameState.ConcreteGameState;

import GameState.*;

public class InProgress implements GameState {

    @Override
    public void play(GameContext gameContext) {
        System.out.println("Game is already On");
    }
    @Override
    public void pause(GameContext gameContext) {
        System.out.println("Game is Paused");
        gameContext.setGameState(new Paused());
    }

    @Override
    public void gameOver(GameContext gameContext) {
        System.out.println("Game is over");
        gameContext.setGameState(new GameOver());
    }
}
