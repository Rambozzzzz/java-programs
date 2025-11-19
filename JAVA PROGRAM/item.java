import java.util.Scanner;

class Item {
    int itemid;
    float prize;
    int quantity;

    void setData() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter item id:");
        itemid = sc.nextInt();
        System.out.println("Enter prize:");
        prize = sc.nextFloat();
        System.out.println("Enter quantity:");
        quantity = sc.nextInt();
    }

    void display() {
        System.out.println("Item ID: " + itemid);
        System.out.println("Prize: " + prize);
        System.out.println("Quantity: " + quantity);
    }

    public static void main(String[] args) {
        Item s1 = new Item();
        s1.setData();
        s1.display();
    }
}
