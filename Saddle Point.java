// 3. Terrain Map Saddle-Point Lookout Spotter
// Scenario
// Hiker Arjun searches a 3-by-3 elevation grid ([[3,7,8],[9,11,13],[15,16,17]]) for a special saddle lookout—a point that is strictly the lowest elevation in its own row AND simultaneously the highest elevation in its own column.
// Check each row's minimum value and verify whether that exact cell is also the maximum in its column.
// 1. Dual Condition: Cell must be minimum in its row and maximum in its column.
// 2. Output: Print the value and 1-based row/column position.
// Problem Requirement
// Find the saddle point (row minimum and column maximum) inside a 3-by-3 elevation grid.
// Sample Input


// Grid: [[3, 7, 8], [9, 11, 13], [15, 16, 17]]
// Sample Output



// Saddle Point: 15 at (Row 3, Col 1)


import java.util.*;

class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[][] mat = new int[n][n];

        // Input matrix
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                mat[i][j] = sc.nextInt();
            }
        }

        int[] rowMin = new int[n];
        int[] colMax = new int[n];

        // Initialize arrays
        Arrays.fill(colMax, Integer.MIN_VALUE);

        // Find row minimum and column maximum
        for (int i = 0; i < n; i++) {

            rowMin[i] = Integer.MAX_VALUE;

            for (int j = 0; j < n; j++) {

                rowMin[i] = Math.min(rowMin[i], mat[i][j]);

                colMax[j] = Math.max(colMax[j], mat[i][j]);
            }
        }

        boolean found = false;

        // Check saddle points
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {

                if (mat[i][j] == rowMin[i] &&
                    mat[i][j] == colMax[j]) {

                    System.out.println(
                        "Saddle Point: " + mat[i][j] +
                        " at (Row " + (i + 1) +
                        ", Col " + (j + 1) + ")"
                    );

                    found = true;
                }
            }
        }

        if (!found) {
            System.out.println("No Saddle Point Found");
        }

     
    }
}