import java.util.Scanner;

public class Pedrozo{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        final double MIN_FARE = 13.00;
        final double DISCOUNT = 0.20;
        
        System.out.print("Enter Passenger Type: ");
        char type = input.next().charAt(0);
        
        String passenger = "";
        double fare = 0.0;
        
        if (type == 'S') {
            passenger = "Student";
            fare = MIN_FARE - (MIN_FARE * DISCOUNT);
        }
        else if (type == 'C') {
            passenger = "Senior Citizen";
            fare = MIN_FARE - (MIN_FARE * DISCOUNT);
        }
        else if (type == 'P') {
            passenger = "PWD";
            fare = MIN_FARE - (MIN_FARE * DISCOUNT);
        }
        else {
            passenger = "Regular";
            fare = MIN_FARE;
        }
        
        System.out.println("\nPassenger: " + passenger);
        System.out.printf("Fare: P%.2f%n", fare);
    }
}