
import java.util.Scanner;

class Array2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter row size: ");
        int row = sc.nextInt();
        System.out.println("Entre column: ");
        int col = sc.nextInt();

        int[][] a = new int[row][col];

        System.out.println("Enter 2-D array elements");
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a.length; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        System.out.println("Elements in 2-D array are: ");

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a.length; j++) {
                System.out.print(a[i][j]);
            }
            System.out.println(" ");
        }
    }
}
