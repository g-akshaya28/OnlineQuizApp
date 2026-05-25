import java.util.Scanner;

public class QuizApp {

    // Method to display questions
    public static int displayQuestion(Question q, Scanner sc) {

        System.out.println("\n" + q.question);

        System.out.println("1. " + q.option1);
        System.out.println("2. " + q.option2);
        System.out.println("3. " + q.option3);
        System.out.println("4. " + q.option4);

        System.out.print("Enter Answer: ");

        int userAnswer = sc.nextInt();

        if (userAnswer == q.answer) {

            System.out.println("Correct!");
            return 1;

        } else {

            System.out.println("Wrong!");

            if (q.answer == 1)
                System.out.println("Correct Answer: " + q.option1);

            else if (q.answer == 2)
                System.out.println("Correct Answer: " + q.option2);

            else if (q.answer == 3)
                System.out.println("Correct Answer: " + q.option3);

            else
                System.out.println("Correct Answer: " + q.option4);

            return 0;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;
        char playAgain;
        int highScore = 0;

        do {

            System.out.println("===== ONLINE QUIZ APPLICATION =====");
            System.out.println("Welcome to Java Quiz!");
            System.out.println("You have 10 seconds to answer!");

            System.out.println("\n===== MENU =====");
            System.out.println("1. Start Quiz");
            System.out.println("2. Exit");

            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            if (choice == 1) {

                // Questions
                Question q1 = new Question(
                        "Who is PM of India?",
                        "Narendra Modi",
                        "Rahul Gandhi",
                        "Amit Shah",
                        "Kejriwal",
                        1
                );

                Question q2 = new Question(
                        "Which language is platform independent?",
                        "C",
                        "Java",
                        "Python",
                        "C++",
                        2
                );

                Question q3 = new Question(
                        "Which company developed Java?",
                        "Google",
                        "Microsoft",
                        "Sun Microsystems",
                        "Apple",
                        3
                );

                Question q4 = new Question(
                        "What does OOP stand for?",
                        "Object Oriented Programming",
                        "Only One Program",
                        "Object Operating Program",
                        "None",
                        1
                );

                Question q5 = new Question(
                        "Which keyword is used to create object in Java?",
                        "class",
                        "object",
                        "new",
                        "this",
                        3
                );

                // Array of questions
                Question[] questions = {q1, q2, q3, q4, q5};

                int score = 0;

                // Loop through questions
                for (Question q : questions) {

                    score += displayQuestion(q, sc);
                }

                // Result
                System.out.println("\nFinal Score: " + score);
                if(score > highScore) {

    highScore = score;

    System.out.println("🎉 New High Score!");
}

                double percentage = (score * 100.0) / questions.length;

                System.out.println("Percentage: " + percentage + "%");

                if (percentage >= 50) {
                    System.out.println("PASS");
                } else {
                    System.out.println("FAIL");
                }
                System.out.println("High Score: " + highScore);

                System.out.println("Thank you for playing!");

            } else {

                System.out.println("Exiting Application...");
            }

            // Play Again
            System.out.print("\nDo you want to play again? (y/n): ");
            playAgain = sc.next().charAt(0);

        } while (playAgain == 'y' || playAgain == 'Y');

        sc.close();
    }
}