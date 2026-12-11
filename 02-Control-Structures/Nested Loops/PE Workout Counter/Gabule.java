import java.util.Scanner;
    public class Gabule{
        public static void main(String[] args){
            Scanner input = new Scanner(System.in);
            
            String exercise = input.nextLine();
            int sets = input.nextInt();
            int reps = input.nextInt();
            
            int totalReps = 0;
            
            System.out.println("Exercise: " + exercise);
            
            for (int set = 1; set <= sets; set++){
                System.out.print("Set " + set + ": ");
                
                for (int rep = 1; rep <= reps; rep++){
                    System.out.print(rep);
                    
                    if (rep < reps){
                        System.out.print(" ");
                    }
                    
                    totalReps++;
                }
                System.out.println();
                
            }
            System.out.println("Total Reps: " + totalReps);
        }
    }