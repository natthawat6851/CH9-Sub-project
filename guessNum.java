import java.util.Random;
import java.util.Scanner;
import java.util.InputMismatchException;

public class guessNum {
    public static void main(String[] args) {

        int score = 100;
        try (Scanner scanner = new Scanner(System.in)) {
            Random rand = new Random();
            int guess = rand.nextInt(+100000) + 1;
            int number;
            boolean isCorrect = false;
            int i = 0;
            while (!isCorrect && i < 7) {
                System.out.print("Please Enter Guess Number : ");
                number = scanner.nextInt();
                
                if (number > guess) {
                    System.out.println("Too Much!");
                    i++;
                } else if (number < guess) {
                    System.out.println("Less number!");
                    i++;
                } else if (number == guess) {
                    isCorrect = true;
                }
            }
            if (isCorrect) {
                System.out.println("congratulation!");
                System.out.println("Your score is: " + score);
            } else {
                System.out.println("Game over!");
                System.out.println("The number is " + guess);
            }
        } catch (InputMismatchException e) {
            System.out.println("Please enter a valid number!");
        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }
}