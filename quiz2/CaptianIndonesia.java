package quiz2;

public class CaptianIndonesia extends Hero {

    public  int level;

    public CaptianIndonesia(String name, int level){
        super(name);
        this.level = level;
        this.name = name;
    }

@Override 
    public void attack(KillAble ka){
        System.out.print("by "+name);
        ka.dead();
        
    }
    
}
