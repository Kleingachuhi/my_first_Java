import java.util.Scanner;
public class Subtraction {
    public static void main(String args[]) {
        Scanner input = new Scanner(System.in);
        int number1;
        int number2;
        int subtract;

        System.out.println("Enter first number: ");
        number1= input.nextInt();

        System.out.println("Enter second number: ");
        number2= input.nextInt();

        subtract = number1 - number2;
        System.out.printf("Difference is %d\n",subtract);

    }
}
