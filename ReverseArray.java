package Day_7;

import java.util.Scanner;

public class ReverseArray {

    public void ArrayReverse(int[]arr){
            System.out.println("Reversed array:");

            for (int i = arr.length - 1; i >= 0; i--) {
                System.out.print(arr[i] + " ");
            }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of elements: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }


        ReverseArray reverser = new ReverseArray();
        reverser.ArrayReverse(arr);

    }
}

