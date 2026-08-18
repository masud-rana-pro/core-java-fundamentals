
package Constructor;

public class Constructor {
    static int i = 10;
    double d;
    float f;
     
    private Constructor(){// have only access in class lavel and have to need public constructor to access the peivte constructor
      d = 15.25;
      f = 10.134F;
      System.out.println("Private Class");
    }
    
    public Constructor(int a ){// A constructor can call another constructor or itself  inside the constructor.
     new Constructor();
     i = 20;
    }
    
    void v(){
    
    }
    
    public static void main(String[] args) {
        // You cannot access the value of a constructor ueing the reference or object of another constructr 
        // You must need the same constructor object references to the same constructor's properties of this constructor.
        Constructor jc = new Constructor(10);
        System.out.println("Print the value of varible in the public class\n " + jc.i);
        Constructor jc1 = new Constructor();
        System.out.println("Print the value of varible in the private class\n " + jc1.d);
        System.out.println("Print the value of varible in the private class\n " + jc1.f);
    }   
}

class Test{
  public static void main(String[] args) {
      Constructor jc2 = new Constructor(10);
      System.out.println(jc2);
  }
}
