
package exception;

/**
 *
 * @author Masud Rana
 */
import java.util.Scanner;

//throw
//throws
public class ExceptionHandling {
    public static void main (String[] args) {
      Scanner s1 = new Scanner (System.in);
        System.out.print("Enter the value of X : ");
        int x = s1.nextInt();
        System.out.print("Enter the value of y : ");
        int y = s1.nextInt();
        int result = 0;
        int[] arr = new int[2];
        try {
          //result += x / y;
          arr[0] = x;
          arr[1] = y;
          //System.exit();
          System.out.println(arr[3]);
        }catch (ArithmeticException a) {
          //lower to higher
            System.out.println(a);
//            System.out.println("Value for Y is not competible : Enter greater than 1");           
//            y = s1.nextInt();
//            result += x/y;
              //System.out.println("Arithmetic exception solved");
        } catch (IndexOutOfBoundsException i) {
              System.out.println(i);                      
              System.out.println("Array exception is solved");
        } catch (Throwable t) {
            System.out.println("Runtime exception");
        } finally {
            System.out.println("finally");
        }
    }
}
