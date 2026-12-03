package quiz2;

public class Gatokaca extends Hero{

    int speed;

    public Gatokaca(String name, int speed){
        super(name);
        this.name = name;
        this.speed = speed;
    }
    @Override 
    public void attack(KillAble ka){
         System.out.print("by "+name);
        ka.dead(); 
       
         
    }

}
