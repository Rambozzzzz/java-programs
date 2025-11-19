import java.util.Scanner;

class Rectangle {
    double length;
    double breadth;
    double area;

    void readValues() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter length of rectangle: ");
        length = sc.nextDouble();
        System.out.print("Enter breadth of rectangle: ");
        breadth = sc.nextDouble();
    }

    void calculateArea() {
        area = length * breadth;
    }

    void display() {
        System.out.println("\nRectangle Details:");
        System.out.println("Length  : " + length);
        System.out.println("Breadth : " + breadth);
        System.out.println("Area    : " + area);
    }

    public static void main(String[] args) {
        Rectangle rect = new Rectangle();
        rect.readValues();
        rect.calculateArea();
        rect.display();
    }
}
