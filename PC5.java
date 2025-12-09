import java.util.Scanner;

public class PC5 {

    // d = 1/2 * g * t^2  where g = 9.8 m/s^2
    public static double fallingDistance(double t) {
        return 0.5 * 9.8 * t * t;   // returns the computed distance for time t
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);  // Scanner for user input
        String again;                         // stores user's yes/no response

        do {
            // Print the table heading
            System.out.println("\nTime(s)\tDistance(m)");

            // Loop through each second from 1 to 10 and show distance
            for (int t = 1; t <= 10; t++) {
                // Print the time and distance with 2 decimal places
                System.out.printf("%d\t%.2f%n", t, fallingDistance(t));
            }

            // Ask user if they want to repeat the table
            System.out.print("Run again? (Y/N): ");
            again = in.nextLine().trim().toLowerCase();  // normalize input

            // Input validation: must be only 'y' or 'n'
            while(!again.equals("y") && !again.equals("n")) {
                System.out.print("Enter Y or N: ");
                again = in.nextLine().trim().toLowerCase();
            }

        } while(again.equals("y"));  // continue if user entered yes

        in.close();  // close the scanner at the end of the program
    }

}