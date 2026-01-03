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
        Scanner scan=new Scanner(System.in);
        
        for(int i=1;i<3;i++){
        
        Student si = new Student();
        
        String name=scan.nextLine();
        int id=scan.nextInt();
        float cgpa=scan.nextFloat();
        
        si.information(name,id,cgpa);
        si.displayInfo();
     }
    }
}
