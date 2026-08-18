
package OOP.Encapsulation;

public class Test {
    public static void main(String[] args) {
        Car c1 = new Car();
        c1.setMethod(850);
        c1.setName("Tesla");
        c1.price = 15312.25;
        System.out.println(c1);
        
        Car c2 = new Car();
        c2.setMethod(1050);
        System.out.println(c2.getModel());

        Car c3 = new Car();
        System.out.println(c3.getModel());
        
    }
           
}
