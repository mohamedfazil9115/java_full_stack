abstract class Employee{
    abstract public String userName();
    abstract public Integer UserAge();
    void demoUser(){

    }
}
class result  extends Employee{
    
    @Override
    public String userName(){
        return "hii !"+ "fazil";
    }
    @Override
    public Integer UserAge(){
        return 23;
    }
}
public class abstraction1 {
    public static void main(String[] args) {
        Employee obj = new result();
        System.out.println(obj.userName());
        System.out.println( obj.UserAge());
       

    }
}
