class stu {
    int r;
    String nm;   // 'String' must start with a capital letter

    stu(int r, String nm) {
        this.r = r;
        this.nm = nm;
    }

    void display() {
        System.out.println("roll no is " + r);
        System.out.println("name is " + nm);
    }

    public static void main(String args[]) {   // 'static' not 'stattic', 'String' capitalized
        stu s1 = new stu(1, "anuj");
        stu s2 = new stu(2, "raj");
        s1.display();
        s2.display();
    }
}
