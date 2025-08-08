import java.util.Random;
import java.util.Scanner;
public class GuessNumberGame {

    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        
        System.out.println("Hi Guys.. Welcome to the Number Guessing Game🎮");
        System.out.print("Please Enter your name: ");
        String playerName = sc.nextLine().trim();
        if(playerName.isEmpty()){
            playerName = "User";
        }
        System.out.println("Hello," + playerName + "!\n");

        int finalScore = 0;

        boolean playAgain = true;
        while (playAgain) {
            int min = 1, max = 100, maxAttempt=10;
            String difficultyN = "Medium";

            int difficultyChoice = getDifficultyChoice();
            switch (difficultyChoice) {
                case 1: difficultyN = "Easy"; min = 1; max = 50; maxAttempt = 5; break;
                case 2: difficultyN = "Medium"; min = 1; max = 100; maxAttempt = 7; break;
                case 3: difficultyN = "Hard"; min = 1; max = 150; maxAttempt = 10; break;
                default: System.out.println("Wrong difficulty choose !");
                    break;
            }

            System.out.println("\n Start New Round (" + difficultyN + " Difficulty) ---");
            System.out.printf("I hve generated a number between the %d and %d. You have only %d attempts\n" , min, max, maxAttempt);
            int generatedNumber = new Random().nextInt(max - maxAttempt + 1) + min;

            int attempts = 0;
            boolean wonRound = false;

            while (attempts < maxAttempt && !wonRound) {
                System.out.println("Attempt " + (attempts + 1) + "/" + maxAttempt + " please, Enter your guessing number: ");
                int playerGuess = getValidatedIntInput();

                if (playerGuess < min || playerGuess > max) {
                    System.out.printf("Your guessing num %d is out of the range (%d-%d) \n" , playerGuess, min, max);
                    continue;
                }

                attempts++;

                if (playerGuess == generatedNumber) {
                    System.out.printf("Yeah!! You guess %d perfectly in %d attempts.\n" , playerGuess, attempts);
                    wonRound = true;
                    int Score = calculateScore(maxAttempt, attempts);
                    finalScore += Score;
                    System.out.println("Round score: " + Score);
                }
                else if (attempts == maxAttempt && (playerGuess == generatedNumber - 1 || playerGuess - 1 == generatedNumber)) {
                    System.out.printf("Nicee!! You were soo close! Your guess %d was off by 1 from the number %d.%n" , playerGuess, generatedNumber);
                    wonRound = true;
                    int Score = calculateScore(maxAttempt, attempts);
                    finalScore += Score;
                    System.out.println("Round Score: " + Score);
                }
                else {
                    System.out.println(playerGuess < generatedNumber ? "very low! plz, Try..Again" : "very high! plz, Try..Again");

                    if (attempts == maxAttempt / 2) {
                        System.out.println("Hint: Number is " + (generatedNumber % 2 == 0 ?"EVEN":"ODD"));
                    }
                }
            }

            if (!wonRound) {
               System.out.printf("failed.. your attempts are finished! The number was: %d\n" , generatedNumber); 
               int Score = calculateScore(maxAttempt, attempts);
               finalScore += Score;
               System.out.println("Your Score is : 0");
            }

            System.out.println(playerName + " Total Score: " + finalScore);

            playAgain = getYesNoInput("Do you want to continue??? (yes/no): ");
        }

        System.out.println("\n It was fantastic of youu.. " + playerName + "! Your final total score is: " + finalScore);
        sc.close();
    }

    private static int getDifficultyChoice(){
        while (true) {
            System.out.println("\nSelect Game Difficulty:");
            System.out.println("1. Easy(1-50, 5 attempts)");
            System.out.println("2. Medium (1-100, 7 attempts)");
            System.out.println("3. Hard (1-150, 10 attempts)");
            System.out.print("plz, choose one number from (1-3):");
            int choice = getValidatedIntInput();
            if (choice >= 1 && choice<= 3) {
                return choice;
            }
            else {
                System.out.println("Invalid choice.. Please enter a number between 1 and 3.");
            }
        }
    }

    private static int calculateScore(int maxAttempt, int attempts){
        if (attempts > 0 && attempts <= maxAttempt) {
            return (maxAttempt - (attempts - 1)) * 15;
        }
        return 0;
    }

    private static int getValidatedIntInput(){
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine());
            }
            catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a whole number.");
            }
        }
    }

    private static boolean getYesNoInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim().toLowerCase();
            if (input.equals("yes")) {
                return true;
            }
            else if (input.equals("no")) {
                return false;
            }
            else {
                System.out.println("Invalid input.. Please type 'yes' or 'no'.");
            }
        }
    }
}
