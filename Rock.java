import java.util.Scanner;
import java.util.Random;

public class RockPaperScissors {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        String[] choices = {"Rock", "Paper", "Scissors"};

        System.out.println("1. Rock");
        System.out.println("2. Paper");
        System.out.println("3. Scissors");

        System.out.print("Enter your choice: ");
        int user = sc.nextInt() - 1;
        int computer = random.nextInt(3);

        if (user < 0 || user > 2) {
            System.out.println("Invalid Choice");
        } else {
            System.out.println("Computer: " + choices[computer]);

            if (user == computer) {
                System.out.println("It's a Draw!");
            } else if ((user - computer + 3) % 3 == 1) {
                System.out.println("You Win!");
            } else {
                System.out.println("Computer Wins!");
            }
        }

        sc.close();
    }
}
