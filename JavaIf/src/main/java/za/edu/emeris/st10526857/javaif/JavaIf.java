/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package za.edu.emeris.st10526857.javaif;

import java.awt.Component;
import javax.swing.JOptionPane;

/**
 *
 * @author Jalal Macleod
 */
public class JavaIf {

    public static void main(String[] args) {
        Person student =new Person();
    
        //wrapped it
        /* OR String name =JOptionPane.showInputDialog("Enter your name");
           student.setName =(name);
        */
        student.setName(JOptionPane.showInputDialog("Enter your name"));
        
        String strGrade = JOptionPane.showInputDialog("Enter your grade");
        //parse-->
        double grade = Double.parseDouble(strGrade);
        student.setGrade(grade);
        
        
     if(grade < 50){
     System.out.println(student.getName() + " has FAILED with " + grade + "%");    
         } else{
             if(grade >= 75) {
                 System.out.println("CONGRATULATIONS!! " + student.getName() + " receives a DISTINCTION with " + grade + "%"); 
         } else{
                 System.out.println(student.getName() + " has PASSED with " + grade + "%");        
            } 
        }
        
                
        
        //Used to trial a code and take out/ Identify the error within it
        try{
        } catch (Exception e) {
        }
    }
}

