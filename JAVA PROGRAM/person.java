class person {
    int roll;
    int age;

    person(int m, int n) {
        roll = m;
        age = n;
    }

    void display() {
        System.out.println(roll);
        System.out.println(age);
    }

    person greater(person m) {
        if (age < m.age)
            return m;
        else
            return this;
    }

    public static void main(String ar[]) {
        person p1 = new person(5, 45);
        person p2 = new person(15, 40);
        person p3;                // ✅ just declare, no constructor call needed
        p3 = p1.greater(p2);      // ✅ get the older person
        p3.display();             // ✅ display result
    }
}
