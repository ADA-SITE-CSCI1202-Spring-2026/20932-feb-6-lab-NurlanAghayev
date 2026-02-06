/* [Sum.java] Write a program that takes two integers from user using Scanner class and prints
the sum of them.*/
import java.util.Scanner;

public class Sum {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter first number to find the sum: ");
        int num_1 = input.nextInt();

        System.out.print("Enter second number to find the sum: ");
        int num_2 = input.nextInt();

        int sum = num_1 + num_2;

        System.out.println("Sum of these 2 numbers is equal to " + sum);

        input.close();
    }
}
