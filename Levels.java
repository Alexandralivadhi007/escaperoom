import java.util.ArrayList;
import java.util.Scanner;

public class Levels {

    private ArrayList<String> levels = new ArrayList<>();
    private Scanner input = new Scanner(System.in);
    private PlayerTracking playerTracking = new PlayerTracking(); // Natasha    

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
        playLevel(0);
    }

    // Use recursion to progress through levels
    public void playLevel(int levelIndex) {

        // Base case
        if (levelIndex >= levels.size()) {
            System.out.println("Congratulations! You completed all the levels!");
            return;
        }

        System.out.println("Level " + (levelIndex + 1));
        System.out.println(levels.get(levelIndex));

        // Temporary answer checking until Julia's code is added
        System.out.println("Did you solve the puzzle? (yes/no)");
        String answer = input.nextLine();

        while (!answer.equalsIgnoreCase("yes")) {
            System.out.println("Solve the puzzle to continue!");
            answer = input.nextLine();
        }

        System.out.println("Level unlocked!");

        // Natasha's player tracking code will go here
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
