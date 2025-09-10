import java.util.Scanner;

abstract class PaymentMethod {
    public abstract void pay(double amount);
}


class CreditCardPayment extends PaymentMethod {

    public void pay(double amount) {
        System.out.println("Paid ₹" + amount + " using Credit Card.");
    }
}


class DebitCardPayment extends PaymentMethod {

    public void pay(double amount) {
        System.out.println("Paid ₹" + amount + " using Debit Card.");
    }
}


class UPIPayment extends PaymentMethod {

    public void pay(double amount) {
        System.out.println("Paid ₹" + amount + " using UPI.");
    }
}

public class PaymentSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        System.out.print("Enter the payment amount: ₹");
        double amount = sc.nextDouble();


        System.out.println("Choose Payment Method:");
        System.out.println("1. Credit Card");
        System.out.println("2. Debit Card");
        System.out.println("3. UPI");

        int choice = sc.nextInt();
        PaymentMethod payment;


        switch (choice) {
            case 1:
                payment = new CreditCardPayment();
                break;
            case 2:
                payment = new DebitCardPayment();
                break;
            case 3:
                payment = new UPIPayment();
                break;
            default:
                System.out.println("Invalid choice. Exiting.");
                return;
        }


        payment.pay(amount);

        sc.close();
    }
}
