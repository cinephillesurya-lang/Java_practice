
class Loop2 {

    public static void main(String[] args) {
        int count = 0;
        for (int i = 100; i >= 1; i--) {
            if (i % 2 == 0) {
                System.err.println(i);
                count++;
            }
            if (count == 10) {
                break;
            }
        }
    }
}
