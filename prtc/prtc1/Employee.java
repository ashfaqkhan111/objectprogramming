package prtc.prtc1;

public abstract class Employee {
   private int id;
    private String name;
    private double salary;

    public Employee(int id, String name, double salary){
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public int getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public Double getSalary(){
        return salary;
    }
    public abstract double calculateBonus();

    public void DisplayInfo(){
        System.out.println("name : " + name);
        System.out.println("Id : "+ id);
        System.out.println("Salary : "+ salary);
    }


}
