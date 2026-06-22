abstract class Student{
    String name;
    int Roll;
    String Faculty;
    Student(String name,int roll,String faculty){
        this.name=name;
        Roll=roll;
        Faculty=faculty;
    }
    abstract void calculateFees();
}
class Undergraduate extends Student{
    int duefees;
    Undergraduate(String name,int roll,String faculty,int duefees){
        super(name,roll,faculty);
        this.duefees=duefees;
    }
    @Override
    void calculateFees(){
        System.out.println("Undergraduate");
        System.out.println("Name: "+name);
        System.out.println("Roll: "+Roll);
        System.out.println("Faculty: "+Faculty);
        System.out.println("Duefees: "+duefees+"\n");
    }
}
class Graduate extends Student{
    int passyear;
    Graduate(String name,int roll,String faculty,int passyear){
        super(name,roll,faculty);
        this.passyear=passyear;
    }
    @Override
    void calculateFees(){
        System.out.println("Graduate");
        System.out.println("Name: "+name);
        System.out.println("Roll: "+Roll);
        System.out.println("Faculty: "+Faculty);
        System.out.println("Passyear: "+passyear+"\n");
    }
}

public class Fees {
    public static void main(String[] args) {
        Student undergraduate=new Undergraduate("Binod",20,"BCSIT",45000);
        Student graduate=new Graduate("Ram",10,"BHM",2024);
        undergraduate.calculateFees();
        graduate.calculateFees();
    }
}
