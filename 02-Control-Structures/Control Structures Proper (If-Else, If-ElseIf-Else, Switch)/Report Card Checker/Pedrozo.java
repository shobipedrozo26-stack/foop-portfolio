import java.util.Scanner;

public class Pedrozo{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        String name = "";
        double average = 0.0;
        String descriptor = "";
        String remarks = "";
        String honors = "";
        
        System.out.print("Enter Student Name: ");
        name = input.nextLine();
        System.out.print("Enter 1st Quarter Grade: ");
        double grade1 = input.nextDouble();
        System.out.print("Enter 2nd Quarter Grade: ");
        double grade2 = input.nextDouble();
        System.out.print("Enter 3rd Quarter Grade: ");
        double grade3 = input.nextDouble();
        System.out.print("Enter 4th Quarter Grade: ");
        double grade4 = input.nextDouble();
        
        average = (grade1 + grade2 + grade3 + grade4) / 4.0;
        
        if (average >= 90) {
            descriptor = "Outstanding";
        } else if (average >= 85) {
            descriptor = "Very Satisfactory";
        } else if (average >= 80) {
            descriptor = "Satisfactory";
        } else if (average >= 75) {
            descriptor = "Fairly Satisfactory";
        } else {
            descriptor = "Did Not Meet Expectations";
        }
        
        if (average >= 75) {
            remarks = "Passed";
        } else {
            remarks = "Failed";
        }
        
        if (average >= 98) {
            honors = "With Highest Honors";
        } else if (average >= 95) {
            honors = "With High Honors";
        } else if (average >= 90) {
            honors = "With Honors";
        } else {
            honors = "None";
        }
        
        System.out.println("\nName: " + name);
        System.out.printf("Average: %.2f%n", average);
        System.out.println("Descriptor: " + descriptor);
        System.out.println("Remarks: " + remarks);
        System.out.println("Honor: " + honors);
    }
}
        
   