package prtc.prtc1;

public class Developer extends Employee {

    public Developer(int id, String name, double salary){
        super(id, name, salary);
    }

    public double calculateBonus(){
        return getSalary() * 0.10;
    }
    
}
