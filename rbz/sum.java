import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class sum {

    // Metoda is_prime este corecta si statica
    static boolean is_prime(int x) {
        if (x <= 1) return false; // Adaugam protectia pentru 1
        for(int i = 2; i * i <= x; i++) {
            if (x % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {

        // 1. Declarăm numele fișierelor ca String (pentru a le folosi in catch)
        final String inputFile = "nrapprime.in";
        final String outputFile = "nrapprime.out";

        // Eliminăm complet declaratiile din afara try-ului!

        int n = 0; // Initializam n aici, in caz ca nu se citeste din fisier
        int cnt = 0; // cnt este variabila locala in main

        // 2. Toata logica I/O si de procesare se muta in try-with-resources
        try (
                // Initializam resursele O SINGURA DATA
                Scanner sc = new Scanner(new File(inputFile));
                PrintWriter output = new PrintWriter(outputFile)
        ) {

            // Citim N (primul număr din fișier)
            if (sc.hasNextInt()) {
                n = sc.nextInt();
            }

            // Procesăm cele N numere rămase
            for (int i = 0; i < n; i++) {
                if (sc.hasNextInt()) {
                    int x = sc.nextInt();
                    // Nu mai este necesar '== true' si '&& x > 1' (e deja in is_prime)
                    if (is_prime(x)) {
                        cnt++;
                    }
                } else {
                    // Oprim bucla daca fișierul se termină mai devreme
                    break;
                }
            }

            // Scriem rezultatul
            output.println(cnt);

        } catch (FileNotFoundException e) {
            // Acum inputFile si outputFile sunt disponibile in catch
            System.err.println("Eroare fatala: Fisierul de intrare " + inputFile +
                    " nu a fost gasit sau nu s-a putut scrie in " + outputFile);
        }
    }
}