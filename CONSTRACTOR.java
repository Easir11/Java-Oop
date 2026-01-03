//constructor
import java.util.*;
import java.io.*;
import java.util.Scanner;

 class Car{
     String brand;
     int model;
     float price;
     
     Car(String b,int m,float p){
         this.brand=b;
         this.model=m;
         this.price=p;
     }
     
     void display(){
         System.out.println("BRAND:"+brand);
         System.out.println("MODEL:"+model);
         System.out.println("PRICE:"+price);
     }
 }


public class Main{
    public static void main(String args[]){
        Car bob= new Car("BMW",2022,1.5f);
        bob.display();
    }
}
