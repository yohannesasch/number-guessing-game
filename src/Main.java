import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        //Random rand = new Random();
        //int randomNum = rand.nextInt(100)+1;
        int randomNum = (int) (Math.random() * 100) + 1;
        int guess;
        int attempts = 0;
        String action;
        do {
            do {
                System.out.print("Guess a number between 1 and 100: ");
                guess = in.nextInt();
                attempts++;
                if (guess > randomNum)
                    System.out.println("Too high!!!");
                else if (guess < randomNum)
                    System.out.println("Too low!!!");
                else {
                    System.out.println(" Congratulatons!\n You guessed correctly!!!");
                    System.out.println("Attempts: " + attempts);
                }

            } while (guess != randomNum);
            System.out.println("Do you want play again? (y/n)");
            action = in.next();
        }while (action.equals("y"));
    }
}