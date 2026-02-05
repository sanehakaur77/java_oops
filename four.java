//  parametrised contructor
class student{
    int id;
    String name;
    public student(int id,String name){
        this.id=id;
        this.name=name;
     System.out.println(this.id+" "+this.name);
    }
}
class four {
 public static void main (String args[]){
    student s=new student(1,"Saneha");

    
 }
}