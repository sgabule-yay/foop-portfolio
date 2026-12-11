import java.util.Scanner;;

public class Gabule{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        int[] favoriteNumber = new int[5];
        
        
        for(int i = 0; i < 5; i++){
            favoriteNumber[i] = input.nextInt();
            
        }
        
        System.out.printf("Your favorite numbers are: %n");
        for(int l = 0; l < 5; l++){
            System.out.print("Number " + (l + 1) + ": ");
            System.out.println(favoriteNumber[l]);
        }
    }
}