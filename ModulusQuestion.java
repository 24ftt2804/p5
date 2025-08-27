// Abdul Haq Haaziq bin Haji Mohd Taha (24FTT2804)    G.C: DCNG04

import java.io.FileWriter;
import java.io.IOException;

public class ModulusQuestion {
    public static void main(String[] args) throws IOException {
        double random1 = Math.random() * 100;
        double random2 = Math.random() * 100;
        int number1 = (int)random1;
        int number2 = (int)random2;

        String filename = "C:/Practical 5/Modulus Questions.txt";
        FileWriter fw = new FileWriter(filename,true);
        fw.write(number1 + " % " + number2 +"\r\n");
        fw.close();

        System.out.println("A new question added");
    }
}
