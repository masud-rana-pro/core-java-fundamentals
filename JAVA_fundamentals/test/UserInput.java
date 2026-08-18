import java.util.Scanner;

public class UserInput {
    
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
              System.out.print("Enter your name: ");
              String st = in.nextLine();      
              System.out.println("The value of st is: " + st);
              
              System.out.print("Enter your an integer: ");
              int i = in.nextInt();
              System.out.println("The value of st i: " + i);
              
              System.out.print("Enter your a float: ");
              float f = in.nextFloat();
              System.out.println("The value of f is: " + f);
              
              System.out.print("Enter your double: ");
              double d = in.nextDouble();
              System.out.println("The value of d is: " + d);
              
              System.out.print("Enter your boolean: ");
              boolean b = in.nextBoolean();
              System.out.println("The value of b is: " + b);
              
              System.out.print("Enter your short: ");
              short s = in.nextShort();
              System.out.println("The value of s is: " + s);
              
              System.out.print("Enter your long: ");
              long l = in.nextLong();
              System.out.println("The value of l is: " + l);
              
              System.out.print("Enter your byte: ");
              byte by = in.nextByte();
              System.out.println("The value of by is: " + by);
              
              System.out.print("Enter your char: ");
              char c = in.next().charAt(2);
              System.out.println("The value of c is: " + c);
              

      
    }
    
}
