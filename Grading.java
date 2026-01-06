import java.util.Scanner;
public class Grading {
    public static void main(String args[]) {
        Scanner input = new Scanner(System.in);
        int grade;
        int question_scores;
        int level_score;

        System.out.println("Enter your KCSE grade: ");
        grade= input.nextInt();

        System.out.println("Enter Interview questions scores: ");
        question_scores= input.nextInt();

        System.out.println("Enter Confidence Level score:  ");
        level_score = input.nextInt();

        if (grade >64 && question_scores >5) {
            System.out.printf("Success.You have been admitted. \n");
    
        } else if (grade > 64 && level_score >4) {
         System.out.printf("Success. You have been admitted. \n") ;

        } else {
            System.out.printf("Unfortunately you have been rejected. Good luck \n");
        }
    }
}