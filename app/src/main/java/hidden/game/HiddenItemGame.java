package hidden.game;


import java.util.HashSet;
import java.util.Set;

public class HiddenItemGame {

    private static final char OBSTACLE = '#';
    private static final char START = 'X';
    private static final char PROBABLE = '$';

    private static final char[][] GRID = {
        {'#', '#', '#', '#', '#', '#', '#', '#'},
        {'#', '.', '.', '.', '.', '.', '.', '#'},
        {'#', '.', '#', '#', '#', '.', '.', '#'},
        {'#', '.', '.', '.', '#', '.', '#', '#'},
        {'#', 'X', '#', '.', '.', '.', '.', '#'},
        {'#', '#', '#', '#', '#', '#', '#', '#'}
    };

    public static void main(String[] args) {
        int startRow = -1, startCol = -1;

        // Cari posisi awal X
        for (int i = 0; i < GRID.length; i++) {
            for (int j = 0; j < GRID[i].length; j++) {
                if (GRID[i][j] == START) {
                    startRow = i;
                    startCol = j;
                }
            }
        }

        Set<String> probableLocations = findProbableLocations(startRow, startCol);

        // Output daftar koordinat
        System.out.println("Probable Coordinate Points:");
        for (String loc : probableLocations) {
            System.out.println("- " + loc);
        }
    }

    private static Set<String> findProbableLocations(int sR, int sC) {
        Set<String> result = new HashSet<>();

        // LUp (North)
        for (int rA = sR - 1; rA >= 0 && GRID[rA][sC] != OBSTACLE; rA--) {
            
            // Right (East)
            for (int cB = sC + 1; cB < GRID[0].length && GRID[rA][cB] != OBSTACLE; cB++) {
                
                // Down (South)
                for (int rC = rA + 1; rC < GRID.length && GRID[rC][cB] != OBSTACLE; rC++) {
                    result.add("[" + rC + ", " + cB + "]");
                }
            }
        }
        return result;
    }

    private static void displayGrid(Set<String> locations) {
        for (int i = 0; i < GRID.length; i++) {
            for (int j = 0; j < GRID[i].length; j++) {
                String currentPos = "[" + i + ", " + j + "]";
                if (locations.contains(currentPos)) {
                    System.out.print(PROBABLE + " ");
                } else {
                    System.out.print(GRID[i][j] + " ");
                }
            }
            System.out.println();
        }
    }
}