import java.util.ArrayList;
class course{
    String cname;
    String Code;
    course(String cname,String Code){
        this.cname = cname;
        this.Code = Code;
    }
}
public class Student {
    String name;
    int Roll;
    String Faculty;
    ArrayList<course> regCourse;

    Student(String name, int roll, String faculty) {
        this.name = name;
        this.Roll = roll;
        this.Faculty = faculty;
        this.regCourse = new ArrayList<>();
    }
    void addCourse(course course){
        regCourse.add(course);
    }
    void display(){
        System.out.println("Name:"+name);
        System.out.println("Roll:"+Roll);
        System.out.println("Faculty:"+Faculty+"\n");
        System.out.println("Register Courses:");
        if(regCourse.isEmpty()){
            System.out.println("Not Registered");
        }else{
            for (course c : regCourse) {
                System.out.println("Name:"+c.cname);
                System.out.println("Code:"+c.Code+"\n");
            }
        }
    }
    public static void main(String[] args){
        Student student1 = new Student("Ram",21,"BCSIT");
        course c1 = new course("Object Oriented Programming", "BCS-301");
        course c2 = new course("Database Management Systems", "BCS-302");
        student1.addCourse(c1);
        student1.addCourse(c2);
        student1.display();

    }
}