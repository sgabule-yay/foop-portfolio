public class Gabule{
    public static void main(String[] args){
        int seconds = 4000;
        
        int quizScore1 = 85;
        int quizScore2 = 90;
        int quizScore3 = 78;
        double avg = (double)(quizScore1 + quizScore2 + quizScore3) / 3;
        boolean evenCheck = seconds % 2 == 0;
        
        int hours = (int) seconds / 3600;
        int minutes = (int) (seconds % 3600) / 60;
        int remainingSeconds = (int) seconds % 60;
        System.out.printf("%s seconds = %d hr %d min %d sec %n", seconds, hours, minutes, remainingSeconds);
        System.out.printf("Average of %d, %d, %d = %.14f %n", quizScore1, quizScore2, quizScore3, avg);
        System.out.printf("Is %d even? %b", seconds, evenCheck);
        
    }
}