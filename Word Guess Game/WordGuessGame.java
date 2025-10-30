import java.util.*;

public class WordGuessGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] words = {"java", "python", "developer", "keyboard", "laptop", "algorithm", "project"};
        String word = words[new Random().nextInt(words.length)];
        char[] guessedWord = new char[word.length()];
        Arrays.fill(guessedWord, '_');

        int attempts = 7;
        Set<Character> guessedLetters = new HashSet<>();

        System.out.println("🎯 Welcome to the Word Guess Game!");
        System.out.println("Guess the programming word below:");
        System.out.println(guessedWord);

        while (attempts > 0) {
            System.out.print("\nEnter a letter: ");
            char guess = Character.toLowerCase(scanner.next().charAt(0));

            if (guessedLetters.contains(guess)) {
                System.out.println("⚠️ You already guessed that letter!");
                continue;
            }

            guessedLetters.add(guess);
            boolean correct = false;

            for (int i = 0; i < word.length(); i++) {
                if (word.charAt(i) == guess) {
                    guessedWord[i] = guess;
                    correct = true;
                }
            }

            if (!correct) {
                attempts--;
                System.out.println("❌ Wrong guess! Attempts left: " + attempts);
            } else {
                System.out.println("✅ Good guess!");
            }

            System.out.println(guessedWord);

            if (new String(guessedWord).equals(word)) {
                System.out.println("\n🎉 You won! The word was: " + word);
                break;
            }
        }

        if (attempts == 0) {
            System.out.println("\n💀 Game Over! The word was: " + word);
        }

        scanner.close();
    }
}
// This code implements a simple word guessing game where the player has to guess a programming-related word.