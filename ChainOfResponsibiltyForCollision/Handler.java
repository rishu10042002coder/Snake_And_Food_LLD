package ChainOfResponsibiltyForCollision;

import CommonEntity.Board;
import CommonEntity.Cell;
import CommonEntity.Snake;
import CommonEnums.Direction;

import java.util.Arrays;
import java.util.List;

public abstract class Handler {
    protected abstract boolean handle(Snake snake, Board board, Direction direction);

    protected List<Integer> getNextPosition(Snake snake, Direction direction){
        Cell headCell = snake.getHead();
        int currentRow = headCell.getRow();
        int currentCol = headCell.getCol();
        if(direction == Direction.UP){
            currentRow--;
        }
        else if(direction == Direction.DOWN){
            currentRow++;
        }
        else if(direction == Direction.LEFT){
            currentCol--;
        }
        else if(direction == Direction.RIGHT){
            currentCol++;
        }

        return Arrays.asList(currentRow, currentCol);
    }
}
