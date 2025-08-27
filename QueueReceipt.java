// Abdul Haq Haaziq bin Haji Mohd Taha (24FTT2804)    G.C: DCNG04

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class QueueReceipt {
    public static void main(String[] args) throws IOException {
        Scanner input = new Scanner(System.in);
        
        // Change user name to UPPERCASE
        System.out.print("Enter name: ");
        String nameSmall = input.nextLine();
        String nameBig = nameSmall.toUpperCase();
        
        // Generate queue number using random number
        double random = Math.random() * 100;
        int number = (int)random;

        // Create Receipt
        String filename = "C:/Practical 5/QReceipt.txt";
        FileWriter fw = new FileWriter(filename);
        
        // Date Format
        LocalDateTime ldt = LocalDateTime.now();
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");     
        String formattedLDT = ldt.format(dtf);
        
        fw.write("" + formattedLDT + "\n");
        fw.write("\n Hi, " + nameBig + "\n");
        fw.write("\n Your Queue No is : " + number);
        fw.close();

        System.out.println("Receipt generated. Thank you.");
    }
}
