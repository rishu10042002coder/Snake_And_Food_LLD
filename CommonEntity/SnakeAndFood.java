package CommonEntity;


import ChainOfResponsibiltyForCollision.HandlerChain;
import CommonEnums.Direction;
import CommonEnums.FoodType;
import GameState.*;
import GameState.ConcreteGameState.InProgress;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.Random;
import java.util.Scanner;

@Data
@Getter
@Setter
public class SnakeAndFood {
    private Board board;
    private Snake snake;
    private GameContext gameContext;
    private HandlerChain handlerChain;

    private int bonusFoodCounter;
    private int score;

    public SnakeAndFood(int size){
        this.board = new Board(size);
        this.handlerChain = new HandlerChain();
        this.bonusFoodCounter = 0;
        this.score = 0;
        this.gameContext = new GameContext();
        this.snake = new Snake();
        this.snake.addBody(board.getCell(0,0));
        Cell foodCell = getFoodCell();
        foodCell.setFoodType(FoodType.NORMAL);
        bonusFoodCounter++;
    }

    public void play(){
        while(gameContext.getGameState() instanceof InProgress){
            board.printBoard(board,snake);
            System.out.println("Score: " + score);
            Scanner sc = new Scanner(System.in);
            String direction = sc.nextLine();
            Direction directionEnum;

            if(direction.equals("W")){
                directionEnum = Direction.UP;
            }
            else if(direction.equals("S")){
                directionEnum = Direction.DOWN;
            }
            else if(direction.equals("A")){
                directionEnum = Direction.LEFT;
            }
            else{
                directionEnum = Direction.RIGHT;
            }

            if(handlerChain.handle(snake,board,directionEnum)){
                System.out.println("Game over!! You touched the boundary or snake body");
                gameContext.gameOver();
            }
            else{
                Cell nextCell = getNextCell(snake.getHead(),directionEnum);
                if(nextCell.getFoodType()!= FoodType.NO_FOOD){
                    score += nextCell.getFoodType().getValue();
                    Cell foodCell = getFoodCell();
                    if(bonusFoodCounter==5){
                        foodCell.setFoodType(FoodType.BONUS);
                        bonusFoodCounter=0;
                    }
                    else{
                        foodCell.setFoodType(FoodType.NORMAL);
                        bonusFoodCounter++;
                    }

                    snake.move(nextCell,true);
                    nextCell.setFoodType(FoodType.NO_FOOD);
                }
                else
                snake.move(nextCell,false);
            }
        }
    }

    private Cell getFoodCell() {
        Random random = new Random();
        boolean found = false;
        while(!found){
            int row = random.nextInt(board.getSize());
            int col = random.nextInt(board.getSize());
            Cell cell = board.getCell(row,col);
            if(cell.getFoodType()== FoodType.NO_FOOD && !cell.snakeBodyPresent()){
                return cell;
            }

        }
        return null;
    }

    private Cell getNextCell(Cell head, Direction directionEnum) {
        int row = head.getRow();
        int col = head.getCol();
        switch (directionEnum) {
            case UP:
                row--;
                break;
            case DOWN:
                row++;
                break;
            case LEFT:
                col--;
                break;
            case RIGHT:
                col++;
                break;
            default:
                throw new IllegalArgumentException("Invalid direction");
        }
        return board.getCell(row,col);
    }

    public void clickOnPlay() {
        gameContext.play();
        play();
    }

    public void clickOnPause() {
        gameContext.pause();
    }

    public void clickOnGameOver() {
        gameContext.gameOver();
    }
}
