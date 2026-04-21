import java.util.Optional;

public record Coordinate(int row, int column) {
    public Coordinate {
        if(row < 1 || row > 3 || column < 1 || column > 3) {
            throw new IllegalArgumentException("Error: La fila y la columna deben estar entre 1 y 3");
        }
    }

    public static Optional<Coordinate> fromInput(String input) {
        if(input == null || !input.matches("^[1-3] [1-3]$")) {
            return Optional.empty();
        }
        
        return Optional.of(new Coordinate(Character.getNumericValue(input.charAt(0)), Character.getNumericValue(input.charAt(2)))); 
    }

    public int rowIndex() {
        return row - 1;
    }

    public int colIndex() {
        return column - 1;
    }    
}