import java.util.Random;
import java.util.Scanner;

public class PC15 {

    // returns true if n is even
    public static boolean isEven(int n) {
        return n % 2 == 0;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Random r = new Random();
        String again;

        do {
            int even = 0, odd = 0;

            // generate 100 random ints from 1–100
            for(int i = 0; i < 100; i++) {
                int num = r.nextInt(100) + 1;

                if(isEven(num)) even++;
                else odd++;
            }

            // print results
            System.out.println("Even: " + even);
            System.out.println("Odd:  " + odd);

            // whole program repeat
            System.out.print("Run again? (Y/N): ");
            again = in.nextLine().trim().toLowerCase();
            while(!again.equals("y") && !again.equals("n")) {
                System.out.print("Enter Y or N: ");
                again = in.nextLine();
            }

        } while(again.equals("y"));

        in.close();
    }
}