import java.util.Scanner;

class Form {
    // TODO[0]: Add fields
    private String color;

    // TODO[1]: Add constructors
    Form() {
        this.color = new String("white");
    }
    Form(String color) {
        this.color = color;
    }
    // TODO[2]: Add the function getArea
    public float getArea() {
        return 0;
    }
    public String getColor() {
        return this.color;
    }
    public String printArea() {
        return "The Area is: ";
    }
    // TODO[3]: Override toString
    public String toString() {
        return "This form has the color " + this.color;
    }
    public float getDimensions() {
        return 0;
    }
    // you can edit this function, but not change its signature
    public final void printPerimeter() {
        System.out.println("Perimeter is : " + this.getDimensions());
    }
    public boolean equals(Form form) {
        return this.color == form.color;
    }
    public void printDimensions() {
        System.out.println("UNRECOGNIZED FORM");
    }
}

class Triangle extends Form {
    // TODO[0]: Add fields
    private float height, base;
    // TODO[1]: Add constructors
    Triangle() {
        super();
        this.height = 0;
        this.base = 0;
    }
    Triangle(String color, float height, float base) {
        super(color);
        this.height = height;
        this.base = base;
    }
    // TODO[2]: Override toString
    public String toString() {
        return "Triangle: " + super.toString();
    }
    // TODO[3]: Override getArea
    public float getArea() {
        return this.base * this.height / 2;
    }
    public boolean equals(Triangle triangle) {
        return this.base == triangle.base && this.height == triangle.height
                && super.equals(triangle);
    }
    public void printTriangleDimensions () {
        System.out.println("Height: " + this.height + " Base: " + this.base);
    }
    public void printDimensions () {
        System.out.println("Height: " + this.height + " Base: " + this.base);
    }
    public float getDimensions() {
        return this.base + 2 *
                (float)Math.sqrt(this.height * this.height + this.base * this.base / 4);
    }
}

class Square extends Form {

    // TODO[0]: Add fields
    private float side;
    // TODO[1]: Add constructors
    Square () {
        super();
        this.side = 0;
    }
    Square (String color, float side) {
        super(color);
        this.side = side;
    }
    // TODO[2]: Override toString
    public String toString() {
        return "Square: " + super.toString();
    }
    // TODO[3]: Override getArea
    public float getArea() {
        return this.side * this.side;
    }
    public void printSquareDimensions() {
        System.out.println("Side: " + this.side);
    }
    public void printDimensions() {
        System.out.println("Side: " + this.side);
    }
    public float getDimensions() {
        return 4 * this.side;
    }
}

class Circle extends Form {
    // TODO[0]: Add fields
    private float radius;
    // TODO[1]: Add constructors
    Circle() {
        super();
        this.radius = 0;
    }
    Circle(String color, float radius) {
        super(color);
        this.radius = radius;
    }
    // TODO[2]: Override toString
    public String toString() {
        return "Circle: " + super.toString();
    }
    // TODO[3]: Override getArea
    public float getArea() {
        return this.radius * this.radius * (float) Math.PI;
    }
    public void printCircleDimensions() {
        System.out.println("Radius: " + this.radius);
    }
    public void printDimensions() {
        System.out.println("Radius: " + this.radius);
    }
    public float getDimensions() {
        return this.radius * 2 * (float) Math.PI;
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int task = scanner.nextInt();
        // TODO: Uncomment the code after implementing the task.
        // Task 1:

        Form form1 = new Form();
        Form form2 = new Form("blue");

        // Task 2:
        Triangle triangle1 = new Triangle("red", 4, 3);
        Triangle triangle2 = new Triangle();
        Square square1 = new Square("yellow", 4);
        Square square2 = new Square();
        Circle circle1 = new Circle("green",10);
        Circle circle2 = new Circle();

//        Task 4: add in this order the elements in the shape vector: triangle1, triangle2,
//                  square1, square2, circle1, circle2

        Form [] forms = new Form[6];
        forms[0] = triangle1;
        forms[1] = triangle2;
        forms[2] = square1;
        forms[3] = square2;
        forms[4] = circle1;
        forms[5] = circle2;

        switch(task) {
            case 1:
//                Task 1:
                System.out.println(form1);
                System.out.println(form2);
                break;
            case 2:
//                Task 2:
                System.out.println(triangle1);
                System.out.println("The Area is: " + triangle1.getArea());
                System.out.println(triangle2);
                System.out.println("The Area is: " + triangle2.getArea());
                System.out.println(square1);
                System.out.println("The Area is: " + square1.getArea());
                System.out.println(square2);
                System.out.println("The Area is: " + square2.getArea());
                System.out.println(circle1);
                System.out.println("The Area is: " + circle1.getArea());
                System.out.println(circle2);
                System.out.println("The Area is: " + circle2.getArea());
                break;
            case 3:
//                Task 3:
                Triangle triangle3 = new Triangle("yellow", 4, 3);
                Triangle triangle4 = new Triangle("red", 4, 3);
                System.out.println(triangle1.equals(triangle3));
                System.out.println(triangle1.equals(triangle4));
                System.out.println(triangle1.equals(square1));
                break;
            case 4:
                // Task 4: for each element of the vector call the toString function
                for(int i = 0; i < forms.length; i++) {
                    System.out.println(forms[i].toString());
                }
                break;

            case 5:
                // Task 5: Loop through the vector from the previous exercise and, using downcasting to the appropriate class, call
                // methods specific to each class (printTriangleDimensions for Triangle, printCircleDimensions for Circle
                // printSquareDimensions for Square)
                for(int i = 0; i < forms.length; i++) {
                    if(forms[i] instanceof Triangle){
                        ((Triangle) forms[i]).printTriangleDimensions();
                    } else if(forms[i] instanceof Square) {
                        ((Square) forms[i]).printSquareDimensions();
                    } else if(forms[i] instanceof Circle) {
                        ((Circle) forms[i]).printCircleDimensions();
                    }
                }
                break;
            case 6:
                //Task 6: Show shape sizes without using instanceof
                for(int i = 0; i < forms.length; i++) {
                    forms[i].printDimensions();
                }
                break;
            case 7:
                for(int i = 0; i < forms.length; i++) {
                   forms[i].printPerimeter();
                }
                //Task 7: Show shape perimeters only using the printPerimeter method
                break;
        }
    }
}