import java.util.ArrayList;
import java.util.Scanner;

public class Levels {

    private ArrayList<String> levels = new ArrayList<>();
    private Scanner input = new Scanner(System.in);
    private PlayerTracking playerTracking = new PlayerTracking(); // Natasha
    private intro intro = new intro();

    // Create and store all game levels
    public Levels() {
        levels.add("The Locked Room");
        levels.add("The Secret Library");
        levels.add("The Hidden Tunnel");
        levels.add("The Mystery Chamber");
        levels.add("The Treasure Room");
    }

    // Start the game
    public void startGame() {
        System.out.println("Welcome to the Treasure Hunt Escape Room!");
        System.out.println("Your goal is to solve riddles and answer questions to unlock each level.");
        System.out.println("Each correct answer brings you a step closer to the final treasure.");
        System.out.println("Good Luck Player!!!!");
        playLevel(0);
    }

    // Use recursion to progress through levels
    public void playLevel(int levelIndex) {

        // Base case
        if (levelIndex >= levels.size()) {
            System.out.println("Congratulations! You completed all the levels!");
            playerTracking.showPlayerProgress(); // Natasha
            return;
        }

        System.out.println("Level " + (levelIndex + 1));
        System.out.println(levels.get(levelIndex));

        intro.askRiddle(levelIndex + 1, input);

        System.out.println("Level unlocked!");

        // Natasha's player tracking and final treasure challenge
        if (levelIndex == levels.size() - 1) {
            playerTracking.finalTreasureChallenge(input);
        }
        playerTracking.trackPlayerProgress(levels.get(levelIndex), levelIndex);

        // Recursive call to the next level
        playLevel(levelIndex + 1);
    }

    public ArrayList<String> getLevels() {
        return levels;
    }

    public static void main(String[] args) {
        Levels game = new Levels();
        game.startGame();
    }
}
