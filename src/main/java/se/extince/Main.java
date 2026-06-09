package se.extince;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
    Scanner scanner = new Scanner(System.in);

    int guessedNumber=0;
    int guesses=0;
    int randomNumber=(int) (Math.random()*500)+1;
    while(true) {
        System.out.println("Enter your guess");
        guessedNumber = scanner.nextInt();
        guesses++;
        if (guessedNumber < randomNumber) {
            System.out.println("Too small!");
        } else if(guessedNumber > randomNumber){
            System.out.println("Too big!");
        } else if(guessedNumber == randomNumber){
            System.out.println("Correct in " + guesses + " guesses.");
            break;
        }
    }

    }

}
