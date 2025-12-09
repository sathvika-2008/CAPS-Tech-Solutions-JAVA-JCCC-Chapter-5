import java.util.Scanner;
import java.util.Random;

public class PC17        
{
    // computer randomly picks: 1=rock, 2=paper, 3=scissors
    public static int getComputerChoice(Random r) {
        return r.nextInt(3) + 1; // random num 1-3
    }

    // user types rock/paper/scissors → convert to 1/2/3
    public static int getUserChoice(Scanner in) {

        while(true) {
            System.out.print("Enter rock, paper, or scissors: ");
            String s = in.nextLine().trim().toLowerCase(); // clean input

            // return matching number if valid
            if(s.equals("rock")) return 1;
            if(s.equals("paper")) return 2;
            if(s.equals("scissors")) return 3;

            // if not valid
            System.out.println("Invalid choice.");
        }
    }

    // figure out who wins
    public static int determineWinner(int user, int comp) {

        if(user == comp) return 0; // tie

        // rock beats scissors
        if(user == 1 && comp == 3) return 1; // user wins
        if(user == 3 && comp == 1) return 2; // comp wins

        // scissors beats paper
        if(user == 3 && comp == 2) return 1;
        if(user == 2 && comp == 3) return 2;

        // paper beats rock
        if(user == 2 && comp == 1) return 1;
        if(user == 1 && comp == 2) return 2;

        return -1; // shouldn't happen
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Random r = new Random();
        String again;

        do {
            boolean done = false; // game continues until someone wins

            // replay if tie
            while(!done) {

                int user = getUserChoice(in); // get user move
                int comp = getComputerChoice(r); // get computer move

                // convert comp number → word
                String compWord = (comp == 1 ? "rock" : comp == 2 ? "paper" : "scissors");
                System.out.println("Computer chose: " + compWord);

                int result = determineWinner(user, comp);

                if(result == 0) {
                    System.out.println("Tie. Play again."); // tie → restart loop
                } 
                else if(result == 1) {
                    System.out.println("You win!");
                    done = true; // break tie loop
                } 
                else {
                    System.out.println("Computer wins!");
                    done = true;
                }
            }

            // ask if full game should restart
            System.out.print("Play again? (Y/N): ");
            again = in.nextLine().trim().toLowerCase();

            // validate Y/N
            while(!again.equals("y") && !again.equals("n")) {
                System.out.print("Enter Y or N: ");
                again = in.nextLine().trim().toLowerCase();
            }

        } while(again.equals("y")); // run full game again if Y

        in.close();
    }
}