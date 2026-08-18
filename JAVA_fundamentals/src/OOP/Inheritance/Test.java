
package OOP.Inheritance;

public class Test {
    public static void main(String[] args) {
        //Super class can only access super class component
        Super s = new Super();
        s.a = 50;
        System.out.println(s.a);
        System.out.println(s.Super(99));
        //s.d;//Super class can not  access sub class component
        
        SoSub so = new SoSub();
        
    }
}
