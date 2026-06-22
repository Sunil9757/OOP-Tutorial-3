class Course{
    String name;
     Course(String name){
         this.name= name;
     }
}
class Student_Name{
    String name;
    Course[] courses;
    Student_Name(String name, Course[] courses){
        this.name=name;
        this.courses=courses;
    }

    void displayInfo(){
        System.out.println("Student:" +name);
        System.out.println(" Registered Courses:");

        for (Course c: courses){
            System.out.println(c.name);
        }
    }

}
public class Courses{
    public static void main(String[]  args){

        Course c1= new Course("Computer  Organization");
        Course c2= new Course("Organization System");
        Course c3= new Course("Computer Ethics");
         Course[] courses= {c1,c2,c3};

         Student_Name student_name= new Student_Name("Sunil Shrestha", courses);

         student_name.displayInfo();

    }
}