public class Student_Details {

    private String name;
    private int rollNumber;
    private String faculty;

    public Student_Details(String name, int rollNumber, String faculty) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.faculty = faculty;
    }

    public String getName() {
        return name;
    }

    public int getRollNumber() {
        return rollNumber;
    }

    public String getFaculty() {
        return faculty;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setRollNumber(int rollNUmber) {
        this.rollNumber = rollNumber;
    }

    public void setFaculty(String faculty) {
        this.faculty = faculty;
    }

    public void displayProfile() {
        System.out.println("=============================");
        System.out.println("     STUDENT PROFILE         ");
        System.out.println("=============================");
        System.out.println("Name        : " + name);
        System.out.println("Roll Number : " + rollNumber);
        System.out.println("Faculty     : " + faculty);
        System.out.println("=============================");
    }

    public static void main(String[] args) {

        Student_Details student = new Student_Details("Sunil Shrestha", 215432, "Computer Science");

        student.displayProfile();

    }
}