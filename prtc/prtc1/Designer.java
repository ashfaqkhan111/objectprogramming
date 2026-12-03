package prtc.prtc1;

public class Designer extends Employee{

    public Designer(int id, String name, double salary){
        super(id,name,salary);
    }

    @Override 
    public double calculateBonus(){

        return getSalary() * 0.15;

    }
    
}
