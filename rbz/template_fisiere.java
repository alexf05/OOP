import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

//numele clasei trebuie sa fie la fel ca numele fisierului
//pe pbinfo specifica care trebuie sa fie
public class template_fisiere {

    static boolean is_prime(int x) {
        if (x <= 1) return false;
        for(int i = 2; i * i <= x; i++) {
            if (x % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {

        //doar schimbat numele la file
        final String inputFile = "nrapprime.in";
        final String outputFile = "nrapprime.out";

        int n = 0;
        int cnt = 0;

        try (
                Scanner sc = new Scanner(new File(inputFile));
                PrintWriter output = new PrintWriter(outputFile)
        ) {
            //TODO
            //aici rezolvi problema

            //DO NOT MODIFY
            //pentru eroarea daca nu gaseste fisiere
        } catch (FileNotFoundException e) {
            System.err.println("Eroare fatala: Fisierul de intrare " + inputFile +
                    " nu a fost gasit sau nu s-a putut scrie in " + outputFile);
        }
    }
}