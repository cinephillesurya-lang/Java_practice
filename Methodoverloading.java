
class Methodoverloading {

    public static void add(String a, String b) {
        System.out.println(a + b);
    }

    public static void add(String a, String b, String c) {
        System.out.println(a + b + c);
    }

    public static void add(int a, int b) {
        System.out.println(a + b);
    }

    public static void main(String args[]) {
        add("java ", "programming");
        add("java ", "programming ", "class");
        add(5, 10);
    }
}
