import java.util.Scanner;
    public class Gabule{
        public static void main (String[] args){
            Scanner input = new Scanner(System.in);
            
            final double TURON_PRICE = 15.00;
            final int PIECE_LIMIT_DAILY = 120;
            int days = input.nextInt();
            
            int totalPieces = 0;
            int soldOutDays = 0;
            int pieces = 0;
            for (int day = 1; day <= days; day++){
                pieces = input.nextInt();
                System.out.println("Day " + day + ": " + pieces + " pieces");
                totalPieces += pieces;
                if (pieces >= PIECE_LIMIT_DAILY){
                    soldOutDays++;
                }
            }
            double totalSales = totalPieces * TURON_PRICE;
            double average = (double) totalPieces / days;
            
            System.out.printf("Total Pieces: %d%n", totalPieces);
            System.out.printf("Total Sales: P%.2f%n", totalSales);
            System.out.printf("Average per Day: %.2f%n", average);
            System.out.printf("Sold-Out Days: %d", soldOutDays);
        }
    }