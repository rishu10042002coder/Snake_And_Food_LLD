package GameState;

public interface GameState {

    public void play(GameContext gameContext);
    public void pause(GameContext gameContext);
    public void gameOver(GameContext gameContext);
}
