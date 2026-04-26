import java.util.Random;
import java.util.Scanner;

public class MultiplicationTest {

    public static void run() {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        System.out.println("\n=== MULTIPLICATION TEST ===");
        System.out.println("Choose level:");
        System.out.println("1 - Easy (1-5)");
        System.out.println("2 - Medium (1-10)");
        System.out.println("3 - Hard (1-20)");
        System.out.print("Your choice: ");

        int level = sc.nextInt();

        int max;
        switch (level) {
            case 1: max = 5; break;
            case 2: max = 10; break;
            case 3: max = 20; break;
            default: max = 10;
        }

        int score = 0;
        int questions = 5;

        for (int i = 0; i < questions; i++) {
            int a = rand.nextInt(max) + 1;
            int b = rand.nextInt(max) + 1;

            System.out.print(a + " * " + b + " = ");
            int answer = sc.nextInt();

            if (answer == a * b) {
                System.out.println("Correct!");
                score++;
            } else {
                System.out.println("Wrong! Correct answer: " + (a * b));
            }
        }

        double percent = (score * 100.0) / questions;

        System.out.println("\nResult: " + score + "/" + questions);
        System.out.println("Success rate: " + percent + "%");

        if (percent == 100) {
            System.out.println("Grade: 12 (Excellent!)");
        } else if (percent >= 80) {
            System.out.println("Grade: 10");
        } else if (percent >= 60) {
            System.out.println("Grade: 8");
        } else {
            System.out.println("Grade: need improvement");
        }
    }
}