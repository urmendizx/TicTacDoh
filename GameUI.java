import java.util.Scanner;

public class GameUI{
    private static final String CLEAR = "\033[H\033[2J";
    private static final String CYAN = "\u001B[36m";
    private static final String WHITE = "\u001B[0m";
    private static final String RED = "\u001B[31m";
    private static final String BLUE = "\u001B[34m";
    private static final String GREEN = "\u001B[32m";
    private static final String YELLOW = "\u001B[33m";

    private static final String TITLE = "----- Tic - Tac - D'oh -----";

    private final Scanner scanner;

    public GameUI(Scanner scanner) {
        this.scanner = scanner;
    }

    public void clear() {
        System.out.print(CLEAR);
    }

    public void showTitle() {
        System.out.println(CYAN + TITLE + WHITE + "\n");
    }

    public void renderBoard(Board board) {
        StringBuilder sb = new StringBuilder();

        for(int i = 0; i < 3; i++) {
            sb.append("\t   ");

            for(int j = 0; j < 3; j++) {
                char symbol = board.getCharAt(i, j);

                switch (symbol) {
                    case 'X' -> sb.append(RED).append(symbol).append(WHITE);
                    case 'O' -> sb.append(BLUE).append(symbol).append(WHITE);
                    default -> sb.append(symbol);
                }

                if(j < 2) {
                    sb.append("|");
                }
            }

            if(i < 2) {
                sb.append("\n\t   -----\n");
            }   
        }

        System.out.println(sb.toString() + '\n');
    }

        public String requestName(String order) {
            String name = "";
            String error = null;

            while (name.isBlank()) {
                this.clear();
                this.showTitle();

                if(error != null) {
                    this.showErrorMessage(error);
                }

                System.out.print("> Introduce el nombre del " + order + " jugador: ");
                name = scanner.nextLine().trim();
                error = "Error: El nombre no puede estar vacio.";
            }

            return name;
        }

        public String requestMove(String playerName) {
            System.out.print("> Turno de " + playerName + ": ");
            return this.scanner.nextLine();
        }

        public void showErrorMessage(String error) {
            System.out.println(RED + error + WHITE + '\n');
        }

        public void showVictory(String playerName) {
            System.out.println(GREEN + playerName + " ha ganado.\n");
        }

        public void showDraw() {
            System.out.println(YELLOW + "Es un empate.\n");
        }
    }