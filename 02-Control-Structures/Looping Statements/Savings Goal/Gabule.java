import java.util.Scanner;
    public class Gabule{
        public static void main(String[] args){
            Scanner input = new Scanner(System.in);
            
            String itemName = input.nextLine();
            double itemPrice = input.nextDouble();
            double savings = input.nextDouble();
            
            double totalSavings = 0;
            int weeks = 0;
            while (totalSavings < itemPrice){
                weeks++;
                totalSavings += savings;
                System.out.printf("Week %d: P%.2f%n", weeks, totalSavings);
                
                
            }
            
            double extraMoney = totalSavings - itemPrice;
            System.out.printf("Item: %s%n", itemName);
            System.out.printf("Weeks Needed: %d%n", weeks);
            System.out.printf("Extra Money: P%.2f", extraMoney);
        }
    }