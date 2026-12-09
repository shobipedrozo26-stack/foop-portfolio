import java.util.Scanner;

public class Pedrozo{
    public static void main(String[] args){
        final double BOAT_FARE = 30.00;
        final double ENTRANCE_FEE = 150.00;
        final double COTTAGE = 1500.00;
        
        Scanner input = new Scanner(System.in);
        String leader = input.nextLine().trim();
        int people = input.nextInt();
        int minutes = input.nextInt();
        double budget = input.nextDouble();
        
        double boatCost = BOAT_FARE * 2 * people;
        double entranceCost = ENTRANCE_FEE * people;
        double total = boatCost + entranceCost + COTTAGE;
        double perPerson = total / people;
        
        int hours = minutes / 60;
        int mins = minutes % 60;
        
        boolean withinBudget = perPerson <= budget;
        
        System.out.println("Day Trip to \"Island Garden City of Samal\"");
        System.out.println("Leader: " + leader);
        System.out.println("Group Size: " + people);
        System.out.printf("%-14s%12s%n", "Item", "Amount (P)");
        System.out.printf("%-14s%12.2f%n", "Boat Fare", boatCost);
        System.out.printf("%-14s%12.2f%n", "Entrance Fee", entranceCost);
        System.out.printf("%-14s%12.2f%n", "Cottage", COTTAGE);
        System.out.printf("%-14s%12.2f%n", "Total", total);
        System.out.printf("%-14s%12.2f%n", "Per Person", perPerson);
        System.out.println("Travel Time: " + hours + " hr " + mins + " min");
        System.out.println("Within Budget: " + withinBudget);
    }
}