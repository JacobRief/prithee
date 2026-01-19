import java.util.Random;
import java.util.Scanner;

public class Prithee {

    static final String sonnet = "Two households, both alike in dignity,\n" +
            "In fair Verona, where we lay our scene,\n" +
            "From ancient grudge break to new mutiny,\n" +
            "Where civil blood makes civil hands unclean.\n" +
            "From forth the fatal loins of these two foes\n" +
            "A pair of star-cross’d lovers take their life;\n" +
            "Whose misadventured piteous overthrows\n" +
            "Do with their death bury their parents’ strife.\n" +
            "The fearful passage of their death-mark’d love,\n" +
            "And the continuance of their parents’ rage,\n" +
            "Which, but their children’s end, nought could remove,\n" +
            "Is now the two hours’ traffic of our stage;\n" +
            "The which if you with patient ears attend,\n" +
            "What here shall miss, our toil shall strive to mend.\n";

    public static void main(String[] args) {
        int correctWordCount = 0;
        int incorrectWordCount = 0;

        Random randomWord = new Random();

        String[] wordsInSonnet = sonnet.split(" ");

        Scanner sc = new Scanner(System.in);

        while(correctWordCount < 3 && incorrectWordCount < 3) {
            int stopWordIndex = randomWord.nextInt(wordsInSonnet.length);
            String wordToGuess = wordsInSonnet[stopWordIndex].toLowerCase().replaceAll("^a-z", "");

            for (int i = 0; i < stopWordIndex; i++) {
                System.out.print(wordsInSonnet[i] + " ");
            }

            for (int i = 0; i < wordToGuess.length(); i++) {
                System.out.print("_");
            }
            System.out.println();
            System.out.print("Guess the next word: ");
            String guess = sc.nextLine().trim().toLowerCase().replaceAll("^a-z", "");

            if (guess.equals(wordToGuess)) {
                System.out.println("You guessed correctly");
                correctWordCount++;
            }
            else {
                System.out.println("You guessed incorrectly");
                incorrectWordCount++;
            }
        }

        System.out.println("Correct word count: " + correctWordCount);
        System.out.println("Incorrect word count: " + incorrectWordCount);

        if (correctWordCount == 3) {
            System.out.println("Congratulations, you know your lines well!");
        }

        if (incorrectWordCount == 3) {
            System.out.println("Unfortunately you guessed the wrong word too many times. Study your lines before trying again.");
        }

        sc.close();
    }
}
