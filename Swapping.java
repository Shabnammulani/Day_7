package Day_7;

import java.util.Scanner;

public class Swapping {

    public void Swap(int a,int b) {

        System.out.println("Before swapping a: "+a+" and b: "+b);
        a = a * b;
        b = a / b;
        a = a / b;

        System.out.println("After swapping a: "+a+" and b: "+b);
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter value of a: ");
        int a=sc.nextInt();

        System.out.println("Enter a value of b: ");
        int b= sc.nextInt();

        Swapping swapValue=new Swapping();
        swapValue.Swap(a,b);
    }
}
