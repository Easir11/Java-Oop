//ABSTRACTION

abstract class Animal{  //abstract class must be abstract named
   //abstract method has no body
    public abstract void animalsound();
    
    public void sound(){
        System.out.println("Zzzzzz..");
    }
}

class Dog extends Animal{
    //the body of abstract method assign hare
    public void animalsound(){
        System.out.println("Ghaw......");
    }
}

class Main{
    public static void main(String args[]){
        
        Dog myDog = new Dog();
        
        myDog.sound();
        myDog.animalsound();
    }
}