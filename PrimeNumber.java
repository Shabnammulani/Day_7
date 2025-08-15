package Day_7;

import java.util.Scanner;

public class PrimeNumber {
    public void IsPrimeNumber(int num){
        int den=2;

        while(den<num){
            if(num%den==0){
                break;
            }
            den++;
        }
        if(num==den){
            System.out.print(num+" is a prime Number");
        }else{
            System.out.println(num+" is not a prime number");
        }
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number: ");
        int number =sc.nextInt();

        PrimeNumber primeNum=new PrimeNumber();
        primeNum.IsPrimeNumber(number);
    }
}
