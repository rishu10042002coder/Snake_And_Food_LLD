package CommonEntity;


import CommonEnums.FoodType;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class Board {
    private Cell board[][];
    private int size;
    public Board(int size){
        this.size = size;
        board = new Cell[size][size];
        for(int i = 0; i < size; i++){
            for(int j = 0; j < size; j++){
                board[i][j] = new Cell(i,j);
            }
        }
    }

    public Cell getCell(int i, int j){
        return board[i][j];
    }
    public void printBoard(Board board,Snake snake) {

        int size = board.getSize();
        Cell head = snake.getHead();

        printHorizontalBorder(size);

        for (int i = 0; i < size; i++) {
            System.out.print("| ");
            for (int j = 0; j < size; j++) {
                Cell cell = board.getCell(i, j);
                System.out.print(getCellSymbol(cell, head) + " ");
            }
            System.out.println("|");
        }

        printHorizontalBorder(size);
    }

    private static void printHorizontalBorder(int size) {
        System.out.print("+ ");
        for (int i = 0; i < size; i++) {
            System.out.print("--");
        }
        System.out.println("+");
    }

    private static String getCellSymbol(Cell cell, Cell head) {
        if (cell == head) {
            return "H";   // Snake Head
        }
        if (cell.snakeBodyPresent()) {
            return "S";   // Snake Body
        }
        if (cell.getFoodType() != FoodType.NO_FOOD) {
            switch (cell.getFoodType()) {
                case NORMAL:
                    return "F";
                case BONUS:
                    return "B";
                default:
                    return "F";
            }
        }
        return ".";       // Empty
    }
}
