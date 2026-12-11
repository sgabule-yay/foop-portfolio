import java.util.Scanner;
    public class Gabule{
        public static void main(String[] args){
            
            Scanner input = new Scanner(System.in);
                
                double balance = input.nextDouble();
                int choice = 0;
                
                while (choice != 4){
                    choice = input.nextInt();
                
                
                switch (choice){
                    case 1:
                        double cashIn = input.nextDouble();
                        balance += cashIn;
                        
                    System.out.printf("Cash In: P%.2f | Balance: P%.2f%n", cashIn, balance);
                    break;
                    
                    case 2:
                        double payment = input.nextDouble();
                        
                        if (payment > balance){
                            System.out.println("Payment declined. Not enough balance.");
                        }else{
                            balance -= payment;
                            System.out.printf("Payment: P%.2f | Balance: P%.2f%n", payment, balance);
                        }
                        break;
                        
                        case 3:
                            System.out.printf("Balance: P%.2f%n", balance);
                            break;
                            
                        case 4:
                            System.out.println("Thank you!");
                            break;
                            
                        default:
                            System.out.println("Invalid choice.");
                            break;
                        }    
                    }
            
                   
            System.out.printf("Final Balance: P%.2f%n", balance);
            
        }
    }