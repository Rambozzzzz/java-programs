class student {
    String name;
    int roll;
    void input(String s, int n) {
        name = s;
        roll = n;
    }
}

class marks extends student {
    double m1, m2, m3, percentage; // added 'percentage'

    marks(double a, double b, double c) {
        m1 = a;
        m2 = b;
        m3 = c;
    }

    void display() {
        percentage = (m1 + m2 + m3) / 3;
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + roll);
        System.out.println("Marks 1: " + m1);
        System.out.println("Marks 2: " + m2);
        System.out.println("Marks 3: " + m3);
        System.out.println("Percentage: " + percentage);
    }
public class Inher{
    public static void main(String[] args) {
        marks m = new marks(85.5, 90.0, 78.5);
        m.input("John Doe", 101);
        m.display();
    }
  }
}
