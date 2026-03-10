/*
* Prompt user for mark
* Use if else to determine fail/pass
* Use nestedif to determine Distinction
* Print appropriate message
*/
package za.edu.emeris.st10526857.javaif;


public class Person {

    Person() {
       
    }
    /*Was just 'Private private double grade;' & 'private String name;'
    *Used Refractor and then Encapsulate fields to auto place return code(GetSet)
    */
    public double getGrade() {
        return grade;
    }

    public void setGrade(double grade) {
        this.grade = grade;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    private double grade;
    private String name;
    
    //Constructor--> a method which is an instance of the class
    public Person (double grade, String name) {
    this.grade = grade;
    this.name = name;
    
     
     }
}