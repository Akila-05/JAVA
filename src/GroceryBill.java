import java.util.Scanner;

public class GroceryBill {

    static double SubtotalCalc(double rate, int qty) {
        return rate * qty;
    }

    static double DiscountCalc(String type, double subtotal, int week) {
        if (week == 1 || week == 3) {
            if (type.equalsIgnoreCase("Cereal"))
                return subtotal * 0.35;
            else if (type.equalsIgnoreCase("Cosmetic"))
                return subtotal * 0.05;
        }
        return 0;
    }

    static double OfferSanitary(double rate, int qty, int week) {
        if (week == 1 || week == 3) {
            int QtyToPay = (qty / 2) + (qty % 2);
            return rate * QtyToPay;
        }
        return rate * qty;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Shop Name: ");
        String shopName = sc.nextLine();
        System.out.print("Enter Shop Address: ");
        String shopAddr = sc.nextLine();

        System.out.print("Enter Product Name: ");
        String pname = sc.nextLine();

        System.out.print("Enter Product Type (Cereal/Cosmetic/Sanitary): ");
        String type = sc.nextLine();

        System.out.print("Enter Rate: ");
        double rate = sc.nextDouble();

        System.out.print("Enter Quantity: ");
        int qty = sc.nextInt();

        System.out.print("Enter Week (1 or 3): ");
        int week = sc.nextInt();

        double subtotal = SubtotalCalc(rate, qty);
        double discount = DiscountCalc(type, subtotal, week);
        double total;

        if (type.equalsIgnoreCase("Sanitary"))
            total = OfferSanitary(rate, qty, week);
        else
            total = subtotal - discount;

        System.out.println("\n----- BILL -----");
        System.out.println("Product Name : " + pname);
        System.out.println("Rate         : " + rate);
        System.out.println("Quantity     : " + qty);
        System.out.println("Subtotal     : " + subtotal);
        System.out.println("Discount     : " + discount);
        System.out.println("Total Amount : " + total);
    }
}