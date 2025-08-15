package Day_7;

import java.util.Scanner;

public class Pallindrome {

    public void IsPallindrome(String text){
        String rev = "";

        for (int i = text.length() - 1; i >= 0; i--) {
            rev += text.charAt(i);
        }

        if (rev.equals(text)) {
            System.out.println("The text is a palindrome.");
        } else {
            System.out.println("The text is NOT a palindrome.");
        }


    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Create object and call method
        Pallindrome pallindrome = new Pallindrome();

        System.out.print("Enter a text: ");
        String input = scanner.nextLine();

        pallindrome.IsPallindrome(input);



    }
}
