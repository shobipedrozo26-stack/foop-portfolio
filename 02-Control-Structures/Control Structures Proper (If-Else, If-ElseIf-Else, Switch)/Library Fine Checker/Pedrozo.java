import java.util.Scanner;

public class Pedrozo{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        String name = "";
        char type;
        int daysOverdue = 0;
        double fine = 0.0;
        
        System.out.print("Enter Borrower Name: ");
        name = input.nextLine();
        System.out.print("Enter Book Type: ");
        type = input.next().charAt(0);
        System.out.print("Enter Days Overdue: ");
        daysOverdue = input.nextInt();
        
        double ratePerDay;
        if (type == 'R'){
            ratePerDay = 20.00;
        }
        else if (type == 'F'){
            ratePerDay = 10.00;
        }
        else{
            ratePerDay = 5.00;
        }
        
        fine = daysOverdue * ratePerDay;
        
        System.out.println("\nBorrower: " + name);
        System.out.println("Days Overdue: " + daysOverdue);
        System.out.printf("Fine: P%.2f%n", fine);
        
        if (fine >= 100.00){
            System.out.println("Borrowing: Suspended");
        } else {
            System.out.println("Borrowing: Allowed");
        }
    }
}