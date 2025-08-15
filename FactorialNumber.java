package Day_7;

import java.util.Scanner;

public class FactorialNumber {

	public void FactorialOfNum(int num) {
        int prod = 1;
        for (int i = num; i > 0; i--) {

            prod = prod * i;
        }
         System.out.println("Factorial of " + num + " is: " + prod);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        FactorialNumber FactOfNum = new FactorialNumber();
        FactOfNum.FactorialOfNum(number);

    }
}
