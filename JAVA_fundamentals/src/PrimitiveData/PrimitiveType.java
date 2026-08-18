package PrimitiveData;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Masud Rana
 */
public class PrimitiveType {
    public static void main(String[] args){
      //test
      int num1 = 20;
      long lNum = 516321233216L;
      
      float fNum = 3.33F;
      double dNum = 33.33;
      
      boolean bNum = false;
      char c = 'M';
      
      //printing and type casting with numeric caluculation
      int sum = num1 + (int) lNum;
      System.out.println(sum);
      
      //Defining constant value/variable
      final double PI = 3.1416;
      
      /**There are four types of Access Modifier(For defining scope/privacy of the variable and method.)
       * 1. Public(Can be accessed from anywhere of this project.)
       * 2. Private(Can be accessed from only that/this same class.)
       * 3. Protected(Can be accessed from only that/this same package.)
       * 4. Default(sCan be accessed from only that/this same package.)
       * 
       */
    }  
}
