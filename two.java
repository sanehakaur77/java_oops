
//  contructors in java
class student{
    int roll_no;
    String name;
    public student(int roll_no,String name){
     this.roll_no=roll_no;
     this.name=name;
    }
}
class two{
    public static void main(String args[]){
     student s=new student(1,"Saneha");
     System.out.println(s.name+" "+s.roll_no);
     
    }
}