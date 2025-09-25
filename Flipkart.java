import java.util.Scanner;

class Flipkart {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        FlipkartDetails fd = new FlipkartDetails("Prajwal", "Prajju!@@");

        System.out.println("Your order has been selected");
        int paymentChoice;

        do {
            System.out.println("\nProceed with the details:");
            System.out.println("1 for UPI");
            System.out.println("2 for Card");
            System.out.println("3 for Cash on Delivery");
            System.out.println("4 for Exit");
            System.out.print("Enter your payment choice: ");
            paymentChoice = sc.nextInt();

            switch (paymentChoice) {
                case 1:
                    System.out.println("\nThanks for selecting UPI Payment");
                    System.out.println("----------------------");
                    System.out.print("Enter your UPI PIN: ");
                    long upiPin = sc.nextLong();
                    fd.payment(upiPin);
                    break;
                case 2:
                    System.out.println("\nThanks for selecting Card Payment");
                    System.out.println("-------------------------");
                    System.out.print("Enter your card number: ");
                    String card = sc.next();  
                    fd.payment(card);
                    break;
                case 3:
                    System.out.println("\nThanks for selecting Cash on Delivery");
                    System.out.println("--------------------");
                    System.out.print("Enter the cash amount received: ");
                    int amount = sc.nextInt();
                    fd.payment(amount);
                    break;
                case 4:
                   return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (paymentChoice != 4);

        sc.close();
    }
}

class FlipkartDetails {
    Scanner sc = new Scanner(System.in);
    String username;
    String password;

    FlipkartDetails(String username, String password) {
        this.username = username;
        this.password = password;
    }
    void payment(long id) {
        System.out.println("UPI PIN verified: " + id);
        System.out.println("Payment successful via UPI");
    }
    void payment(String card) {
        System.out.println("Card number received: " + card);
        System.out.println("Card Transaction successful");
        System.out.println("Thank you");
    }
    void payment(int amnt) {
        System.out.println("Amount received: " + amnt);
        System.out.println("Cash payment successful. Thank you!");
    }
}
