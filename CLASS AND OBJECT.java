//class and Object
import java.util.*;
import java.io.*;
import java.util.Scanner;

class Student{  //student is a class
    String name;
    int id;
    float cgpa;
};

public class Main{
    public static void main(String args[]){
       Student easir=new Student();//easir is a object
       //assinging value to the class
       easir.name="Easir Araft Prime";
       easir.id=5605;
       easir.cgpa=3.5f;
       
       System.out.println(easir.name+" "+easir.id+" "+easir.cgpa);
    }
}

