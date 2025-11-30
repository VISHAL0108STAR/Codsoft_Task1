
import java.util.Scanner;

public class NumberGame {
    int userGuessNumber = 0;
    int randNum = 0;
    static int attempts = 1;
    static int stop = 0;
    static Scanner sc = new Scanner(System.in);
    static int checkWin = 0;
    int userScore = 0;
    int roundWin = 0;
    static int roundLost = 0;

    // userGuess() get guess user input
    public void userGuess() {
        while (true) {
            System.out.println("Guess the number (0-100):");
            userGuessNumber = sc.nextInt();
            // user number is greater than 100 so reEnter the Input Number other wise break
            // the loop
            if (userGuessNumber >= 0 && userGuessNumber <= 100) {
                break;
            } else {
                System.out.println("please enter the number to the range of 0-100");
            }
        }
    }

    // randomNumber() give the Random number
    public void randomNumber() {
        randNum = (int) (Math.random() * 101);
    }

    // core logic of Number Guess Game
    public void logic() {
        // user guess right number . user win
        if (userGuessNumber == randNum) {
            System.out.println("Your guess is Right. You Win!\n ");
            userScore += 10;
            roundWin++;
            checkWin = 1;
        } else if (userGuessNumber < randNum - 10) {
            // user guess is less than random number-10
            // guess is to low
            System.out.println("The Guess is too low.! Try again\n");
        } else if (userGuessNumber > randNum + 10) {
            // user guess is greater than random number+10
            // guess is to high
            System.out.println("Your guess is too High.!  Try again\n");
        } else {
            System.out.println("Your close to the  Number!!\n");
        }
    }

    // user history
    public void userHistory() {
        System.out.println("Your Score is : " + userScore);
        System.out.println("Total " + roundWin + " round win");
        System.out.println("Total " + roundLost + " round Lost\n");
    }

    // user decision play agin or exit
    public void playAginOrNot() {
        while (true) {
            System.out.println(" Exit game Enter(1) \n Play Again Enter(2): ");
            stop = sc.nextInt();
            if (stop == 1 || stop == 2) {
                break; // if stop the game
            } else {
                System.out.println("please enter your choice(1/2)");
            }
        }
    }

    // main() / entry point of program
    public static void main(String args[]) {
        NumberGame aa = new NumberGame();
        while (true) {
            aa.randomNumber(); // give any random Number
            // this are the one round for guess 1 random number.
            // guess in 3 attempts.
            while (attempts <= 3) {
                aa.userGuess(); // give inputh guess number from user
                aa.logic(); // core logic are run
                if (attempts == 3 && checkWin == 0) {
                    roundLost++;
                } else if (checkWin == 1) {
                    // check if user guess number right in first attempt
                    // break the loop
                    checkWin = 0;
                    break;
                } else {
                    // available attempts show
                    System.out.println("Attempts left: " + (3 - attempts));
                }
                attempts++;
            }

            // user History
            aa.userHistory();

            // user decision play again or not
            aa.playAginOrNot();

            if (stop == 1) {
                break; // if stop the game
            } else if (stop == 2) {
                attempts = 1; // reset the attempts to 1 for next round.
                stop = 0;
            } else {
                continue;
            }
        }
    }
}
