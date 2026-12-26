// 10. Number Factorization Prime Building Blocks Printer
// Scenario
// Math tutor Suresh breaks composite shipment IDs—such as 360—into their prime building blocks multiplied together (2, 2, 2, 3, 3, 5). Repeating division starting from divisor 2 cleanly strips every prime factor in ascending order.
// Print all prime factors of 360 in ascending sequence.
// 1. Divide Out Repeatedly: While divisible by d, record d and divide n by d.
// 2. Leftover Prime: If remaining n > 1 after checking up to sqrt(n), include it as the ending prime factor.
// Problem Requirement
// Break a positive whole number into its ascending prime factors with repetition.
// Sample Input


// Number: 360
// Sample Output



// Prime Factors of 360: [2, 2, 2, 3, 3, 5]

import java.util.* ; 

class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();
        
        ArrayList<Integer> factors = new ArrayList<>();
        int backup = num ;
        for(int i = 2 ; i*i<=backup  ; i++){
              while(num>1 && num%i==0){
                    factors.add(i);
                    num = num/i  ; 
              }
        }
        if(num>1) factors.add(num);
        System.out.println(factors);
    }

}