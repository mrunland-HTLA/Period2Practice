import java.util.ArrayList;
import java.util.Scanner;

public class UserInterface {
    private Scanner scanner;
    private ArrayList<String> words;



    public UserInterface(Scanner input) {
        this.scanner = input;
        this.words = new ArrayList<String>();
    }
    public void start() {
        while (true) {
            System.out.println("Enter a word: ");
            String word = scanner.nextLine();
            //^test variable for now
            if(duplicateWord(word)) {
                System.out.println("You entered this word already!");
                for (String x : words){//set based for loop
                    //System.out.println(words);//we don't like this format
                    System.out.println(x);
                }
                break;
            }
            this.words.add(word);
        }
    }
    private boolean duplicateWord(String word) {
        return this.words.contains(word);
    }
}
