/**
 * Rock paper scissors simulation
 *
 * @author Hayden Holbrook <hjholbro@mtu.edu>
 * @author Drake Porter <drakepor@mtu.edu>
 * @date 11/11/2026
 */

import java.util.Random;
import java.util.Scanner;
public class RockPaperScissors {

    /**
     * Simulates a rock paper scissors game. The program picks a random number between 0 and 2 and compares it to the user input. 
     * Depending on whether the user or the program wins, the method returns a boolean value.
     *
     * @return Returns winloss, which is true if the user wins and false if the user loses.
     */
    public boolean rockPaperScissors() {
        String[] options = {"rock", "paper", "scissors"};
        
        Scanner scanner = new Scanner(System.in);
        
        
        boolean run = true;
        boolean winloss = true;
        
    while(run){
        System.out.print("Rock, Paper, or Scissors?");
        String choice = scanner.next();
        

        Random random = new Random();
        int value = random.nextInt(3);
        
        if (choice.equals(options[0]) && value == 1 || choice.equals(options[1]) && value == 2 || choice.equals(options[2]) && value == 0) {
            scanner.close();
            winloss = false;
            run = false;
        }
        else if (choice.equals(options[0]) && value == 2 || choice.equals(options[1]) && value == 0 || choice.equals(options[2]) && value == 1){
            scanner.close();
            winloss = true;
            run = false;
        }
        else if (choice.equals(options[0]) && value ==0 || choice.equals(options[1]) && value ==1 || choice.equals(options[2]) && value ==2) {
            System.out.println("Tie Game! Play Again");     
        }
        
        else {
            System.out.println("Invalid entry, try again.");
        }
        }   
        scanner.close();
        return winloss;
            
        } 

    /**
     * Runs the RockPaperScissors class and outputs whether the user wins or loses.
     *
     * @param args 
     */
    public static void main(String[] args) {
        RockPaperScissors runner = new RockPaperScissors();
        if (runner.rockPaperScissors()) {
            System.out.println("You win!");
        }
        else {
            System.out.println("You lost.");
        }
    }
}
