import java.util.Scanner;

/**
 * The first problem for the week 9 lab.
 *
 * @author AuthorName <authoremail>
 */
public class Problem1 {

    /**
     * Given a word, prints some stats about it.
     *
     * @param input the input word
     */
    public static void wordStats(String input) {
        
        for (int i = 0; i < input.length(); i++) {
            double num = ((i+1.0)/input.length()); //shows amount through word
            System.out.printf("The %dth character that is %.2f of the way through %s is %s \n", i+1,num,input, input.charAt(i));
        }
    }
    
    /**
     * The main method for the program.
     *
     * @param args unused optional arguments
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a word: ");
        String word = scanner.next();
        wordStats(word);
        scanner.close();
    }
}
