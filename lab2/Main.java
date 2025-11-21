import java.util.Arrays;
import java.util.Scanner;

class Complex {
    // TODO [0]: add fields
    private int real, imaginary;
    // TODO [1]: add constructors
    Complex (int real, int imaginary) {
        this.real = real;
        this.imaginary = imaginary;
    }
    Complex() {
        this(0 ,0);
    }
    Complex (Complex complex) {
        this.real = complex.real;
        this.imaginary = complex.imaginary;
    }
    // TODO [2]: add getters and setters
    public int get_imaginary() {
        return this.imaginary;
    }
    public void set_imaginary(int img) {
        this.imaginary = img;
    }
    public int get_real(){
        return this.real;
    }
    public void set_real(int r) {
        this.real = r;
    }
    // TODO [3]: add "addWithComplex()"
    public Complex addWithComplex (Complex complex) {
        this.real += complex.real;
        this.imaginary += complex.imaginary;
        return this;
    }
    // TODO [4]: add "showNumber()"
    public void showNumber() {
        if (this.imaginary > 0) {
            System.out.println(this.real + " + i * " + this.imaginary);
        } else if (this.imaginary < 0) {
            System.out.println(this.real + " - i * " + -1 * this.imaginary);
        } else {
            System.out.println(this.real);
        }
    }
}

class Student {
    private int id;
    private String name, surname;

    public Student (int id, String name, String surname) {
        this.id = id;
        this.name = name;
        this.surname = surname;
    }

    // copy constructor - se copiaza un obiect
    public Student (Student st) {
        this.id = st.id;
        this.name = st.name;
        this.surname = st.surname;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void show () {
        System.out.printf("Name: %s\nSurname: %s\nStudent ID: %d\n%n", name, surname, id);
    }
}

class Point {
    // TODO [0]: add fields
    private float i, j;
    // TODO [1]: add constructor
    Point (float i, float j) {
        this.i = i;
        this.j = j;
    }
    // TODO [2]: add getters and setters
    public float get_i() {
        return this.i;
    }
    public float get_j() {
        return this.j;
    }
    public void set_i(float i){
        this.i = i;
    }
    public void set_j(float j) {
        this.j = j;
    }
    // TODO [3]: add "showDetails()"
    public String toString() {
        return "(" + this.i + ", " + this.j + ")";
    }
    // TODO [4]: add "changeCoords()""
    public void changeCoords(float i, float j) {
        this.i = i;
        this.j = j;
    }
}

class Polygon {
    // TODO [0]: add fields
    private int n;
    private Point[] p;
    // TODO [1]: add constructors
    Polygon(int n) {

        this.n = n;
        p = new Point[n];
    }
    Polygon(float []v) {
        this.n = v.length / 2;
        p = new Point[n];
        for(int i = 0; i < n; i++) {
            p[i] = new Point(v[2 * i], v[2 * i + 1]);
        }
    }
    
    // TODO [2]: add "showDetails()"
    public String showDetails() {
        return Arrays.toString(this.p);
    }
}

class ContBancar {
    // TODO [0]: add fields (Hint: static and non-static)
    private String name;
    private int sold;
    private static double dobanda = 0;
    // TODO [1]: add constructor
    public ContBancar(String nume, int sold) {
        this.name = new String (nume);
        this.sold = sold;
    }
    // TODO [2]: add "showDetails()"
    public String showDetails() {
//        Titular [NUME] are in cont [SUMA] RON si o dobanda de [dobanda]."
        return "Titular " + this.name + " are in cont " + this.sold + " RON si o dobanda de " +
                this.calculateDobanda() + ".";
    }
    // TODO [3]: add "depositSold()"
    public void depositSold(int s) {
        this.sold += s;
    }
    // TODO [4]: add "extractSold()"
    public void extractSold(int s) {
        this.sold -= s;
    }
    // TODO [5]: add "setDobandaAnuala()"
    public static void setDobandaAnuala (double d) {
        ContBancar.dobanda = d;
    }
    // TODO [6]: add "calculateDobanda()"
    public double calculateDobanda() {
        return this.sold * dobanda / 100;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int task = scanner.nextInt();

        // -------TASK 1-------
        // TODO: Uncomment the code after implementing the task.
         Complex z1 = new Complex();
         Complex z2 = new Complex(3, -4);
         Complex z3 = new Complex(2, 1);
         Complex z4 = new Complex(z2);
        // --------------------

        // -------TASK 3-------
        // TODO: Uncomment the code after implementing the task.
         float[] values = {1.0f, 2.0f, 3.0f, 4.0f, 5.0f, 6.0f, 7.0f, 8.0f, 9.0f, 10.0f};
         Polygon p = new Polygon(values);
        // --------------------

        // -------TASK 4-------
        // TODO: Uncomment the code after implementing the task.
         ContBancar cont1 = new ContBancar("Gigel", 1000);
         ContBancar cont2 = new ContBancar("Mihai", 1500);
        // --------------------

        switch(task) {
            case 1:
                // Task 1
                 z1.showNumber();
                 z2.showNumber();
                 z3.showNumber();
                 z4.showNumber();

                 z4.addWithComplex(z3);
                 z4.showNumber();
                break;
            case 2:
                // Task 2
                 Student student1 = new Student (42, "Decebal", "Popescu");
                /*
                    noi dorim sa facem o copie a obiectului student1, numita student2
                    apoi sa modificam copia respectiva
                */
                 Student student2 = new Student(student1);

                 student2.setName("Cezar");
                 student2.setSurname("Ghiu");

                /*
                    trebuie sa afiseze
                    Name: Decebal
                    Surname: Popescu
                    Student ID: 42
                */
                 student1.show();

                /*
                    trebuie sa afiseze
                    Name: Cezar
                    Surname: Ghiu
                    Student ID: 42
                */
                 student2.show();
                break;
            case 3:
                // Task 3
                System.out.println(p.showDetails());
                break;
            case 4:
                 System.out.println(cont1.showDetails());
                 System.out.println(cont2.showDetails());

                 cont1.depositSold(500);
                 cont2.extractSold(300);
                 ContBancar.setDobandaAnuala(30);
                 System.out.println(cont1.showDetails());
                 System.out.println(cont2.showDetails());
                break;
        }
    }
}
