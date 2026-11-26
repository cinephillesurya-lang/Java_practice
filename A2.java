
class A2 {

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6};
        int largest = arr[0];
        int sl = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > largest) {
                sl = largest;
                largest = arr[i];
            } else if (arr[i] < largest && arr[i] > sl) {
                sl = arr[i];
            }

        }
        System.out.println(sl);
    }
}
