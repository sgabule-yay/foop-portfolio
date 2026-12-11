import java.util.Scanner;

public class Gabule{
    public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    
    String name = input.nextLine();
    final double ALLOWANCE_PER_WEEK = input.nextDouble();
    
    double dailyAllowance = ALLOWANCE_PER_WEEK / 5;
    
    

    System.out.printf("Name: %s%n", name);
    System.out.printf("Weekly Allowance: P%.2f%n", ALLOWANCE_PER_WEEK);
    System.out.printf("Daily Allowance: P%.2f", dailyAllowance);
    
    }
}