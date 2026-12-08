import java.util.Scanner;

public class Pedrozo{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter Student Name: ");
        String name = input.nextLine();
        System.out.print("Enter Grade: ");
        int grade = input.nextInt();
        
        System.out.println("\nName: " + name);
        System.out.println("Grade: " + grade);
        
        if (grade >= 75) {
            System.out.println("Remarks: Passed");
        } else {
            System.out.println("Remarks: Failed");
        }
    }
}