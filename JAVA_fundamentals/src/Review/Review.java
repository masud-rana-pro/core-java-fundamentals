
package Review;

import java.awt.BorderLayout;

public class Review {
    
    int weight = 65;
    double height = 5.5;
    
    static int age = 25;
    static String name = "Masud";
    
    int ns () {
      return 50;
    }
    
    static int s () {
      return 500;
    }    
    
    void v () {
        System.out.println("Masud");
    }   
    
    static void vs () {
        System.out.println("Masud");
    }    
    
    public static void main(String[] args) {
        System.out.println("Welcome to Java.");
        //System.out.println("Weight is: " + weight + " & " + " Height: " + height);
        //System.out.println(weight);
        //System.out.println(height);
        
        System.out.println(age);
        System.out.println(name);
        
        System.out.println(s());
       
        
        
    }
}
