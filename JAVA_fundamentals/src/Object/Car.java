package Object;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Masud Rana
 */

public class Car {
    String name;
    double price;
    
    public Car(){
    
    }
    public Car(String name, double price){
      this.name = name;
      this.price = price;
    }
    void start(){
      System.out.println(name + " is the name of th car & " + price + " is the peice of the car.");
    }
    
    void brake(){
      System.out.println(name + " is breaking.");
    }
    
    public static void main(String[] args) {
        Car tesla = new Car("Tesla", 3600.45);
        tesla.start();
        tesla.brake();
        
        Car ftuner = new Car("Fourtunrer", 4600.45);
        ftuner.start();
        ftuner.brake();   
        
        Car c = new Car();
        c.name = "Toyota";
        c.price = 3600.25;
        System.out.println(c.name);
    
    }
}
