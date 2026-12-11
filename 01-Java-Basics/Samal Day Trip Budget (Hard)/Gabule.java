import java.util.Scanner;

public class Gabule{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
       
       final double BOAT_FARE = 30.00;
       final double ENTRANCE_FEE = 150.00;
       final double COTTAGE_FEE = 1500.00;
       
       String groupLeader = input.nextLine();
       int groupSize = input.nextInt();
       int travelTimeMin = input.nextInt();
       int budgetPerPerson = input.nextInt();
       
       
       // computations
       double boatCost = (double) (BOAT_FARE * groupSize) * 2;
       double entranceCost = (double) ENTRANCE_FEE * groupSize;
       double total = entranceCost + boatCost + COTTAGE_FEE;
       double costPerPerson = (double) total / groupSize;
       boolean budgetCheck = costPerPerson <= budgetPerPerson;
       int hoursConversion = travelTimeMin / 60;
       int minutesConversion = travelTimeMin % 60;
       
       
       
       
       
       
       System.out.printf("Day Trip to \"Island Garden City of Samal\" %n");
       System.out.printf("Leader: %s%n", groupLeader);
       System.out.printf("Group Size: %d%n", groupSize);
       System.out.printf("%-14s%12s%n", "Item", "Amount (P)");
       System.out.printf("%-14s%12.2f%n", "Boat Fare", boatCost);
       System.out.printf("%-14s%12.2f%n", "Entrance Fee", entranceCost);
       System.out.printf("%-14s%12.2f%n", "Cottage", COTTAGE_FEE);
       System.out.printf("%-14s%12.2f%n", "Total", total);
       System.out.printf("%-14s%12.2f%n", "Per Person", costPerPerson);
       System.out.printf("Travel Time: %d hr %d min %n", hoursConversion, minutesConversion);
       System.out.printf("Within Budget: %b", budgetCheck);
       
    }
    
}