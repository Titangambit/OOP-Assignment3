public class Student {
    private String name;
    private int rollnumber;
    private String faculty;
    public Student(String name, int rollnumber, String faculty) {
        this.name=name;
        this.rollnumber=rollnumber;
        this.faculty=faculty;
    }
    String getname(){
        return this.name;
    }
    int getrollnumber(){
        return this.rollnumber;
    }
    String getfaculty(){
        return this.faculty;
    }
    public void displayprofile(){
        System.out.println("Student Profile:");
        System.out.println("Name:" +this.name);
        System.out.println("Roll-Number:" +this.rollnumber);
        System.out.println("Faculty:" +this.faculty+"\n");
    }
    public static void main(String[] args){
        Student stud1=new Student("Binod",67,"BCSIT");
        Student stud2=new Student("Ram",89,"BHM");
        Student stud3=new Student("Sita",64,"BSCIT");

        stud1.displayprofile();
        stud2.displayprofile();
        stud3.displayprofile();
    }
}
