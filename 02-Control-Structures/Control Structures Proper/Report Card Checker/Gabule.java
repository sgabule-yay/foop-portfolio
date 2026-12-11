import java.util.Scanner;

public class Gabule {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        System.out.println("Enter Name: ");
        String name = input.nextLine();
        System.out.println("Enter 1st Grade: ");
        double grade1 = input.nextDouble();
        System.out.println("Enter 2nd Grade: ");
        double grade2 = input.nextDouble();
        System.out.println("Enter 3rd Grade: ");
        double grade3 = input.nextDouble();
        System.out.println("Enter 4th Grade: ");
        double grade4 = input.nextDouble(); 
        
        double sum = grade1 + grade2 + grade3 + grade4;
        double avg = sum / 4;
        
        String descriptor;
        if(avg >= 90){
            descriptor = "Outstanding";
        }
        else if(avg >= 85){
            descriptor = "Very Satisfactory";
        }
        else if(avg >= 80){
            descriptor = "Satisfactory";
        }
        else if(avg >= 75){
            descriptor = "Fairly Satisfactory";
        }
        else{
            descriptor = "Did Not Meet Expectations";
        }
        
        String remarks;
        if(avg >= 75){
            remarks = "Passed";
        } else {
            remarks = "Failed";
        }
            
        String honorStatus;
        if(avg >= 98){
            honorStatus = "With Highest Honors";
        } else if(avg >= 95){
            honorStatus = "With High Honors";
        } else if(avg >= 90){
            honorStatus = "With Honors";
        } else{
            honorStatus = "None";
        }
        
        
        System.out.printf("Name: %s%n", name);
        System.out.printf("Average: %.2f%n", avg);
        System.out.printf("Descriptor: %s%n", descriptor);
        System.out.printf("Remarks: %s%n", remarks);
        System.out.printf("Honor: %s%n", honorStatus);
    }
}