class Employee
{
    int id;
    String name;
    double salary;

    void emp1()
    {
        id = 101;
        name = "Ravi";
        salary = 20000;
    }

    void emp2()
    {
        id = 102;
        name = "Kumar";
        salary = 30000;
    }

    void emp3()
    {
        id = 103;
        name = "Sita";
        salary = 25000;
    }

    public static void main(String args[])
    {
        Employee e1 = new Employee();
        Employee e2 = new Employee();
        Employee e3 = new Employee();

        e1.emp1();
        e2.emp2();
        e3.emp3();

        System.out.println(e1.id + " " + e1.name + " " + e1.salary);
        System.out.println(e2.id + " " + e2.name + " " + e2.salary);
        System.out.println(e3.id + " " + e3.name + " " + e3.salary);

        e1.salary = e1.salary + (e1.salary * 15 / 100);
        e2.salary = e2.salary + (e2.salary * 15 / 100);
        e3.salary = e3.salary + (e3.salary * 15 / 100);

        System.out.println("After 15% salary increase:");

        System.out.println(e1.id + " " + e1.name + " " + e1.salary);
        System.out.println(e2.id + " " + e2.name + " " + e2.salary);
        System.out.println(e3.id + " " + e3.name + " " + e3.salary);
    }
}