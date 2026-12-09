import java.util.Scanner;

public class Pedrozo{
    public static void main(String[] args){
        
        final double LOWEST_NORMAL = 18.5;
        final double OVERWEIGHT = 25.0;
        
        
        Scanner input = new Scanner(System.in);
        
        String name = input.nextLine();
        double weight = input.nextDouble();
        double height = input.nextDouble();
        
        
        double heightMeters = height / 100.0;
        double bmi = weight/(heightMeters * heightMeters);
        
        boolean normal = bmi >= LOWEST_NORMAL && bmi < OVERWEIGHT;
        
        System.out.printf("Name: %s%n", name);
        System.out.printf("Weight: %.2f kg%n", weight);
        System.out.printf("Height: %.2f m%n", heightMeters);
        System.out.printf("BMI: %.2f%n",  bmi);
        System.out.printf("Normal BMI: %b%n", normal);

    }
}