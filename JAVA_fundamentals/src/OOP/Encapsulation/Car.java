
package OOP.Encapsulation;

public class Car {
    private String name;
    private int model = 750;
    public double price;
    
    public void setMethod (int model){
      this.model = model;
    }

    public int getModel() {
        return model;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name + " " + model + " " + price; //To change body of generated methods, choose Tools | Templates.
    }
    
    
    
    
    
    
    
}
