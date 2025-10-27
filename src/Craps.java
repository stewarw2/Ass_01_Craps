import java.util.Random;
import java.util.Scanner;
public class Craps {
    public static void main(String[] args) {
        Random rnd = new Random();
        Scanner scan = new Scanner(System.in);
        boolean done = false;
        int pointCount = 0;
        String answer = "";

        do {
            int die1 = rnd.nextInt(6) + 1;
            int die2 = rnd.nextInt(6) + 1;
            int crapsRoll = die1 + die2;

            System.out.println("Roll a die! [R]");

            if (scan.nextLine().equalsIgnoreCase("R"))
                if (crapsRoll == 2 || crapsRoll == 3 || crapsRoll == 12) {
                    System.out.println("You rolled a " + die1 + " and a " + die2 + " totalling " + crapsRoll + ". You crapped out!");
                    System.out.println("Would you like to play again? [Y/N]");
                    answer = scan.nextLine();
                    if (answer.equalsIgnoreCase("Y")) {
                        pointCount = 0;
                    } else if (answer.equalsIgnoreCase("N")) {
                        done = true;
                    }
                }
                else if (crapsRoll == 7) {
                    if (pointCount > 0) {
                        System.out.println("You rolled a " + die1 + "and a " + die2 + " totalling " + crapsRoll + " after getting a point. You lose!");
                        System.out.println("Would you like to play again? [Y/N]");
                        answer = scan.nextLine();
                        if (answer.equalsIgnoreCase("Y")) {
                            pointCount = 0;
                        } else if (answer.equalsIgnoreCase("N")) {
                            done = true;
                        }
                    } else {
                        System.out.println("You rolled a " + die1 + " and a " + die2 + " totalling " + crapsRoll + ". You got a natural! You win!");
                        System.out.println("Would you like to play again? [Y/N]");
                        answer = scan.nextLine();
                        if (answer.equalsIgnoreCase("Y")) {
                            pointCount = 0;
                        } else if (answer.equalsIgnoreCase("N")) {
                            done = true;
                        }
                    }
                }
                else if (crapsRoll == 11) {
                    System.out.println("You rolled a " + die1 + " and a " + die2 + " totalling " + crapsRoll + ". You got a natural! You win!");
                    System.out.println("Would you like to play again? [Y/N]");
                    answer = scan.nextLine();
                    if (answer.equalsIgnoreCase("Y")) {
                        pointCount = 0;
                    } else if (answer.equalsIgnoreCase("N")) {
                        done = true;
                    }
                }
                else {
                    pointCount++;
                    System.out.println("You rolled a " + die1 + " and a " + die2 + " totalling " + crapsRoll + ". You got a point!");

                    if (pointCount == 2) {
                        System.out.println("You got two consecutive points! You win!");
                        System.out.println("Would you like to play again? [Y/N]");
                        answer = scan.nextLine();
                        if (answer.equalsIgnoreCase("Y")) {
                            pointCount = 0;
                        } else if (answer.equalsIgnoreCase("N")) {
                            done = true;
                        }
                    }
                }
        } while (!done);
    }
}
