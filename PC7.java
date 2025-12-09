import java.util.Scanner;

public class PC7 {
    
    // Returns the average of 5 test scores
    public static double calcAverage(double a, double b, double c, double d, double e) {
        return (a + b + c + d + e) / 5.0;  
    }

    // Converts a numeric score to a letter grade using standard ranges
    public static char determineGrade(double score) {
        if(score >= 90) return 'A';
        if(score >= 80) return 'B';
        if(score >= 70) return 'C';
        if(score >= 60) return 'D';
        return 'F';  // anything below 60
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);   
        String again; // will hold y/n for repeat

        do {

            double[] scores = new double[5];   // store the 5 test scores

            // Ask for 5 scores with full validation
            for(int i = 0; i < 5; i++) {

                System.out.print("Score #" + (i+1) + ": ");

                //Make sure input is actually a number
                while(!in.hasNextDouble()) {
                    in.next();  // discard invalid input
                    System.out.print("Invalid input. Please enter a NUMBER: ");
                }
                scores[i] = in.nextDouble();

                //Make sure number is between 0 and 100
                while(scores[i] < 0 || scores[i] > 100) {
                    System.out.print("Score must be between 0 and 100. Enter a NUMBER: ");

                    // If user enters letters again, show message again
                    while(!in.hasNextDouble()) {
                        in.next();  // discard invalid input
                        System.out.print("Invalid input. Please enter a NUMBER: ");
                    }
                    scores[i] = in.nextDouble();
                }

                in.nextLine(); 
            }

            // Print the header for the results table
            System.out.println("\nScore\tGrade");

            // Print each score with its grade
            for(double s : scores) {
                System.out.println(s + "\t" + determineGrade(s));
            }

            // Calculate numeric average
            double avg = calcAverage(scores[0], scores[1], scores[2], scores[3], scores[4]);

            // Print the average with two decimal places
            System.out.printf("\nAverage: %.2f%n", avg);

            // Print letter grade of the average
            System.out.println("Average Grade: " + determineGrade(avg));

            // Ask user whether to repeat the program
            System.out.print("\nRun again? (Y/N): ");
            again = in.nextLine().trim().toLowerCase();

            // Validate only y or n
            while(!again.equals("y") && !again.equals("n")) {
                System.out.print("Enter Y or N: ");
                again = in.nextLine().trim().toLowerCase();
            }

        } while(again.equals("y"));  // repeat if user typed y

        in.close();  
    }

}