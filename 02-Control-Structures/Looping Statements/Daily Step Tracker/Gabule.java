import java.util.Scanner;
    public class Gabule{
        public static void main(String[] args){
            Scanner input = new Scanner(System.in);
            
            final double GOAL = 10000;
            int days = input.nextInt();
            
            int total = 0;
            int goalDays = 0;
            for (int day = 1; day <= days; day++){
                int steps = input.nextInt();
                System.out.println("Day " + day + ": " + steps + " steps");
                total += steps;
                if (steps >= GOAL){
                    goalDays++;
                }
            }
            
            double avg = (double) total / days;
            System.out.printf("Total Steps: %d%n", total);
            System.out.printf("Average Steps: %.2f%n", avg);
            System.out.printf("Days Goal Reached: %d", goalDays);
            
            
        }
    }