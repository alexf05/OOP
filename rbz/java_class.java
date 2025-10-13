//import java.util.Scanner;
//
//public class java_class{
//    int x = 4, y = 6;
//    static String a = "alex";
//
//
//
//
//    public static void main(String[] args) {
////        System.out.println("Invalid");
////        System.out.println(a);
////        Scanner sc = new Scanner(System.in);
////
////        int x = sc.nextInt();
////        System.out.println(x);
////
////
////
////
////        masina ferrari = new masina("albastru");
////        ferrari.vrom_vrom();
////        ferrari.culoare = "rosu";
//        ferrari.modify_hp(150);
////        System.out.println(ferrari.hp + " " + ferrari.culoare);
//
//        System.out.println(args.length);
//        if (args.length > 0 && args[0].equals("monza")) {
//            System.out.println("RedBull castiga");
//        } else if (args.length > 1 && args[1].equals("canada")) {
//            System.out.println("Lando intra in zid");
//        } else {
//            System.out.println("Ferarri tot in depresie");
//        }
//
//
//    }
//
//}
//
//class masina {
//    int hp = 100;
//    String culoare;
//
//
//    public masina (String culoare) {
//        this.culoare = culoare;
//    }
//
//    public masina () {
//        culoare = "rosu";
//    }
//
//    void vrom_vrom () {
//        System.out.println("Vrom vrom");
//    }
//
//    void modify_hp (int hp_nou) {
//        hp = hp_nou;
//    }
//}



import java.util.Scanner;

public class java_class {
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
