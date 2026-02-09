import java.util.Scanner;
import java.util.Random;

public class GuessNumber {
    public static void main(String[] args) {
        Random random = new Random();
        int randnum = random.nextInt(100) + 1;

        Scanner sc = new Scanner(System.in);
        int points = 100;
        int guess;

        System.out.println("I have picked a number between 1 and 100.");

        while (points > 0) {
            System.out.print("Guess: ");
            guess = sc.nextInt();

            if (guess == randnum) {
                System.out.println("Correct! Final Score: " + points);
                break;
            }

            points -= 10;

            if (guess < randnum) {
                System.out.println("Higher!");
            } else {
                System.out.println("Lower!");
            }
        }

        if (points == 0) {
            System.out.println("You lose! The number was " + randnum);
        }

        sc.close();
    }
}
