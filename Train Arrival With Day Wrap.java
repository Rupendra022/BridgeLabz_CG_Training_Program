// 14. Train Arrival 24-Hour Time Addition With Day Wrap
// Scenario
// Station announcer Meera adds a train's travel duration (in minutes) onto its departure time (24-hour HH and MM) to announce the exact arrival clock time and note how many days later it arrives.
// Starting at 22:45 with a 195-minute journey, compute exact arrival day offset and HH:MM.
// 1. Convert to Total Minutes: (hour * 60 + minute) + duration.
// 2. Wrap Days: Days ahead = total / 1440; remaining minutes split back into HH and MM.
// Problem Requirement
// Add travel minutes onto a 24-hour departure time and compute arrival time and day rollover.
// Sample Input


// Departure: 22:45 | Travel Duration: 195 minutes
// Sample Output


// Arrival Time: 02:00 (+1 day)

import java.util.Scanner;

class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int hour = sc.nextInt();
        int minute = sc.nextInt();
        int duration = sc.nextInt();

        int total = hour * 60 + minute + duration;

        int days = total / 1440;    // converting into days 
        int remaining = total % 1440;   

        int arrivalHour = remaining / 60;    // for remaining hours 
        int arrivalMinute = remaining % 60;   // for remaining minutes 

        System.out.println("Arrival Time: " + arrivalHour + ":" + arrivalMinute + " (+" + days + " day)");
    }
}