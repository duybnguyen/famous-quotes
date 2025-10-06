package com.pluralsight;
import java.util.Scanner;

public class FamousQuotes {
    public static void main(String[] args) {
        String[] quotes = {
                "The only thing we have to fear is fear itself.",
                "The best way to predict the future is to create it.",
                "Believe you can and you're halfway there.",
                "The only way to do great work is to love what you do.",
                "Keep your face always toward the sunshine - and shadows will fall behind you.",
                "Happiness never decreases by being shared.",
                "In any moment of decision, the best thing you can do is the right thing.",
                "It is never too late to be what you might have been.",
                "In the middle of difficulty lies opportunity.",
                "Stay hungry, stay foolish."
        };

        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter a number (1–10): ");
            int index = scanner.nextInt();

            if (index < 1 || index > 10) {
                System.out.println("Please enter a number between 1 and 10.");
            } else {
                System.out.println(quotes[index - 1]);
            }

        } catch (Exception e) {
            System.out.println("Invalid input. Please enter a whole number between 1 and 10.");
        } finally {
            scanner.close();
        }
    }
}
