import java.util.Scanner;

    public class Gabule{
        public static void main(String[] args){
            Scanner input = new Scanner(System.in);
            
            final double sCost = 285.00;
            final int packs = 5; 
            int shirts = input.nextInt();
            input.nextLine();
            String name = input.nextLine();
            char size = input.next().charAt(0);
            double paidAmount = input.nextDouble();
            int packsOf5 = shirts / packs;
            int looseShirt = shirts % packs;
            
            double totalCost = shirts * sCost;
            double balance = totalCost - paidAmount;
            int percentPaid = (int)((paidAmount / totalCost) * 100);
            boolean fullyPaid = paidAmount >= totalCost;
            System.out.printf("Buyer: %s%n", name);
            System.out.printf("Size: %c%n", size);
            System.out.printf("Shirts: %d%n", shirts);
            System.out.printf("Packs of 5: %d%n", packsOf5);
            System.out.printf("Loose Shirts: %d%n", looseShirt);
            System.out.printf("Total Cost: P%.2f%n", totalCost);
            System.out.printf("Amount Paid: P%.2f%n", paidAmount);
            System.out.printf("Balance: P%.2f%n", balance);
            System.out.printf("Percent Paid: %d%%%n", percentPaid);
            System.out.printf("Fully Paid: %b", fullyPaid);
        }
    }