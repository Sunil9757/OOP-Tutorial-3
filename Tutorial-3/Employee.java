class EmployeeDetails {
    String name;
    int id;

    EmployeeDetails(String name, int id) {
        this.name = name;
        this.id = id;
    }

    void displayDetails() {
        System.out.println("==================");
        System.out.println(" Employee Details ");
        System.out.println("==================");
        System.out.println("Name:" + name);
        System.out.println("Id:" + id);
    }
}

    class Teacher extends EmployeeDetails {
        Teacher(String name, int id) {
            super(name, id);
        }

        @Override
        void displayDetails() {
            System.out.println("==================");
            System.out.println(" Teacher Details ");
            System.out.println("==================");
            System.out.println("Name:" + name);
            System.out.println("Id:" + id);
        }
    }

    class AdminStaff extends EmployeeDetails {

        AdminStaff(String name, int id) {
            super(name, id);
        }

        @Override
        void displayDetails() {
            System.out.println("==================");
            System.out.println(" AdminStaff Details ");
            System.out.println("==================");
            System.out.println("Name:" + name);
            System.out.println("Id:" + id);
        }
    }


public class Employee {
    public static void main(String[] args) {
        Teacher t = new Teacher("Sunil", 101);
        AdminStaff a = new AdminStaff("Ram", 201);

        t.displayDetails();
        System.out.println();
        a.displayDetails();
    }
}