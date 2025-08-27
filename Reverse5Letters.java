// Abdul Haq Haaziq bin Haji Mohd Taha (24FTT2804)    G.C: DCNG04

import java.util.Scanner;

public class Reverse5Letters {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the 5 letters word: ");
        String word = input.next();
        
        // Problem with this code below is that it gives error when word is less than 5
        // Getting each letter
        // char w1 = word.charAt(0);
        // char w2 = word.charAt(1);
        // char w3 = word.charAt(2);
        // char w4 = word.charAt(3);
        // char w5 = word.charAt(4);
        
        // // Ternary to ensure 5 letter word
        // String fiveLetters = word.length()==5?"The reverse of the word " + word + " is " + w5+w4+w3+w2+w1:"MUST BE 5 LETTERS !";
        // System.out.println(fiveLetters);

        // The code below however is without the error when the word is less than 5
        String fiveLetters = word.length()==5?
        "The reverse of the word " + word + " is " 
        + word.charAt(4)+word.charAt(3)+word.charAt(2)+word.charAt(1)+word.charAt(0)
        :"MUST BE 5 LETTERS !";
        System.out.println(fiveLetters);
        
    }
}
