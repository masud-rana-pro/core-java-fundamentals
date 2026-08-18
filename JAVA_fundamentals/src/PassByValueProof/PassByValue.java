
package PassByValueProof;
public class PassByValue {
    static int i;
    
    static int myMethod(int a ){
       i = a;
       return i;
    } 
    
    public static void main(String[] args) {
        int i = 10;
        System.out.println("Print the actual value of i " + i);
        System.out.println("Print the value of i : " + PassByValue.myMethod(15));
    }
}
