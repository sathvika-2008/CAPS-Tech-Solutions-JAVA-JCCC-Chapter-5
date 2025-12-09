import java.util.Scanner;

public class PC8 {

    // Prints the conversion menu whenever needed
    public static void menu() {
        System.out.println("\n1. Kilometers");
        System.out.println("2. Inches");
        System.out.println("3. Feet");
        System.out.println("4. Quit");
    }

    // Converts meters to kilometers
    public static void showKilometers(double m) { 
        System.out.println(m + " m = " + (m * 0.001) + " km"); 
    }

    // Converts meters to inches
    public static void showInches(double m) { 
        System.out.println(m + " m = " + (m * 39.37) + " in"); 
    }

    // Converts meters to feet
    public static void showFeet(double m) { 
        System.out.println(m + " m = " + (m * 3.281) + " ft"); 
    }

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);    // Scanner for user input
        String again;                           // Controls repeating the whole program

        do {

            // Ask the user for a measurement in meters
            System.out.print("Enter meters: ");

            // Validate: must enter a NUMBER (no letters)
            while(!in.hasNextDouble()) {
                in.next();  // discard invalid input
                System.out.print("Invalid. Enter meters: ");
            }

            double m = in.nextDouble();

            // Validate: meters must be >= 0
            while(m < 0) {
                System.out.print("Must be >= 0: ");

                // Make sure the new input is numeric
                while(!in.hasNextDouble()) {
                    in.next();   // discard invalid
                }
                m = in.nextDouble();
            }

            in.nextLine(); 

            // Menu loop: user can convert meters into multiple units
            int choice = 0;  // 4 means quit

            while(choice != 4) {

                // Show the conversion menu
                menu();

                System.out.print("Choose: ");

                // Validate: must enter an integer for menu choice
                while(!in.hasNextInt()) {
                    in.next();  // discard invalid
                    System.out.print("Invalid. Enter 1-4: ");
                }

                choice = in.nextInt();
                in.nextLine(); 

                // Run the correct conversion based on choice
                if(choice == 1) {
                    showKilometers(m);
                }
                else if(choice == 2) {
                    showInches(m);
                }
                else if(choice == 3) {
                    showFeet(m);
                }
                // If user enters a number but not 1–4
                else if(choice != 4) {
                    System.out.println("Invalid choice.");
                }
            }

            // Ask user if they want to run the whole program again
            System.out.print("Run again? (Y/N): ");
            again = in.nextLine().trim().toLowerCase();

            // Validate Y or N input
            while(!again.equals("y") && !again.equals("n")) {
                System.out.print("Enter Y or N: ");
                again = in.nextLine().trim().toLowerCase();
            }

        } while(again.equals("y"));  // repeat if user entered Y

        in.close();  

    }

}