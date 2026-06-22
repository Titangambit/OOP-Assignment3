class Attendance{
    String name;
    int totalclass;
    int classpresent;
    Attendance(String name,int totalclass,int classpresent){
        this.name = name;
        this.totalclass = totalclass;
        this.classpresent = classpresent;
    }
    void calculateAttendance(){
    }
}
class EngineeringAttendancece extends Attendance{
    EngineeringAttendancece(String name,int totalclass,int classpresent){
        super(name,totalclass,classpresent);
    }
    @Override
    void calculateAttendance(){
        double percentage = ((double)classpresent/totalclass) * 100;
        System.out.println("Faculty: Engineering");
        System.out.println("Student Name: "+name);
        System.out.println("Class Present: "+classpresent);
        System.out.printf("Percentage: %.2f%%\n",percentage);
        if (percentage >= 75.0) {
            System.out.println("Status: Eligible for Exams\n");
        } else {
            System.out.println("Status: Detained,Low Attendance\n");
        }
    }
}
class MedicalAttendance extends Attendance{
    MedicalAttendance(String name,int totalclass,int classpresent){
        super(name,totalclass,classpresent);
    }
    @Override
    void calculateAttendance(){
        double percentage = ((double)classpresent/totalclass) * 100;
        System.out.println("Faculty: Medical");
        System.out.println("Student Name: " +name);
        System.out.println("Class Present:"+classpresent);
        System.out.printf("Percentage: %.2f%%\n", percentage);
        if (percentage >=80) {
            System.out.println("Status: Eligible for Exams\n");
        }else{
            System.out.println("Status: Detained,Low Attendance\n");
        }
    }
}
public class Present {
    public static void main(String[] args) {
        Attendance eng1=new EngineeringAttendancece("Janak",100,74);
        Attendance med1=new MedicalAttendance("Subin",100,81);
        eng1.calculateAttendance();
        med1.calculateAttendance();
    }
}
