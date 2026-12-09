import java.util.Random;
import java.util.Scanner;

/**
 * Class description.
 *
 * @author labmate1 <labmate1@mtu.edu>
 * @author labmate2 <labmate2@mtu.edu>
 * @date 11/11/2026
 */
public class RockPaperScissors {

    /**
     * Method description.
     *
     * @return returnvalue description.
     */
    public boolean rockPaperScissors(Scanner scanner) {
        Random rand = new Random();
        while(true){
        String[] choices = {"Rock","Paper","Scissors"};
        int cPUChoice = rand.nextInt(3);
        System.out.println("Rock, Paper, or Scissors");
        String input = scanner.next();
        String cpuWord = choices[cPUChoice];
        System.out.printf("CPU chose %s \n", cpuWord);
        if ((cpuWord.equals(choices[2]) && input.equals(choices[0]) || cpuWord.equals(choices[1]) && input.equals(choices[2]) || cpuWord.equals(choices[0]) && input.equals(choices[1]))) {
            return true;
        }
        else if ( cpuWord.equals(choices[2]) && input.equals(choices[2]) || cpuWord.equals(choices[1]) && input.equals(choices[1]) || cpuWord.equals(choices[0]) && input.equals(choices[0])){
            System.out.println("It's a tie");
        }
        else if (cpuWord.equals(choices[2]) && input.equals(choices[1]) || cpuWord.equals(choices[1]) && input.equals(choices[0]) || cpuWord.equals(choices[0]) && input.equals(choices[2])){
            return false;
        } 
        else {
            System.out.println("Input not excepted, please try again.");
        }
    }
    }
    
    /**
     * Method description.
     *
     * @param args parameter description.
     */
    public static void main(String[] args) {
        RockPaperScissors runner = new RockPaperScissors();
        Scanner scanner = new Scanner(System.in);
        if (runner.rockPaperScissors(scanner)) {
            System.out.println("You win!");
        }
        else {
            System.out.println("You lost.");
        }
        scanner.close();
    }
}
