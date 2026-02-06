/*EX] [Fact.java] Write a program that takes an integer using command-line arguments and find
the factorial of that number.
a. If the given number is negative, you should print an error message without attempting
to calculate the factorial. */
import java.util.Scanner;
public class Fact {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number you want to find the factorial of: ");
        int num = input.nextInt();

        if (num < 0) {
            System.out.println("Error: factorial of negative number cannot be calculated.");
        } 
        else {
            long fact = 1;

            for (int i = 1; i <= num; i++) {
                fact = fact * i;
            }

            System.out.println("Factorial of the numver you entered is " + fact);
        }

        input.close();
    }
}
