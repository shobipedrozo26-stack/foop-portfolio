import java.util.Scanner;

public class Pedrozo{
    public static void main(String[] args){
        final double PRICE = 285.00;
        final int PACK_SIZE = 5;
        
        Scanner input = new Scanner(System.in);
        
        int shirts = input.nextInt();
        input.nextLine();
        String name = input.nextLine();
        String size = input.nextLine();
        double paid = input.nextDouble();
        
        char sizeInitial = size.charAt(0);
        int packs = shirts / PACK_SIZE;
        int loose = shirts % PACK_SIZE;
        double total = shirts * PRICE; 
        double balance = total - paid;
        int percentPaid = (int) (paid / total * 100);
        boolean fullyPaid = paid >= total;
        
        System.out.println("Buyer: " + name);
        System.out.println("Size: " + sizeInitial);
        System.out.println("Shirts: " + shirts);
        System.out.println("Packs of " + PACK_SIZE + ": " + packs);
        System.out.println("Loose Shirts: " + loose);
        System.out.printf("Total Cost: P%.2f%n", total);
        System.out.printf("Amount Paid: P%.2f%n", paid);
        System.out.printf("Balance: P%.2f%n", balance);
        System.out.println("Percent Paid: " + percentPaid + "%");
        System.out.println("Fully Paid: " + fullyPaid);
        
        
    }
}