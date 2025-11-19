class ABC {
    int count;
    int m;

    ABC() {
        m++;
        count++;
    }

    void display() {
        System.out.println("m = " + m);
        System.out.println("count = " + count);
    }
}

class XYZ {
    public static void main(String args[]) {
        ABC a1 = new ABC();
        ABC a2 = new ABC();
        ABC a3 = new ABC();

        a1.display();
        a2.display();
        a3.display();
    }
}
