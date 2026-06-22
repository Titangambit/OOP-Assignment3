public class Employee {
    String name;
    String Department;

    Employee(String name, String Department) {
        this.name = name;
        this.Department = Department;
    }

    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Department: " + Department);
    }

    public static void main(String[] args) {
        Employee teacher1=new Teacher("Balen Shah","Teaching","Cryptography");
        Employee admin1=new AdminStaff("KP oli","IT","SOC analyst");
        Employee teacher2=new Teacher("Binod","Teaching","Math");
        teacher1.displayDetails();
        teacher2.displayDetails();
        admin1.displayDetails();
    }
}


class Teacher extends Employee {
    private String Subject;
    Teacher(String name, String Department, String Subject) {
        super(name, Department);
        this.Subject=Subject;
    }
    @Override
    void displayDetails() {
        System.out.println("Teachers Details");
        System.out.println("Name: " + name);
        System.out.println("Department: " + Department);
        System.out.println("Subject: " + Subject+"\n");
    }
}
class AdminStaff extends Employee{
    private String Role;
    AdminStaff(String name, String Department, String Role) {
        super(name, Department);
        this.Role=Role;
    }
    @Override
    void displayDetails() {
        System.out.println("Admin Staff Details");
        System.out.println("Name: " + name);
        System.out.println("Department: " + Department);
        System.out.println("Role: " + Role+"\n");
    }
}