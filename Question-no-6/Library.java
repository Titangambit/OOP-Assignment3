class Members{
    String name;
    int idnumber;
    Members(String name,int idnumber){
        this.name=name;
        this.idnumber=idnumber;
    }
    void borrowinglimits(){
        System.out.println("General Member: Standard borrowing rules apply.");
    }
}
class StudentMember extends Members{
    StudentMember(String name,int idnumber){
        super(name,idnumber);
    }
    @Override
    void borrowinglimits(){
        System.out.println("Library Member: Student");
        System.out.println("Name: " +name);
        System.out.println("ID: "+idnumber);
        System.out.println("Borrowing Limit: Maximum 5 books for 14 days.\n");
    }
}
class TeacherMember extends Members{
    TeacherMember(String name,int idnumber){
        super(name,idnumber);
    }
    @Override
    void borrowinglimits(){
        System.out.println("Library Member: Teacher");
        System.out.println("Name: " +name);
        System.out.println("ID: "+idnumber);
        System.out.println("Borrowing Limit: Maximum 20 books for 90 days.\n");
    }
}
public class Library {
    public static void main(String[] args) {
        Members stud1=new StudentMember("Binod",4456);
        Members teac1=new TeacherMember("Ram", 6789);
        stud1.borrowinglimits();
        teac1.borrowinglimits();
    }
}
