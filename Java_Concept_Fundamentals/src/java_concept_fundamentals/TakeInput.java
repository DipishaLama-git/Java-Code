/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package java_concept_fundamentals;
import java.util.Scanner;
import javax.swing.*;
public class TakeInput {
    public static void main(String []args){
        Scanner input=new Scanner(System.in);
        int a,b=0,c=0;
        System.out.print("Enter the size of array:");
        a=input.nextInt();
        System.out.println("Enter array items:");
        //program to find whether the array is evenheavy or oddheavy
        int array[]=new int[a];
        for(int i=0;i<a;i++){
            array[i]=input.nextInt();
        }
        for(int i=0;i<array.length;i++){
          if(array[i]%2==0){
              b++;
          }
          else{
              c++;
          }
        }
        
        if(b>c){
            System.out.println("The entered array is evenheavy");
        }
        else if(c>b){
            System.out.println("The entered array is oddheavy");
        }
        else{
            System.out.println("The entered array is neuther evenheavy nor oddheavy");
        }
    }
}
