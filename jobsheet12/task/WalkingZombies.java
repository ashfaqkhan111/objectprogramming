package jobsheet12.task;

public class WalkingZombies extends Zombie {

    public WalkingZombies(int health, int level){
        super(health,level);
    }

    @Override 
    public void heal(){
        int percent = 0;

        switch(level){
            case 1 : percent = 10; break;
            
            case 2 : percent = 30; break;

            case 3 : percent = 40; break;

            default: System.out.println("Invalid level");

            
        }

        health += health*percent / 100;
        System.out.println("walking zombies");
    }

    @Override 
    public void destroyed(){
        health -= health*2 / 100;
        System.out.println("Wlaking Zombie destroyed !");
    }

    @Override 
    public String getZombiesInfo(){
        return "walking zombie"+super.getZombiesInfo();
    }
    
}
