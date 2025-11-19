class student {
    int rollno;
    String name;
    int age;
    char grade;

    void setData(int r, String n, int a, char g) {
        rollno = r;
        name = n;
        age = a;
        grade = g;
    }

    void display() {
        System.out.println("Roll No: " + rollno);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Grade: " + grade);
    }

    public static void main(String args[]) {
        student s1 = new student();
        s1.setData(07, "Anuj", 21, 'A');
        s1.display();
    }
}
