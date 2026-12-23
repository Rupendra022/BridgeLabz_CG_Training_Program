import java.util.*;

class Main {

    public static  List<Integer> spiralOrder(int[][] m) {

        ArrayList<Integer> lst = new ArrayList<>();

        int t = 0;
        int b = m.length - 1;
        int l = 0;
        int r = m[0].length - 1;

        int dir = 0;

        while (t <= b && l <= r) {

            if (dir == 0) {

                // Traverse top row: Left to Right
                for (int i = l; i <= r; i++) {
                    lst.add(m[t][i]);
                }
                t++;

            } else if (dir == 1) {

                // Traverse right column: Top to Bottom
                for (int i = t; i <= b; i++) {
                    lst.add(m[i][r]);
                }
                r--;

            } else if (dir == 2) {

                // Traverse bottom row: Right to Left
                for (int i = r; i >= l; i--) {
                    lst.add(m[b][i]);
                }
                b--;

            } else if (dir == 3) {

                // Traverse left column: Bottom to Top
                for (int i = b; i >= t; i--) {
                    lst.add(m[i][l]);
                }
                l++;
            }

            // Change direction
            dir = (dir + 1) % 4;
        }

        return lst;
    }

   
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter row & col: ");
        int row = sc.nextInt();
        int col = sc.nextInt();

        int[][] mat = new int[row][col];

        System.out.println("Enter Matrix elements:");

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                mat[i][j] = sc.nextInt();
            }
        }

        System.out.println(spiralOrder(mat));

   
    }
}