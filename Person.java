
public class Person
{
    int id;
    String name;
    double basicSalary;
    String Collegename="Islington";
    Person(int id, String name, double basicSalary){
        this.id=id;
        this.name=name;
        this.basicSalary=basicSalary;
    }
    double calculateAnnualSalary(){
        double AnnualSalary= basicSalary*12;
        return AnnualSalary;
    }
}
class Teacher extends Person{
    String subject;
    double bonus;
    Teacher(int id, String name, double basicSalary, String subject, double bonus){
        super(id,name,basicSalary);
        this.subject=subject;
        this.bonus=bonus;
    }
    @Override
    public double calculateAnnualSalary() {
        return super.calculateAnnualSalary() + bonus;
    }
}
class Staff extends Person{
    double workingHours;
    double ratePerHour;
    Staff(int id, String name, double basicSalary, double workingHours, double ratePerHour){
        super(id,name,basicSalary);
        this.workingHours=workingHours;
        this.ratePerHour=ratePerHour;
    }
    double calculateSalary(){
        basicSalary= workingHours*ratePerHour;
        return basicSalary;
    }
}
class Test{
    Teacher t1= new Teacher(123, "Xu Wenwu", 5500.00, "Geology", 45);
    Staff s1= new Staff(1, "Shang", 3000.15, 7.5, 100);
}