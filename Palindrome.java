
import java.util.Scanner;

class Palindrome {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n = sc.nextInt();
        int lastdigit = 0;
        int reverse = 0;
        int temp = n;
        while (n > 0) {
            lastdigit = n % 10;
            n /= 10;
            reverse = reverse * 10 + lastdigit;
        }
        if (temp == reverse) {
            System.out.println("palindrome");
        } else {
            System.out.println("not a palindrome");
        }
    }
}
