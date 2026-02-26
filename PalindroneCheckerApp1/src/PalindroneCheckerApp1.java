<<<<<<< HEAD
public class PalindroneCheckerApp1 {
    public static void main (string[] args){
        system.out.println("welcome to palindrome cheaacker app ");
=======
import java.util.Scanner;
>>>>>>> main

public class PalindromeCheckerApp1 {

    public static boolean isPalindrome(String str) {
        // Remove spaces and convert to lowercase
        str = str.replaceAll("\\s+", "").toLowerCase();

        int left = 0;
        int right = str.length() - 1;

        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Palindrome Checker App ===");
        System.out.print("Enter a word or sentence: ");
        String input = scanner.nextLine();

        if (isPalindrome(input)) {
            System.out.println("✅ It is a palindrome!");
        } else {
            System.out.println("❌ It is not a palindrome.");
        }

        scanner.close();
    }
}