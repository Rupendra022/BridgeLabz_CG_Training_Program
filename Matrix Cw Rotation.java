// 2. Grid 90-Degree Clockwise Floor Plan Rotator
// Scenario
// Architect Diya rotates a 3-by-3 floor-plan grid ([[1,2,3],[4,5,6],[7,8,9]]) exactly 90 degrees clockwise so the top entrance faces right instead.
// Swap row and column positions, then reverse every row left-to-right to achieve the crisp 90-degree clockwise rotation in place.
// Two-Step Rotation: First flip across main diagonal, then reverse each row left to right.
// Print: Display all 3 rotated rows.
// Problem Requirement
// Rotate a 3-by-3 square grid 90 degrees clockwise in place and print the rotated rows.
// Sample Input


// Original: [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
// Sample Output


// Rotated 90 Clockwise:
// [7, 4, 1]
// [8, 5, 2]
// [9, 6, 3]


import java.util.* ; 

class Main
{
    public static void matrixRotator(int[][] mat) {
        
        
       // for the 90 degree cw rotate of matix 
       //Two Steps : 
       // first step : Transpose of the matrix : row -> col 
       // 1 2 3       1 4 7 
       // 4 5 6   >-  2 5 8 
       // 7 8 9       3 6 9 
       int r = mat.length ; 
       int c = mat[0].length ; 
       for(int i = 0 ; i<r ; i++){
           for(int j = i+1 ; j<c ; j++){
               int temp = mat[i][j];
               mat[i][j] = mat[j][i];
               mat[j][i] = temp ; 
               
           }
       }
       
       // Second step >- Reverse each row now 
       // 1 4 7       7 4 1 
       // 2 5 8   >-  8 5 2 
       // 3 6 9       9 6 3 
       
       for(int i = 0 ; i<c ; i++){
           int left = 0 ; 
           int right = c-1 ; 
           while(left<=right){
               int temp = mat[i][left];
               mat[i][left] = mat[i][right];
               mat[i][right] = temp ; 
               
               left++ ; 
               right-- ; 
           }
       }
       
       // Printing op 
       for(int i = 0 ; i<r ; i++){
		    for(int j = 0 ; j<c ; j++){
		        System.out.print(mat[i][j]+" ");
		    }
		    System.out.println();
		}
		
       
       
    }
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		// Rotate matrix by 90 cw direction >- 
		// 1 2 3       7  4 1 
       //  4 5 6   >-  8  5 2
       //  7 8 9       9  6 3
		
		System.out.print("Enter row & col for matrix:");
		int row = sc.nextInt();
		int col = sc.nextInt();
		
		int[][] mat = new int[row][col];
		
		System.out.println("Enter Matrix elements:");
		for(int i = 0 ; i<row ; i++){
		    for(int j = 0 ; j<col ; j++){
		        mat[i][j] = sc.nextInt();
		    }
		}
		
		matrixRotator(mat);

	}
}
