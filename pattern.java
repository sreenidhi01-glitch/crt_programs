package cse;
public class pattern {
    public static void main(String[] args) {
        int n = 8; 
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == 0) {
                    System.out.print("*");
                }
                else if (i == n / 2) {
                    System.out.print("*");
                }
                else if (i == n - 1) {
                    System.out.print("*");
                }
                else if (i < n / 2 && j == 0) {
                    System.out.print("*");
                }
                else if (i > n / 2 && j == n - 1) {
                    System.out.print("*");
                }
                else {
                    System.out.print(" ");
                }
            }
           System.out.println(); 
        }
    }
}
