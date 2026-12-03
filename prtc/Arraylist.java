package prtc;

import java.util.ArrayList;
import java.util.List;

public class Arraylist {
    public static void main(String[] args) {
        List<String> students = new ArrayList<>();

        students.add("ashfaq");
        students.add("ali");
        students.add("khan");

        // System.out.println(students);

        // System.out.println("before size : "+students.size());

        // System.out.println("index 1 : "+students.get(1));

        students.remove("ali");

        // System.out.println("after size : "+students.size());

        // System.out.println(students);

        boolean c = students.contains("ali");

        if (c == true){
            System.out.println("yes");
        }
        else{
            System.out.println("no");
        }
    }
    
}
