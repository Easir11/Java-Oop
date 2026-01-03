//class object and method
import java.util.*;
import java.io.*;
import java.util.Scanner;

class Student{  //class of student
    String name;
    int id;
    float cgpa;
    
    //method to ineselize the variable
    void information(String n,int i,float c){
        this.name=n;
        this.id=i;
        this.cgpa=c;
    }
    
    void displayInfo(){
        System.out.println(name+" "+id+" "+cgpa);
    }
}

public class Main{
    public static void main(String args[]){
        Student S1 = new Student();
        Student S2 = new Student();
        
        //assining value
        S1.information("Easir Araft Prime",5605,3.5f);
        S2.information("Rahim",5606,3.9f);
        
        S1.displayInfo();
        S2.displayInfo();
    }
}
