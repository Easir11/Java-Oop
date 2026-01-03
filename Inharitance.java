class Book{
    String name="Easir";
    int publish;
    float rate;
    
    Book(int p,float r){
        //this.name=s;
        this.publish=p;
        this.rate=r;
    }
    void display(){
    System.out.println(name+" "+publish+" "+rate);
    }
}

class Guide extends Book{
    int level;
    String subject;
    
    Guide(int le,String su){
        this.le=level;
        this.su=subject;
    }
    void display(){
    System.out.println(name+" "+level+" "+subject);
    }
}

class Main{
    public static void main(String args[]){
        Book nilkabbo = new Book();
        nilkabbo.addInfo(2022,250.45f);
        nilkabbo.display();
    }
}