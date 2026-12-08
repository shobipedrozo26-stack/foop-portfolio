import java. util.Scanner;

public class Pedrozo{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        int mealNumber = 0;
        int qty = 0;
        String meal = "";
        double price = 0.0;
        double total = 0.0;
        
        System.out.print("Enter Meal Number: ");
        mealNumber = input.nextInt();
        System.out.print("Enter Quantity: ");
        qty = input.nextInt();
        
        switch (mealNumber){
            case 1: 
                meal = "Chicken Adobo with Rice";
                price = 65.00;
                break;
            case 2:
                meal = "Pork Sinigang with Rice";
                price = 75.00;
                break;
            case 3: 
                meal = "Pancit Canton";
                price = 45.00;
                break;
            case 4:
                meal = "Tortang Talong with Rice";
                price = 55.00;
                break;
            default:
                price = 0;
                
        }
        
        if (price == 0) {
            System.out.println("Invalid meal number: ");
        } else {
            total = price * qty;
            
            System.out.println("\nMeal: " + meal);
            System.out.printf("Price P%.2f%n", price);
            System.out.println("Quantity: " + qty);
            System.out.printf("Total: P%.2f%n", total);
        }
    }
}