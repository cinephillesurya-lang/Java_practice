
class Student {

    String name;
    int id;

    public Student(String name, int id) {
        this.name = name;
        this.id = id;
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
        Address a = new Address("RJY", "AP");
    }

    public static void main(String[] args) {
        Student s = new Student("surya", 54);
    }
}
