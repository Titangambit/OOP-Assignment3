interface ResultProcessor{
    void process(String sname, double marks);
}
class EngineeringDepartments implements ResultProcessor{
    @Override
    public void process(String sname, double marks) {
        System.out.println("Engineering Department");
        System.out.println("Name: " + sname);
        System.out.println("Marks: " + marks);
        if (marks >= 80.0) {
            System.out.println("Grade: Pass with Distinction\n");
        } else if (marks >= 40.0) {
            System.out.println("Grade: Pass\n");
        } else {
            System.out.println("Grade: Fail\n");
        }
    }
}
class ManagementDepartment implements ResultProcessor{
    @Override
    public void process(String sname, double marks) {
        System.out.println("Management Department");
        System.out.println("Name: " + sname);
        System.out.println("Marks: " + marks);
        if (marks >= 75.0) {
            System.out.println("Grade: First Division\n");
        } else if (marks >= 45.0) {
            System.out.println("Grade: Second Division\n");
        } else {
            System.out.println("Grade: Fail\n");
        }
    }
}
public class Grades {
    public static void main(String[] args) {
        ResultProcessor eng1=new EngineeringDepartments();
        ResultProcessor mgmt=new ManagementDepartment();
        eng1.process("Binod",84.1);
        mgmt.process("Ram",68);
    }
}
