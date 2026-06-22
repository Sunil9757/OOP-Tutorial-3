class Student {
    private static int counter = 1000;
    private int studentId;

    public Student() {
        studentId = ++counter;
    }

    public void display() {
        System.out.println("Student ID: " + studentId);
    }
}

public class Unique_Id {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student();
        Student s3 = new Student();

        s1.display();
        s2.display();
        s3.display();
    }
}
