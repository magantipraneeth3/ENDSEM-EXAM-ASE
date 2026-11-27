import java.util.Scanner;

public class Canteen {

    static int price = 0;
    static int quantity = 0;

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        int choice;
        int total = 0;
        int discount = 0;
        int unusedVariable = 100;

        System.out.println("===== COLLEGE CANTEEN =====");
        System.out.println("1. Idly - Rs. 30");
        System.out.println("2. Dosa - Rs. 40");
        System.out.println("3. Meals - Rs. 80");
        System.out.println("4. Biryani - Rs. 120");

        System.out.print("Enter your choice: ");
        choice = sc.nextInt();

        System.out.print("Enter quantity: ");
        quantity = sc.nextInt();

        if (choice == 1) {
            price = 30;
        }
        else if (choice == 2) {
            price = 40;
        }
        else if (choice == 3) {
            price = 80;
        }
        else if (choice == 4) {
            price = 120;
        }
        else {
            System.out.println("Invalid choice");
        }

        total = price * quantity;

        if (total > 200) {
            discount = 10;
        }

        int finalBill = total - discount;

        System.out.println("========== BILL ==========");
        System.out.println("Item Price: " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Total Amount: " + total);
        System.out.println("Discount: " + discount);
        System.out.println("Final Bill: " + finalBill);

        sc.close();
    }
}
