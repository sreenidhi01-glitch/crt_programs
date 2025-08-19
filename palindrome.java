package cse;
import java.util.Scanner;
public class palindrome {
	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);
	        System.out.print("Enter a string: ");
	        String input = scanner.nextLine();
	        input = input.replaceAll("\\s+", "").toLowerCase();
	        String reversed = "";
	        for (int i = input.length() - 1; i >= 0; i--) {
	            reversed += input.substring(i, i + 1);
	        }
	        if (input.equals(reversed)) {
	            System.out.println("It's a palindrome.");
	        } else {
	            System.out.println("It's not a palindrome.");
	        }
	        scanner.close();
	    }
	}

