import java.util.Scanner;

public class Pedrozo{
    public static void main(String[] args){
        
        Scanner input = new Scanner(System.in);
        
        String name = input.nextLine();
        double allowance = input.nextDouble();
        
        double daily = allowance / 5;
        
        System.out.println("Name: " + name);
        System.out.printf("Weekly Allowance: P%.2f%n", allowance);
        System.out.printf("Daily Allowance: P%.2f%n", daily);  
        
    }
}