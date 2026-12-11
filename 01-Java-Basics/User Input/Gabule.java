import java.util.Scanner;

public class Gabule{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        String name = input.nextLine();
        double writtenWork = input.nextDouble();
        double performanceTask = input.nextDouble();
        double gradewoExam = (writtenWork * 0.2) + (performanceTask * 0.5);
        double scoreNeeded = (75 - gradewoExam) / 0.30;
        double highestPosgrade = (100 * 0.30) + gradewoExam;
        System.out.printf("%nName: %s %n", name);
        System.out.printf("Written Work: %.2f %n", writtenWork);
        System.out.printf("Performance Task: %.2f %n", performanceTask);
        System.out.printf("Grade Before Exam: %.2f %n", gradewoExam);
        System.out.printf("Exam Score Needed: %.2f %n", scoreNeeded);
        System.out.printf("Highest Possible Grade: %.2f %n", highestPosgrade);
    }
    
}