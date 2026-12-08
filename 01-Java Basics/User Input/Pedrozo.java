import java.util.Scanner;

public class Pedrozo{
    public static void main(String[] args){
        
        final double WW = 0.20;
        final double PT = 0.50;
        final double Exam = 0.30;
        final double Passing_Grade = 75.00;
        
        
        Scanner input = new Scanner(System.in);
        
        System.out.print("Name: ");
        String name = input.nextLine();
        double writtenworkAvg = input.nextDouble();
        double performancetaskAvg = input.nextDouble();
        
        double gradeBeforeExam = (writtenworkAvg * WW) + (performancetaskAvg * PT);
        double pointsNeeded = Passing_Grade - gradeBeforeExam;
        double examScoreNeeded = pointsNeeded / Exam;
        double highestPossibleGrade = gradeBeforeExam + (100.0 * Exam);
        
        
        
        System.out.println("Name: " + name);
        System.out.printf("Written Work: %.2f%n", writtenworkAvg);
        System.out.printf("Performance Task: %.2f%n", performancetaskAvg);
        System.out.printf("Grade Before Exam: %.2f%n", gradeBeforeExam);
        System.out.printf("Exam Score Needed: %.2f%n", examScoreNeeded);
        System.out.printf("Highest Possible Grade: %.2f%n", highestPossibleGrade);
    }
}