import java.util.Arrays;

public class Board {
    private static final char EMPTY = ' ';

    private char[][] map;

    public Board() {
        this.map = new char[3][3];
        initializeMap();
    }

    private void initializeMap() {
        for (int i = 0; i < 3; i++) {
            Arrays.fill(map[i], EMPTY);
        }
    }

    public char getCharAt(int row, int column) {
        return this.map[row][column];
    }

    public char getCharAt(Coordinate coordinate) {
        return getCharAt(coordinate.rowIndex(), coordinate.colIndex());
    }

    private boolean isCellFree(Coordinate coordinate) {
        return getCharAt(coordinate) == EMPTY;
    }

    public boolean putCharAt(Coordinate coordinate, char symbol) {
        if(isCellFree(coordinate)) {
            this.map[coordinate.rowIndex()][coordinate.colIndex()] = symbol;
            return true;
        } else {
            return false;
        }
    }

    public boolean hasWinner() {
        if(checkRows() || checkColumns() || checkDiagonals()) {
            return true;
        }

        return false;
    }

    private boolean checkRows() {
        for(int i = 0; i < 3; i++) {
            if(this.map[i][0] != EMPTY && this.map[i][0] == this.map[i][1] && this.map[i][0] == this.map[i][2]) return true;
        }

        return false;
    }

    private boolean checkColumns() {
        for(int i = 0; i < 3; i++) {
            if(this.map[0][i] != EMPTY && this.map[0][i] == this.map[1][i] && this.map[0][i] == this.map[2][i]) return true;
        }

        return false;
    }

    private boolean checkDiagonals() {
        if(this.map[0][0] != EMPTY && this.map[0][0] == this.map[1][1] && this.map[0][0] == this.map[2][2]) return true; //Diagonal principal
        if(this.map[0][2] != EMPTY && this.map[0][2] == this.map[1][1] && this.map[0][2] == this.map[2][0]) return true; //Diagonal secundaria

        return false;
    }

    public boolean isFull() {
        for(int i = 0; i < 3; i++) {
            for(int j = 0; j < 3; j++) {
                if(this.map[i][j] == EMPTY) return false;
            }
        }

        return true;
    }
}