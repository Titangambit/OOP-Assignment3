abstract class Scholarship{
    String name;
    Scholarship(String name){
        this.name=name;
    }
    abstract void Eligibility();
}
class MeritScholarship extends Scholarship{
    double gpa;
    MeritScholarship(String name, double gpa){
        super(name);
        this.gpa=gpa;
    }
    @Override
    void Eligibility(){
        System.out.println("Scholarship Type: Merit-Based");
        System.out.println("Student Name: " +name);
        System.out.println("GPA: " +gpa);
        if (gpa >= 3.7) {
            System.out.println("Status: Approved, Eligible for 50% tuition waiver\n");
        } else {
            System.out.println("Status: Denied, GPA must be 3.7 or higher\n");
        }
    }
}
class NeedBasedScholarship extends Scholarship{
    double annualIncome;
    NeedBasedScholarship(String name, double annualIncome){
        super(name);
        this.annualIncome=annualIncome;
    }
    @Override
    void Eligibility(){
        System.out.println("Scholarship Type: Need-Based");
        System.out.println("Student Name: " +name);
        System.out.println("Annual Family Income: Rs. " +annualIncome);
        if (annualIncome <= 400000) {
            System.out.println("Status: Approved (Eligible for Full Financial Aid)\n");
        } else {
            System.out.println("Status: Denied (Income exceeds eligibility threshold)\n");
        }
    }
}
public class Scholar {
    public static void main(String[] args) {
        Scholarship student1 = new MeritScholarship("Binod", 3.85);
        Scholarship student2 = new NeedBasedScholarship("Ram", 350000);
        student1.Eligibility();
        student2.Eligibility();
    }
}
