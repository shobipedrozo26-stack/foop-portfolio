import java.util.Scanner;

public class Pedrozo{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        System.out.print("How many grades will you input? ");
        int n = input.nextInt();
        int[] grade = new int[n];
        
        int passCount = 0;
        int failCount = 0;
        
        for(int i = 0; i < n; i++){
            System.out.print("Enter grade " + (i+1) + ": ");
            grade[i] = input.nextInt();
        
            if (grade[i] >= 75) {
                passCount++;
            } else {
                failCount++;
            }
        }
        
        System.out.println("\nResults:");
        System.out.println("Pass: " + passCount);
        System.out.println("Fail: " + failCount);
        
    
    
    }
}