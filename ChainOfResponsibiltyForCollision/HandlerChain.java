package ChainOfResponsibiltyForCollision;

import ChainOfResponsibiltyForCollision.ConcreteHandler.BodyHandler;
import ChainOfResponsibiltyForCollision.ConcreteHandler.BoundaryHandler;
import CommonEntity.Board;
import CommonEntity.Snake;
import CommonEnums.Direction;

import java.util.ArrayList;
import java.util.List;

public class HandlerChain {

    private List<Handler> handlers;
    public HandlerChain() {
        this.handlers = new ArrayList<Handler>();
        handlers.add(new BoundaryHandler());
        handlers.add(new BodyHandler());

    }

    public void addHandler(Handler handler) {
        handlers.add(handler);
    }

    public boolean handle(Snake snake, Board board, Direction direction) {
        for (Handler handler : handlers) {
            if (handler.handle(snake, board, direction)) {
                return true;
            }
        }
        return false;
    }
}
