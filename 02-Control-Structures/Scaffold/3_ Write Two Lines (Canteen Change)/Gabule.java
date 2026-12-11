import java.util.Scanner;
    public class Gabule{
        public static void main(String[] args){
        Scanner input = new Scanner(System.in);
            double price = input.nextDouble();
            double quantity = input.nextDouble();
            double cashGiven = input.nextDouble();
            
            double total = price * quantity;
            double change = cashGiven - total;
        System.out.printf("Total: P%.2f%n", total);
        System.out.printf("Cash: P%.2f%n", cashGiven);
        System.out.printf("Change: P%.2f", change);
        
        }
    }