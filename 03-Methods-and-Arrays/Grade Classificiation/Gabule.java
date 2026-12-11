import java.util.Scanner;

    public class Gabule{
        public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        System.out.print("How many grades will you input? ");
        int numberOfgrades = input.nextInt();
        int countPassed = 0;
        int countFailed = 0;
        int grades [] = new int[numberOfgrades];
        
        for(int i = 0; i < numberOfgrades; i++){
            grades[i] = input.nextInt();
        
        
        
        if(grades[i] >= 75){
            countPassed++;
        
        
        }else{
            countFailed++;
        }
        
        
        
        }
        
        
        System.out.println("Results: ");
        System.out.println("Pass: " + countPassed);
        System.out.println("Fail: " + countFailed);

        
        
        }
    }
    