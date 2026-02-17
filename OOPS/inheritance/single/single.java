package OOPS.inheritance.single;
import java.util.*;
class student {
    void students(){
        System.out.println("this is student class");
    }
}
class marks extends student{
    void mark (int mks){
        System.out.println("marks is "+ mks);

    }
}
public class single{

    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int t=sc.nextInt();
    marks obj=new marks();
    obj.mark(t);
    obj.students();    
    }
}