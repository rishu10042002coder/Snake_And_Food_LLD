package CommonEntity;


import CommonEnums.FoodType;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;

@Data
@Getter
@Setter
public class Snake {

    private Deque<Cell> snakeBody;
    private int size;

    public Snake() {
        this.size = 1;
        this.snakeBody = new LinkedList<Cell>();

    }

    public Cell getHead() {
        return this.snakeBody.peekFirst();
    }
    public Cell getTail() {
        return this.snakeBody.peekLast();
    }

    public void move(Cell newCell,boolean hasFood){
        snakeBody.addFirst(newCell);
        newCell.addSnakeBody();
        if(hasFood){
            size++;
        }
        if(size>=1 && !hasFood){
            Cell tail = getTail();
            snakeBody.removeLast();
            tail.removeSnakeBody();
        }
    }

    public void addBody(Cell cell) {
        snakeBody.addFirst(cell);
    }
}
