
import java.util.Scanner;

class Armstrong {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n = sc.nextInt();
        int temp = n;
        int sum = 0;

        while (n > 0) {
            int last = n % 10;
            sum += last * last * last;
            n /= 10;
        }
        if (temp == sum) {
            System.out.println("Armstrong");
        } else {
            System.out.println("Not Armstrong");
        }
    }

}
