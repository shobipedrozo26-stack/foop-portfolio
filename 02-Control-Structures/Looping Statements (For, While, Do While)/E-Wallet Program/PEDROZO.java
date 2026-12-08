import java.util.Scanner;

public class PEDROZO{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        double balance = input.nextDouble();
        
        while (true){
            int choice = input.nextInt();
            
            if (choice == 1) {
                double amount = input.nextDouble();
                balance += amount;
                System.out.printf("Cash In: P%.2f | Balance: P%.2f%n", amount, balance);
                
            } else if (choice == 2) {
                double amount = input.nextDouble();
                if (amount <= balance) {
                    balance -= amount;
                    System.out.printf("Payment: P%.2f | Balance: P%.2f%n", amount, balance);
                } else {
                    System.out.println("Payment declined. Not enough balance");
                }
                
            } else if (choice == 3) {
                System.out.printf("Balance: P%.2f%n", balance);
            } else if (choice == 4) {
                System.out.println("Thank you!");
                break;
            } else {
                System.out.println("Invalid choice");
            }
        }
        
        System.out.printf("Final Balance: P%.2f%n", balance);
    }
}