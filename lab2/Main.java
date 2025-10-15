import java.util.Arrays;
import java.util.Scanner;

class Complex {
    // TODO [0]: add fields

    // TODO [1]: add constructors

    // TODO [2]: add getters and setters

    // TODO [3]: add "addWithComplex()"

    // TODO [4]: add "showNumber()"
}

class Student {
    private int id;
    private String name, surname;

    public Student (int id, String name, String surname) {
        this.id = id;
        this.name = name;
        surname = surname;
    }

    // copy constructor - se copiaza un obiect
    public Student (Student st) {
        this.id = st.id;
        this.name = st.name;
        this.surname = surname;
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

    // TODO [1]: add constructor

    // TODO [2]: add getters and setters

    // TODO [3]: add "showDetails()"

    // TODO [4]: add "changeCoords()""
}

class Polygon {
    // TODO [0]: add fields

    // TODO [1]: add constructors

    // TODO [2]: add "showDetails()"
}

class ContBancar {
    // TODO [0]: add fields (Hint: static and non-static)

    // TODO [1]: add constructor

    // TODO [2]: add "showDetails()"

    // TODO [3]: add "depositSold()"

    // TODO [4]: add "extractSold()"

    // TODO [5]: add "setDobandaAnuala()"

    // TODO [6]: add "calculateDobanda()"
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int task = scanner.nextInt();

        // -------TASK 1-------
        // TODO: Uncomment the code after implementing the task.
        // Complex z1 = new Complex();
        // Complex z2 = new Complex(3, -4);
        // Complex z3 = new Complex(2, 1);
        // Complex z4 = new Complex(z2);
        // --------------------

        // -------TASK 3-------
        // TODO: Uncomment the code after implementing the task.
        // float[] values = {1.0f, 2.0f, 3.0f, 4.0f, 5.0f, 6.0f, 7.0f, 8.0f, 9.0f, 10.0f};
        // Polygon p = new Polygon(values);
        // --------------------

        // -------TASK 4-------
        // TODO: Uncomment the code after implementing the task.
        // ContBancar cont1 = new ContBancar("Gigel", 1000);
        // ContBancar cont2 = new ContBancar("Mihai", 1500);
        // --------------------

        switch(task) {
            case 1:
                // Task 1
                // z1.showNumber();
                // z2.showNumber();
                // z3.showNumber();
                // z4.showNumber();

                // z4.addWithComplex(z3);
                // z4.showNumber();
                break;
            case 2:
                // Task 2
                // Student student1 = new Student (42, "Decebal", "Popescu");
                /*
                    noi dorim sa facem o copie a obiectului student1, numita student2
                    apoi sa modificam copia respectiva
                */
                // Student student2 = student1;

                // student2.setName("Cezar");
                // student2.setSurname("Ghiu");

                /*
                    trebuie sa afiseze
                    Name: Decebal
                    Surname: Popescu
                    Student ID: 42
                */
                // student1.show();

                /*
                    trebuie sa afiseze
                    Name: Cezar
                    Surname: Ghiu
                    Student ID: 42
                */
                // student2.show();
                break;
            case 3:
                // Task 3
                // System.out.println(p.showDetails());
                break;
            case 4:
                // System.out.println(cont1.showDetails());
                // System.out.println(cont2.showDetails());

                // cont1.depositSold(500);
                // cont2.extractSold(300);
                // ContBancar.setDobandaAnuala(30);
                // System.out.println(cont1.showDetails());
                // System.out.println(cont2.showDetails());
                break;
        }
    }
}
