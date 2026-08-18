
package Constructor;

public class ConstractuorChaining {
    
    public ConstractuorChaining(){
        System.out.println("You reached at the end of that chain.");
    }
    
    public ConstractuorChaining(int a){
      new ConstractuorChaining();
    }

    public ConstractuorChaining(double d){
      new ConstractuorChaining(105);
    }

    public ConstractuorChaining(float f){
      new ConstractuorChaining(105.25);
    }

    public ConstractuorChaining(String s){
      new ConstractuorChaining(105.25F);
    }

    public static void main(String[] args) {
        System.out.println(new ConstractuorChaining("string"));
    }
}
