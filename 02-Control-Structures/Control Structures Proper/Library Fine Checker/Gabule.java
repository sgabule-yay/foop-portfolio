import java.util.Scanner;
    public class Gabule{
        public static void main(String[] args){
            Scanner input = new Scanner (System.in);
            
            String name = input.nextLine();
            char bookType = input.next().charAt(0);
            int daysOverdue = input.nextInt();
            
            
            double ratePerDay;
            if (bookType == 'R'){
                ratePerDay = 20.00;
            } else if (bookType == 'F'){
                ratePerDay = 10.00;
            } else {
                ratePerDay = 5.00;
            }
            
            double fine = daysOverdue * ratePerDay;
            String borrowingStatus;
            
            if (fine >= 100){
                borrowingStatus = "Suspended";
            } else{
                borrowingStatus = "Allowed";
            }
            System.out.printf("Borrower: %s%n", name);
            System.out.printf("Days Overdue: %d%n", daysOverdue);
            System.out.printf("Fine: P%.2f%n", fine);
            System.out.printf("Borrowing: %s", borrowingStatus);
        }
    }