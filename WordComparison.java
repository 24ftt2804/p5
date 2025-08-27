// Abdul Haq Haaziq bin Haji Mohd Taha (24FTT2804)    G.C: DCNG04

import java.util.Scanner;

public class WordComparison {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the first word: ");
        String firstWord = input.next();
        System.out.print("Enter the second word: ");
        String secondWord = input.next();
        System.out.println("Are both words the same? " + (firstWord.equalsIgnoreCase(secondWord)));
    }
}
