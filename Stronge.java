
import java.util.Scanner;

class Stronge {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int last = 0;
        int fact = n;
        while (n > 0) {
            last = n % 10;
            last -= 1;
            fact *= last;
            n /= 10;
        }
        System.out.println(fact);
    }
}
