public class electricity {
    public static void main(String[] args) {
        int unit = 250;
        int bill;

        if (unit < 100) {
            bill = unit * 3 + 300;
        } else if (unit >= 100 && unit < 200) {
            bill = unit * 4 + 300;
        } else if (unit >= 200 && unit < 300) {
            bill = unit * 5 + 300;
        } else {
            bill = unit * 7 + 300;
        }

        System.out.println("Electricity bill for " + unit + " units is: ₹" + bill);
    }
}
