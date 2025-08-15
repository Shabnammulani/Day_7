package Day_7;

import java.util.Scanner;

public class GreatestNumber {

    public void FindGreatestNum(int[]numbers){
        int max = numbers[0];

        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
            }
        }

        System.out.println("The greatest number is: " + max);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numbers = new int[10];

        System.out.println("Enter 10 numbers:");
        for (int i = 0; i < 10; i++) {
            numbers[i] = sc.nextInt();
        }

        GreatestNumber obj = new GreatestNumber();
        obj.FindGreatestNum(numbers);

    }
}

