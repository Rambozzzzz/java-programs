import java.util.*;

public class Input {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n;
            char m;
            float p;
            String s;
            double q;
            
            System.out.println("Enter an integer value");
            n = sc.nextInt();
            System.out.println(n);
            
            System.out.println("Enter a character value");
            m = sc.next().charAt(0);
            System.out.println(m);
            
            System.out.println("Enter a float value");
            p = sc.nextFloat();
            System.out.println(p);
            
            sc.nextLine();
            
            System.out.println("Enter a string value");
            s = sc.nextLine();
            System.out.println(s);

            System.out.println("Enter a double value");
            q = sc.nextDouble();
            System.out.println(q);
        }
    }
}

