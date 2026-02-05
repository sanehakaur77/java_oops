class student{
    String name;
    int id;
    public void getDetails(int id,String name){
        this.id=id;
        this.name=name;
       System.out.println(name+" "+id);
    }
}

class one{
    public static void main(String args[]){
        
        // Creating an object
        student s=new student();
        s.getDetails(1,"Saneha");
        

    }
}