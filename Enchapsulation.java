//ENCHAPSULATION

class Stu{
    private String name;
    private int Id;
    private String PassWord;
    
    public String getName(){
     return name; 
    }
    
    public void setName(String nm){
        this.name=nm;
    }
    
    public int getId(){
        return Id;
    }
    
    public void setId(int i){
        this.Id=i;
    }
}

class Main{
    public static void main(String args[]){
    Stu s1=new Stu();
       s1.setName("Prime");
       System.out.println(s1.getName());
    }
}
