package ChainOfResponsibiltyForCollision.ConcreteHandler;

import ChainOfResponsibiltyForCollision.Handler;
import CommonEntity.Board;
import CommonEntity.Cell;
import CommonEntity.Snake;
import CommonEnums.Direction;

import java.util.List;

public class BodyHandler extends Handler {

    @Override
    public boolean handle(Snake snake, Board board, Direction direction){
        List<Integer> newCoordinates = getNextPosition(snake, direction);
        int newRow = newCoordinates.get(0);
        int newCol = newCoordinates.get(1);
        Cell nextCell = board.getCell(newRow,newCol);
        return nextCell.snakeBodyPresent();
    }
}
