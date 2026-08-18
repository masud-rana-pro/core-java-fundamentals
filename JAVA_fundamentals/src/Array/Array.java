package Array;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Masud Rana
 */
public class Array {
    public static void main(String[] args){
        
    System.out.println("1D Array:");        
    int a[] = {10, 23, 50, 60 ,5};
    for (int i = 0; i < a.length; i++){
      System.out.println(a[i] );
    }
    
    System.out.println("2D Array:");    
    int aa[][] ={{10, 23, 50, 60 ,5},{10, 50, 60 ,5},{10, 23, 50, 60},{10, 23, 50 ,5}};
        for (int i = 0; i < aa.length; i++){
      System.out.println(aa[i]);
          for (int j = 0; j < aa[i].length; j++){
      System.out.println(aa[i][j]);
      }
    }
        
    System.out.println("3D Array:");
    int aaa[][][] = {{{10, 23, 50, 60 ,5}, {10, 23, 50, 60 ,5}}, {{10, 23, 50, 60 ,5}, {10, 23, 50, 60 ,5}}};
        for (int i = 0; i < aaa.length; i++){
      System.out.println(aaa[i]);
          for (int j = 0; j < aaa[i].length; j++){
      System.out.println(aaa[i][j]);
          for (int k = 0; k < aaa[i][j].length; k++){
      System.out.println(aaa[i][j][k]);
          }
        }
      }
        
       
    }
}
