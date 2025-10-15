//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//        int n = sc.nextInt();
//
//        // TODO
//        int new_n;
//        while (n > 9) {
//            new_n = 0;
//            while (n > 0) {
//                new_n = new_n + n % 10;
//                n /= 10;
//            }
//            n = new_n;
//        }
//        System.out.println("Cifra de control = " + n);
//    }
//}

//
//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//        int n = sc.nextInt();
//
//        // TODO
//        float pi = 0;
//        float pf = 0;
//        for (int i = 0; i < n; i++) {
//            pf = 1.0f / (2 * i + 1);
//            if (i % 2 == 1) {
//                pf = -pf;
//            }
//            pi += pf;
//        }
//        pi = 4.0f * pi;
//        System.out.println("Aproximare pi = " + pi);
//    }
//}


//
//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//
//        int n = scanner.nextInt();
//        scanner.nextLine();
//
//        char[] chars = new char[n];
//        int v = 0, c = 0;
//        String voc = "aeiouAEIOU";
//        for (int i = 0; i < n; i++) {
//            chars[i] = scanner.nextLine().charAt(0);
//            if(voc.indexOf(chars[i]) >= 0){
//                v++;
//            } else {
//                c++;
//            }
//        }
//        System.out.println("Vocale: " + v);
//        System.out.println("Consoane: " + c);
//
//        // TODO
//    }
//}


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        // TODO
        int [][] pascal = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= i; j++) {
                if(j == 0 || j == i) {
                    pascal[i][j] = 1;
                } else {
                    pascal[i][j] = pascal[i-1][j-1] + pascal[i-1][j];
                }
            }
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.print(pascal[i][j] + " ");
            }
            System.out.println();
        }
    }
}




