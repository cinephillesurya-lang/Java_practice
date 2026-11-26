
class Reverse {

    public static void main(String[] args) {
        String str = 0021;
        int rev = 0;
        while (str > 0) {
            int lastdigit = str % 10;
            rev = rev + lastdigit;
            n /= 10;
        }
        System.out.println("Reversed number: " + rev);

    }
}
