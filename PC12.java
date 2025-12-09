import java.util.Scanner;

public class PC12 {

    // formula
    public static double kineticEnergy(double m, double v) {
        return 0.5 * m * v*v;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String again;

        do {

            // mass input
            System.out.print("Enter mass (kg): ");

            // make sure it's a number
            while(!in.hasNextDouble()) {
                in.next(); // clear invalid
                System.out.print("Invalid. It has to be a number. Enter mass: ");
            }

            double m = in.nextDouble();

            // must be >= 0
            while(m < 0) {
                System.out.print("Must be more than 0: ");

                // make sure user enters a number here too
                while(!in.hasNextDouble()) {
                    in.next(); // clear invalid
                    System.out.print("Invalid. Enter mass: ");
                }

                m = in.nextDouble();
            }

            // velocity input
            System.out.print("Enter velocity (m/s): ");

            // numeric check
            while(!in.hasNextDouble()) {
                in.next();
                System.out.print("Invalid. Enter a number. Enter velocity: ");
            }

            double v = in.nextDouble();

            

            in.nextLine(); 

            // compute + show KE
            System.out.println("Kinetic Energy = " + kineticEnergy(m, v) + " Joules");

            // repeat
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