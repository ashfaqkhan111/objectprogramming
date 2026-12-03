package quiz2;

public class Main {

    public static void main(String[] args) {
    Gatokaca g = new Gatokaca("Gatots", 99);

    CaptianIndonesia ci = new CaptianIndonesia("Caps", 77);

    
    ci.attack(new Evil());
    ci.attack(new Villain());
    g.attack(new Evil());


    }

    
    
}
