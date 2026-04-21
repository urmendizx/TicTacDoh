import java.util.Scanner;

public class TicTacDoh {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Match match = new Match(scanner);
        
        match.play();
        scanner.close();
    }
}