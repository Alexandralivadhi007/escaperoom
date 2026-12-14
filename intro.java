import java.util.HashMap;
import java.util.Scanner;

public class intro {

    // Store all the riddles and answers in two separate hash maps
    static HashMap<Integer, String> riddles = new HashMap<>();
    static HashMap<Integer, String> answers = new HashMap<>();

    // Add riddles and answers for each level
    public intro() {

        riddles.put(1, "I have keys but no locks. I have space, but I have no rooms. You can enter but not go outside. What am I?");
        answers.put(1, "Keyboard");

        riddles.put(2, "I am full of bugs, yet I have never crawled on the ground. You spend hours trying to squash me, yet you never use a shoe. What am I?");
        answers.put(2, "Computer Code");

        riddles.put(3, "I am a language without words, only spoken in ones and zeros. Without me your screen stays dark. What am I?");
        answers.put(3, "Binary");

        riddles.put(4, "Which data structure follows Last-In First-Out?");
        answers.put(4, "Stack");

        riddles.put(5, "Dynamically allocated objects live on...?");
        answers.put(5, "The Heap");
    }

    // Display the riddle for the selected level
    public void askRiddle(int level, Scanner input) {

        System.out.println(riddles.get(level));

        System.out.println("Input your answer: ");
        String userAnswer = input.nextLine().trim();

        while (!userAnswer.equalsIgnoreCase(answers.get(level))) {
            System.out.println("Incorrect. Try again for the treasure.");
            System.out.println("Input your answer: ");
            userAnswer = input.nextLine().trim();
        }

        System.out.println("Correct! You unlocked the next level!");
    }
}
