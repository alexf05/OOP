import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class sum {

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

        final String inputFile = "nrapprime.in";
        final String outputFile = "nrapprime.out";

        int n = 0;
        int cnt = 0;

        try (
                Scanner sc = new Scanner(new File(inputFile));
                PrintWriter output = new PrintWriter(outputFile)
        ) {

            if (sc.hasNextInt()) {
                n = sc.nextInt();
            }

            for (int i = 0; i < n; i++) {
                if (sc.hasNextInt()) {
                    int x = sc.nextInt();
                    if (is_prime(x)) {
                        cnt++;
                    }
                } else {
                    break;
                }
            }

            output.println(cnt);

        } catch (FileNotFoundException e) {
            System.err.println("Eroare fatala: Fisierul de intrare " + inputFile +
                    " nu a fost gasit sau nu s-a putut scrie in " + outputFile);
        }
    }
}