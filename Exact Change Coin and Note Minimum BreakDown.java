// Exact Change Coin & Note Minimum Breakdown
// Scenario
// At Central Metro Vending, customers insert large notes and expect exact change in the fewest Indian notes/coins from Rs 500, 200, 100, 50, 20, 10, 5, 2, and 1.
// Compute change owed when a passenger pays Rs 2000 for a Rs 637 ticket and display the count of each note and coin handed back.
// 1. Change Owed: Paid amount minus ticket fare.
// 2. Greedy Division: Divide and take remainder sequentially from Rs 500 down to Re 1.
// Problem Requirement
// Calculate exact change from Rs 2000 minus Rs 637 broken into standard Rupee denominations.
// Sample Input


// Paid: Rs 2000 | Ticket Fare: Rs 637
// Sample Output


// Change Owed: Rs 1363
// 500x2 | 200x1 | 100x1 | 50x1 | 10x1 | 2x1 | 1x1




import java.util.* ; 
class Main
{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Paid: Rs: ");
		int paid = sc.nextInt();
		
		System.out.print("Ticke Fare: Rs: ");
		int ticketFair = sc.nextInt();
		
		
		int changeOwed = paid - ticketFair ; 
		int[] notes = new int[9];
		notes[0] = 500 ; 
		notes[1] = 200 ;
		notes[2] = 100 ; 
		notes[3] = 50 ; 
		notes[4] = 20 ;
		notes[5] = 10 ; 
		notes[6] = 5 ; 
		notes[7] = 2 ;
		notes[8] = 1 ;
		
		System.out.println("change Owed: Rs "+changeOwed);
		for(int i = 0 ; i<notes.length ; i++){
		    int note = changeOwed/notes[i];
		   if(changeOwed>=notes[i]*note) changeOwed = changeOwed - notes[i]*note ;
		   if(note>0) System.out.print(notes[i]+"x"+note+"| ");
		}
	}
}
