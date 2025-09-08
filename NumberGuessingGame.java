import java.util.Scanner;
import java.util.Random;

    public class NumberGuessingGame {

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            Random ran = new Random();

            int numberToGuess = ran.nextInt(100) + 1; // Random number between 1 and 100
            int attempts = 0;
            int guess;
            int maxAttempts = 10; // Limit to make game interesting

            System.out.println("🤑 Welcome to the Number Guessing Game!");
            System.out.println("I have chosen a number between 1 and 100.");
            System.out.println("You have " + maxAttempts + " attempts to guess it.\n");

            while (attempts < maxAttempts) {
                System.out.print("🤞Enter your guess: ");
                guess = sc.nextInt();
                attempts++;

                if (guess == numberToGuess) {
                    System.out.println("🎊 Congratulations! You guessed the number in " + attempts + " attempts.");
                    break;
                } else if (guess < numberToGuess) {
                    System.out.println("🤦‍♀️ Too low! Try again.");
                } else {
                    System.out.println("🤦‍♂️ Too high! Try again.");
                }

                if (attempts == maxAttempts) {
                    System.out.println("\n😒 Game Over! You’ve used all attempts,👍 better luck for  next time.");
                    System.out.println("The number was 👉 " + numberToGuess);
                }
            }

            sc.close();
        }
    }

