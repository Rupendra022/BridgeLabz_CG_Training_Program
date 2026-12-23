// 5. Daily Profit Best Unbroken Streak Total
// Scenario
// Shop owner Harish records daily net profit/loss across 8 bumpy days: [-2, 1, -3, 4, -1, 2, 1, -5] hundreds. He wants to know the highest combined total earned across any single unbroken run of consecutive days.
// Track current streak sum resetting to current day whenever adding yesterday makes things worse, keeping the all-time best streak seen.
// 1. Extend or Restart: Choose max(current day alone, running streak + current day).
// 2. Peak Total: Save and print the maximum unbroken streak total.
// Problem Requirement
// Find the largest sum earned across any contiguous stretch of daily profit/loss entries.
// Sample Input


// Daily Profit/Loss: [-2, 1, -3, 4, -1, 2, 1, -5]
// Sample Output


// Best Unbroken Streak Total: 6
import java.util.* ; 
class Main
{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int days = sc.nextInt();
		
		int[] entries = new int[days];
		for(int i = 0 ; i<days ; i++){
		    entries[i] = sc.nextInt();
		}
		
		// -ve >- loss || +ve >- profit 
		int curr = 0;
		int max = Integer.MIN_VALUE;
		for(int i = 0 ; i<days ; i++){
		    curr += entries[i];
		    max = Math.max(max,curr);
		    
		    if(curr<0) curr = 0 ; 
		}
		
       
		System.out.println(max);
	}
}