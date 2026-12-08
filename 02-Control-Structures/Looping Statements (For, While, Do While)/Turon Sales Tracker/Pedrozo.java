import java.util.Scanner;

public class Pedrozo{
    public static void main(String[] args){
        final double PRICE = 15.00;
        final int LIMIT = 120;
        Scanner input = new Scanner(System.in);
        
        int days = input.nextInt();
        int totalPieces = 0;
        int soldOutDays = 0;
        
        for (int day = 1; day <= days; day++) {
            int pieces = input.nextInt();
            
            System.out.println("Day " + day + ": " + pieces + " pieces");
            
            totalPieces += pieces;
            if (pieces >= LIMIT) {
                soldOutDays++;
            }
        }
        
        double totalSales = totalPieces * PRICE;
        double average = (double) totalPieces / days;
        
        System.out.println("Total Pieces: " + totalPieces);
        System.out.printf("Total Sales: P%.2f%n", totalSales);
        System.out.printf("Average per Day: %.2f%n", average);
        System.out.println("Sold-Out Days: " + soldOutDays);
    }
}