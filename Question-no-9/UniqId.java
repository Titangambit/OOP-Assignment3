class Student{
    String name;
    int uniqid;
    static int idcount=1500;
    Student(String name){
        this.name=name;
        idcount++;
        this.uniqid=idcount;
    }
    void displayinfo(){
        System.out.println("Student Info");
        System.out.println("Name: "+name);
        System.out.println("Uniqid: "+uniqid+"\n");
    }
}

public class UniqId {
    public static void main(String[] args) {
        Student st1=new Student("Ram");
        Student st2=new Student("Hari");
        Student st3=new Student("Sita");
        st1.displayinfo();
        st2.displayinfo();
        st3.displayinfo();
    }
}
