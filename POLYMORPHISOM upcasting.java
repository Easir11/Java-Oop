//polymorphichosom

/*class Fab{
    
    static int sum(int a,int b){
        return a*b;
    }
    
    static int sum(int a,int b,int c){
        return a*b*c;
    }
}

class Main{
    public static void main(String args[]){
        Fab obj = new Fab();
        System.out.println(obj.sum(10,20));
        System.out.println(obj.sum(10,20,30));
    }
}*/

//POLYMORPHISOM UPCASTING

class Car{
    int speedLimit=90;
}

class Suv extends Car{
    int speedLimit=120;
}

class Main{
    public static void main(String args[]){
        Car uri=new Suv();//upcasting
        System.out.println(uri.speedLimit);
    }
}
