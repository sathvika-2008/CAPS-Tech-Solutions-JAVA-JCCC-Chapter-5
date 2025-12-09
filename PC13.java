import java.util.Scanner;

public class PC13 {

    // basic prime check: try dividing from 2 up to sqrt(n)
    public static boolean isPrime(int n) {
        if(n < 2) return false; // numbers < 2 are not prime

        for(int i = 2; i * i <= n; i++) { 
            if(n % i == 0) return false; // found a divisor -> not prime
        }
        return true; // no divisors -> prime
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String again;

        do {
            System.out.print("Enter integer >= 2: ");

            // must be integer
            while(!in.hasNextInt()) {
                in.next(); // clear invalid
                System.out.print("Invalid. Enter integer greater than 2: ");
            }

            int n = in.nextInt();

            // must be >= 2
            while(n < 2) {
                System.out.print("Must be greater than 2: ");

                // make sure user enters an integer here too
                while(!in.hasNextInt()) {
                    in.next(); // clear invalid
                    System.out.print("Invalid. Enter integer more than 2: ");
                }

                n = in.nextInt();
            }

            in.nextLine(); 

            // print result
            System.out.println(n + (isPrime(n) ? " IS prime" : " is NOT prime"));

            System.out.print("Run again? (Y/N): ");
            again = in.nextLine().trim().toLowerCase();
            while(!again.equals("y") && !again.equals("n")) {
                System.out.print("Enter the letter Y or N: ");
                again = in.nextLine().trim().toLowerCase();
            }

        } while(again.equals("y"));

        in.close();
    }
}
