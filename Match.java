import java.util.Optional;
import java.util.Scanner;

public class Match{
    private Board board;
    private GameUI ui;
    private Player p1, p2;
    private Player currentPlayer;

    public Match(Scanner scanner) {
        this.board = new Board();
        this.ui = new GameUI(scanner);
    }

    public void setup() {
        this.p1 = new Player(ui.requestName("primer"), 'X');
        this.p2 = new Player(ui.requestName("segundo"), 'O');
        this.currentPlayer = p1;
    }

    public void play() {
        this.setup();

        while(true) {
            executeTurn(currentPlayer);

            if(board.hasWinner()) {
                ui.clear();
                ui.showTitle();
                ui.renderBoard(board);
                ui.showVictory(currentPlayer.name());
                break;
            }

            if(board.isFull()) {
                ui.clear();
                ui.showTitle();
                ui.renderBoard(board);
                ui.showDraw();
                break;
            }

            switchPlayer();
        }
    }

    private void executeTurn(Player currentPlayer) {
        String error = null;

        while (true) {
            this.ui.clear();
            this.ui.showTitle();
            this.ui.renderBoard(board);

            if(error != null) {
                this.ui.showErrorMessage(error);
            }

            Optional<Coordinate> coordinateBox = Coordinate.fromInput(ui.requestMove(currentPlayer.name()));

            if(coordinateBox.isEmpty()) {
                error = "Error: Formato no reconocido, debes escribir fila y columna separadas por un espacio (Ejemplo: 1 2).";
                continue;
            }

            if(!board.putCharAt(coordinateBox.get(), currentPlayer.symbol())) {
                error = "Error: La casilla indroducida ya esta ocupada.";
                continue;
            }

            break;
        }
    }

    private void switchPlayer() {
        this.currentPlayer = (this.currentPlayer == p1) ? p2 : p1;
    }
}