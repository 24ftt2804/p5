// Abdul Haq Haaziq bin Haji Mohd Taha (24FTT2804)    G.C: DCNG04

import java.util.Scanner;

public class ReplaceSubString {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("Enter your message:");
        String message = input.nextLine();
        
        System.out.println("Enter the substring to replace:");
        String toReplace = input.nextLine();
        
        System.out.println("Enter the replacement to string:");
        String beReplace = input.nextLine();

        System.out.println("The update message is:");
        System.out.println(message.replace(toReplace, beReplace));
    }
}
