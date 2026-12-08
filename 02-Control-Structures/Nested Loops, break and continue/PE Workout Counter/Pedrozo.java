import java.util.Scanner;

public class Pedrozo{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        String exercise = sc.nextLine().trim();
        int sets = sc.nextInt();
        int reps = sc.nextInt();
        
        System.out.println("Exercise: " + exercise);
        
        for (int s = 1; s <= sets; s++){
            System.out.print("Set " + s + ":");
            for (int r = 1; r <= reps; r++){
                System.out.print(" " + r);
            }
            System.out.println();
        }
        
        int totalReps = sets * reps;
        System.out.println("Total Reps: " + totalReps);
        
    }
}