package dav1;

public class Main {
    public static void main(String[] args) {

        Person person = new Person("Giorgi", "Bursulaia", 20);

        System.out.println("Person:");
        System.out.println(person.getName());
        System.out.println(person.getSurname());
        System.out.println(person.getAge());


        Employee employee = new Employee("Michael", "Jackson", 25, 101);

        System.out.println("\nEmployee:");
        System.out.println(employee.getName());
        System.out.println(employee.getSurname());
        System.out.println(employee.getAge());
        System.out.println(employee.getEmployeeID());


        Manager manager = new Manager("Jon", "Jones", 30, 102, 201);

        System.out.println("\nManager:");
        System.out.println(manager.getName());
        System.out.println(manager.getSurname());
        System.out.println(manager.getAge());
        System.out.println(manager.getEmployeeID());
        System.out.println(manager.getManagerID());


        manager.setAge(35);
        manager.setName("David");

        System.out.println("\nUpdated Manager:");
        System.out.println(manager.getName());
        System.out.println(manager.getAge());
    }
}
