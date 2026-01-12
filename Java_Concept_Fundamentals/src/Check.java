/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author User
 */
import java.util.Scanner;
import javax.swing.*;
public class Check {
    public static void main(String[] args){
        int a,b,c;
        String first=JOptionPane.showInputDialog(null,"Enter first number:");
        String second=JOptionPane.showInputDialog(null,"Enter second number:");
        a=Integer.parseInt(first);
        b=Integer.parseInt(second);
        c=a+b;
        System.out.print("Sum="+c);
    }
}
